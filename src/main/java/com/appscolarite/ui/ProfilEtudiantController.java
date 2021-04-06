package com.appscolarite.ui;

import com.appscolarite.Session;
import com.appscolarite.model.Etudiant;
import com.appscolarite.model.Role;
import com.appscolarite.repository.EtudiantRepository;
import com.appscolarite.repository.UtilisateurRepository;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class ProfilEtudiantController implements Initializable {

    @FXML
    private Label complet_etd;
    @FXML
    private Label cne_etd;
    @FXML
    private Label txt_group;
    @FXML
    private DatePicker date_naiss_etd;
    @FXML
    private DatePicker date_insc_etd;
    @FXML
    private TextField email_etd;
    @FXML
    private TextField tel_etd;
    @FXML
    private Text txt_sexe;
    @FXML
    private TextArea adr_etd;
    @FXML
    private TextField user_txt;
    @FXML
    private PasswordField pw_txt;
    @FXML
    private CheckBox ck_redouble;

    private final EtudiantRepository etudiants = new EtudiantRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        date_insc_etd.setDisable(true);
        ck_redouble.setDisable(true);
        charger();
    }

    private void charger() {
        try {
            Etudiant etudiant = etudiants.trouver(Session.identifiant());
            cne_etd.setText(etudiant.getCodeMassar());
            complet_etd.setText(etudiant.getNom() + " " + etudiant.getPrenom());
            date_naiss_etd.setValue(etudiant.getDateNaissance());
            date_insc_etd.setValue(etudiant.getDateInscription());
            email_etd.setText(etudiant.getEmail());
            tel_etd.setText(etudiant.getTelephone());
            txt_sexe.setText(etudiant.getSexe());
            adr_etd.setText(etudiant.getAdresse());
            txt_group.setText(etudiant.getGroupe());
            user_txt.setText(etudiant.getUsername());
            pw_txt.clear();
            ck_redouble.setSelected(etudiant.isRedoublant());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void enregistrer() {
        String erreur = Saisie.verifierCompte(date_naiss_etd.getValue(), user_txt.getText(), pw_txt.getText());
        if (erreur != null) {
            Dialogs.erreur("Mon profil", erreur);
            return;
        }
        Etudiant etudiant = new Etudiant();
        etudiant.setCodeMassar(cne_etd.getText());
        etudiant.setDateNaissance(date_naiss_etd.getValue());
        etudiant.setEmail(email_etd.getText());
        etudiant.setTelephone(tel_etd.getText());
        etudiant.setAdresse(adr_etd.getText());
        etudiant.setUsername(user_txt.getText());
        etudiant.setMotDePasse(Saisie.nouveauMotDePasse(pw_txt.getText()));
        try {
            if (new UtilisateurRepository().estPris(user_txt.getText(), Role.ETUDIANT, Session.identifiant())) {
                Dialogs.erreur("Mon profil", "Le nom d'utilisateur " + user_txt.getText() + " est déjà utilisé.");
                return;
            }
            etudiants.mettreAJourProfil(etudiant);
        } catch (SQLException e) {
            Dialogs.erreur("Mon profil", "Enregistrement impossible : " + e.getMessage());
            return;
        }
        Dialogs.info("Modifié avec succées", "Vos données sont bien à jour .", "Informations actualisées.");
        charger();
    }
}
