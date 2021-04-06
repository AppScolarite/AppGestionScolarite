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
        if (new UtilisateurRepository().estPris(txtUsername.getText(), null, null)) {
            Dialogs.erreur("Inscription", "Le nom d'utilisateur " + txtUsername.getText() + " est déjà utilisé.");
            return;
        }
        String[] nomComplet = txtNomComplet.getText().trim().split(" ", 2);

        Etudiant etudiant = new Etudiant();
        etudiant.setCodeMassar(txtMassar.getText());
        etudiant.setNom(nomComplet[0]);
        etudiant.setPrenom(nomComplet.length > 1 ? nomComplet[1] : "");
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

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Inscription");
        alert.setContentText("Votre inscription a été bien effectué");
        alert.showAndWait();
        ((Stage) btnSignin.getScene().getWindow()).close();
    }

    @FXML
    public void GoBackSignIn_click() {
        ((Stage) btnSignup.getScene().getWindow()).close();
    }
}
