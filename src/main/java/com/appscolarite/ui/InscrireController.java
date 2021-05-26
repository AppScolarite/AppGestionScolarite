package com.appscolarite.ui;

import com.appscolarite.model.Etudiant;
import com.appscolarite.model.Groupe;
import com.appscolarite.repository.EtudiantRepository;
import com.appscolarite.repository.GroupeRepository;
import com.appscolarite.repository.UtilisateurRepository;
import com.appscolarite.service.MotDePasseService;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class InscrireController implements Initializable {

    @FXML
    private Button btnSignin;
    @FXML
    private Button btnSignup;
    @FXML
    private ComboBox<Groupe> CBGroupe;
    @FXML
    private CheckBox doublanCB;
    @FXML
    private RadioButton HommeRadio;
    @FXML
    private RadioButton FemmeRadio;
    @FXML
    private TextField txtMassar;
    @FXML
    private TextField txtNomComplet;
    @FXML
    private DatePicker DateNaissance;
    @FXML
    private TextField txtMail;
    @FXML
    private TextField txtTelephone;
    @FXML
    private TextField txtAdresse;
    @FXML
    private TextField txtUsername;
    @FXML
    private PasswordField txtPassword12;

    private final EtudiantRepository etudiants = new EtudiantRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Taches.lancer(new GroupeRepository()::lister, groupes -> CBGroupe.getItems().setAll(groupes));
    }

    @FXML
    public void sinscrire_Click() {
        String erreur = verifier();
        if (erreur != null) {
            Dialogs.erreur("Inscription", erreur);
            return;
        }
        String[] nomComplet = txtNomComplet.getText().trim().split("\\s+", 2);

        Etudiant etudiant = new Etudiant();
        etudiant.setCodeMassar(txtMassar.getText().trim());
        etudiant.setNom(nomComplet[0]);
        etudiant.setPrenom(nomComplet[1]);
        etudiant.setDateNaissance(DateNaissance.getValue());
        etudiant.setEmail(txtMail.getText());
        etudiant.setTelephone(txtTelephone.getText());
        etudiant.setRedoublant(doublanCB.isSelected());
        etudiant.setSexe(HommeRadio.isSelected() ? "Homme" : FemmeRadio.isSelected() ? "Femme" : null);
        etudiant.setAdresse(txtAdresse.getText());
        etudiant.setGroupeId(CBGroupe.getValue().getId());
        etudiant.setUsername(txtUsername.getText());
        String motDePasse = txtPassword12.getText();
        Taches.lancer(btnSignin, () -> inscrire(etudiant, motDePasse), refus -> {
            if (refus != null) {
                Dialogs.erreur("Inscription", refus);
                return;
            }
            Dialogs.info("Inscription", "Votre inscription a bien été enregistrée.",
                    "Elle doit être validée par l'administration avant votre première connexion.");
            ((Stage) btnSignin.getScene().getWindow()).close();
        });
    }

    /** Message d'erreur sur le formulaire, ou null s'il est valide. */
    private String verifier() {
        String code = txtMassar.getText().trim();
        if (code.isEmpty() || code.length() > 20 || txtNomComplet.getText().trim().split("\\s+", 2).length < 2) {
            return "Le code Massar, le nom et le prénom sont obligatoires.";
        }
        if (CBGroupe.getValue() == null || (!HommeRadio.isSelected() && !FemmeRadio.isSelected())) {
            return "Choisissez votre groupe et votre sexe.";
        }
        if (txtPassword12.getText().isEmpty()) {
            return "Le mot de passe est obligatoire.";
        }
        return Saisie.verifierCompte(Saisie.date(DateNaissance), txtUsername.getText(), txtPassword12.getText());
    }

    /** Inscrit l'étudiant, ou renvoie pourquoi c'est refusé (code Massar ou nom d'utilisateur déjà pris). */
    private String inscrire(Etudiant etudiant, String motDePasse) throws SQLException {
        if (etudiants.trouver(etudiant.getCodeMassar()) != null) {
            return "Le code Massar " + etudiant.getCodeMassar() + " est déjà inscrit.";
        }
        if (new UtilisateurRepository().estPris(etudiant.getUsername(), null, null)) {
            return "Le nom d'utilisateur " + etudiant.getUsername() + " est déjà utilisé.";
        }
        etudiant.setMotDePasse(MotDePasseService.hacher(motDePasse));
        etudiants.inscrire(etudiant);
        return null;
    }

    @FXML
    public void GoBackSignIn_click() {
        ((Stage) btnSignup.getScene().getWindow()).close();
    }
}
