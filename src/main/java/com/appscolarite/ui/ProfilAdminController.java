package com.appscolarite.ui;

import com.appscolarite.Session;
import com.appscolarite.model.Personnel;
import com.appscolarite.model.Role;
import com.appscolarite.repository.PersonnelRepository;
import com.appscolarite.repository.UtilisateurRepository;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class ProfilAdminController implements Initializable {

    @FXML
    private Label complet_esg1;
    @FXML
    private DatePicker date_naiss_admin;
    @FXML
    private Text txt_sexe_pers;
    @FXML
    private TextField user_txt_pers;
    @FXML
    private PasswordField pw_txt_pers;
    @FXML
    private TextField email_pers;
    @FXML
    private TextField tel_pers;
    @FXML
    private TextArea adresse_pers;

    private final PersonnelRepository personnels = new PersonnelRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        charger();
    }

    private void charger() {
        try {
            Personnel personnel = personnels.trouver(Integer.parseInt(Session.identifiant()));
            complet_esg1.setText(personnel.getNom() + " " + personnel.getPrenom());
            date_naiss_admin.setValue(personnel.getDateNaissance());
            email_pers.setText(personnel.getEmail());
            tel_pers.setText(personnel.getTelephone());
            txt_sexe_pers.setText(personnel.getSexe());
            adresse_pers.setText(personnel.getAdresse());
            user_txt_pers.setText(personnel.getUsername());
            pw_txt_pers.clear();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void enregistrer() {
        String erreur = Saisie.verifierCompte(date_naiss_admin.getValue(), user_txt_pers.getText(), pw_txt_pers.getText());
        if (erreur != null) {
            Dialogs.erreur("Mon profil", erreur);
            return;
        }
        Personnel personnel = new Personnel();
        personnel.setId(Integer.parseInt(Session.identifiant()));
        personnel.setDateNaissance(date_naiss_admin.getValue());
        personnel.setEmail(email_pers.getText());
        personnel.setTelephone(tel_pers.getText());
        personnel.setAdresse(adresse_pers.getText());
        personnel.setUsername(user_txt_pers.getText());
        personnel.setMotDePasse(Saisie.nouveauMotDePasse(pw_txt_pers.getText()));
        try {
            if (new UtilisateurRepository().estPris(user_txt_pers.getText(), Role.ADMIN, Session.identifiant())) {
                Dialogs.erreur("Mon profil", "Le nom d'utilisateur " + user_txt_pers.getText() + " est déjà utilisé.");
                return;
            }
            personnels.mettreAJourProfil(personnel);
        } catch (SQLException e) {
            Dialogs.erreur("Mon profil", "Enregistrement impossible : " + e.getMessage());
            return;
        }
        Dialogs.info("Modifié avec succées", "Vos données sont bien à jour .", "Informations actualisées.");
        charger();
    }
}
