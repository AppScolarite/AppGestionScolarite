package com.appscolarite.ui;

import com.appscolarite.Session;
import com.appscolarite.db.Gestionnaire_De_Connection;
import com.appscolarite.model.Role;
import com.appscolarite.model.Utilisateur;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;


public class LoginController implements Initializable {

    @FXML
    private ImageView btnClose;
    @FXML
    private Button btnSignup;
    @FXML
    private Button btnSignin;
    @FXML
    private TextField txtUsername;
    @FXML
    private PasswordField txtPassword;
    @FXML
    private Label wrongLbl;


    @FXML
    public void CLose_Login_CLick(MouseEvent e) {
        Stage stage = (Stage) btnClose.getScene().getWindow();
        stage.close();
    }

    @FXML
    public void signIn_CLick() throws Exception {
        Session.fermer();

        Gestionnaire_De_Connection connectionClass = new Gestionnaire_De_Connection();
        Connection connection = connectionClass.getConnection();
        String username = txtUsername.getText();
        String password = txtPassword.getText();

//      Test Pour Etudiant
        String query = "select code_massar,concat(nom, ' ' , prenom) as nomEtudiant, username, mot_de_passe from Etudiant where username = ? and mot_de_passe = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setString(1, username);
        preparedStatement.setString(2, password);

        ResultSet Reader = preparedStatement.executeQuery();
        if (!Reader.next()) {
            wrongLbl.setVisible(true);
        } else {
            Session.ouvrir(new Utilisateur(Role.ETUDIANT, Reader.getString("code_massar"), Reader.getString("nomEtudiant")));
            ouvrirAccueil();
        }

        String queryPersonnel = "select id_personnel,concat(nom_personnel,' ',prenom_personnel) as NomPersonnel, username, mot_de_passe from personnel where username = ? and mot_de_passe = ?";
        PreparedStatement preparedStatementP = connection.prepareStatement(queryPersonnel);
        preparedStatementP.setString(1, username);
        preparedStatementP.setString(2, password);

        ResultSet resultSetP = preparedStatementP.executeQuery();
        if (!resultSetP.next()) {
            wrongLbl.setVisible(true);
        } else {
            Session.ouvrir(new Utilisateur(Role.ADMIN, resultSetP.getString("id_personnel"), resultSetP.getString("NomPersonnel")));
            ouvrirAccueil();
        }

//        Test Pour Prof
        String queryProf = "  select Code_Pro_Nationnal,concat(nom,' ',prenom) as NomProf, username, mot_de_passe from PROFESSEUR where username = ? and mot_de_passe = ?";
        PreparedStatement preparedStatementPr = connection.prepareStatement(queryProf);
        preparedStatementPr.setString(1, username);
        preparedStatementPr.setString(2, password);

        ResultSet resultSetPr = preparedStatementPr.executeQuery();
        if (!resultSetPr.next()) {
            wrongLbl.setVisible(true);
        } else {
            Session.ouvrir(new Utilisateur(Role.PROFESSEUR, resultSetPr.getString("Code_Pro_Nationnal"), resultSetPr.getString("NomProf")));
            ouvrirAccueil();
        }
    }

    private void ouvrirAccueil() {
        Navigator.open("Home", StageStyle.TRANSPARENT);
        ((Stage) btnSignup.getScene().getWindow()).close();
    }

    @FXML
    public void Inscrire_Click() {
        Navigator.open("inscrire", StageStyle.UNDECORATED);
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
    }
}
