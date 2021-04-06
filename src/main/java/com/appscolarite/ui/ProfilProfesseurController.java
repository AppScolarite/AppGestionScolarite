package com.appscolarite.ui;

import com.appscolarite.Session;
import com.appscolarite.model.Professeur;
import com.appscolarite.model.Role;
import com.appscolarite.repository.ProfesseurRepository;
import com.appscolarite.repository.UtilisateurRepository;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class ProfilProfesseurController implements Initializable {

    @FXML
    private Label complet_esg;
    @FXML
    private Label cin_esg;
    @FXML
    private Label code_esg;
    @FXML
    private DatePicker date_naiss_esg;
    @FXML
    private DatePicker date_ctr_esg;
    @FXML
    private TextField email_esg;
    @FXML
    private TextField tel_esg;
    @FXML
    private ComboBox<String> combo_situation;
    @FXML
    private ComboBox<String> combo_contrat;
    @FXML
    private Text txt_sexe_esg;
    @FXML
    private TextField user_txt_esg;
    @FXML
    private PasswordField pw_txt_esg;
    @FXML
    private TextArea adr_esg;

    private final ProfesseurRepository professeurs = new ProfesseurRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        date_ctr_esg.setDisable(true);
        combo_situation.getItems().setAll("Celibataire", "Marié(e)", "divorcé(e)");
        combo_contrat.getItems().setAll("CDD", "CDI");
        charger();
    }

    private void charger() {
        try {
            Professeur professeur = professeurs.trouver(Session.identifiant());
            cin_esg.setText(professeur.getCin());
            code_esg.setText(professeur.getCode());
            complet_esg.setText(professeur.getNom() + " " + professeur.getPrenom());
            date_naiss_esg.setValue(professeur.getDateNaissance());
            date_ctr_esg.setValue(professeur.getDateDebutContrat());
            email_esg.setText(professeur.getEmail());
            tel_esg.setText(professeur.getTelephone());
            txt_sexe_esg.setText(professeur.getSexe());
            adr_esg.setText(professeur.getAdresse());
            user_txt_esg.setText(professeur.getUsername());
            pw_txt_esg.clear();
            combo_situation.setValue(professeur.getSituationFamiliale());
            combo_contrat.setValue(professeur.getTypeContrat());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void enregistrer() {
        String erreur = Saisie.verifierCompte(date_naiss_esg.getValue(), user_txt_esg.getText(), pw_txt_esg.getText());
        if (erreur == null && (combo_contrat.getValue() == null || combo_situation.getValue() == null)) {
            erreur = "Choisissez le type de contrat et la situation familiale.";
        }
        if (erreur != null) {
            Dialogs.erreur("Mon profil", erreur);
            return;
        }
        Professeur professeur = new Professeur();
        professeur.setCode(code_esg.getText());
        professeur.setDateNaissance(date_naiss_esg.getValue());
        professeur.setEmail(email_esg.getText());
        professeur.setTelephone(tel_esg.getText());
        professeur.setAdresse(adr_esg.getText());
        professeur.setUsername(user_txt_esg.getText());
        professeur.setMotDePasse(Saisie.nouveauMotDePasse(pw_txt_esg.getText()));
        professeur.setTypeContrat(combo_contrat.getValue());
        professeur.setSituationFamiliale(combo_situation.getValue());
        try {
            if (new UtilisateurRepository().estPris(user_txt_esg.getText(), Role.PROFESSEUR, Session.identifiant())) {
                Dialogs.erreur("Mon profil", "Le nom d'utilisateur " + user_txt_esg.getText() + " est déjà utilisé.");
                return;
            }
            professeurs.mettreAJourProfil(professeur);
        } catch (SQLException e) {
            Dialogs.erreur("Mon profil", "Enregistrement impossible : " + e.getMessage());
            return;
        }
        Dialogs.info("Modifié avec succées", "Vos données sont bien à jour .", "Informations actualisées.");
        charger();
    }
}
