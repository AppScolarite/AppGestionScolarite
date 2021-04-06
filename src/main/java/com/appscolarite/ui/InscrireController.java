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
        try {
            CBGroupe.getItems().setAll(new GroupeRepository().lister());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void sinscrire_Click() throws SQLException {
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
        etudiant.setMotDePasse(MotDePasseService.hacher(txtPassword12.getText()));
        etudiants.inscrire(etudiant);

        Dialogs.info("Inscription", "Votre inscription a bien été enregistrée.",
                "Elle doit être validée par l'administration avant votre première connexion.");
        ((Stage) btnSignin.getScene().getWindow()).close();
    }

    /** Message d'erreur sur le formulaire, ou null s'il est valide. */
    private String verifier() throws SQLException {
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
        String erreur = Saisie.verifierCompte(DateNaissance.getValue(), txtUsername.getText(), txtPassword12.getText());
        if (erreur != null) {
            return erreur;
        }
        if (etudiants.trouver(code) != null) {
            return "Le code Massar " + code + " est déjà inscrit.";
        }
        if (new UtilisateurRepository().estPris(txtUsername.getText(), null, null)) {
            return "Le nom d'utilisateur " + txtUsername.getText() + " est déjà utilisé.";
        }
        return null;
    }

    @FXML
    public void GoBackSignIn_click() {
        ((Stage) btnSignup.getScene().getWindow()).close();
    }
}
