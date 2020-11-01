package com.appscolarite.ui;

import com.appscolarite.Session;
import com.appscolarite.model.Utilisateur;
import com.appscolarite.repository.UtilisateurRepository;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.sql.SQLException;
import java.util.Optional;

public class LoginController {

    @FXML
    private ImageView btnClose;
    @FXML
    private Button btnSignup;
    @FXML
    private TextField txtUsername;
    @FXML
    private PasswordField txtPassword;
    @FXML
    private Label wrongLbl;

    private final UtilisateurRepository utilisateurs = new UtilisateurRepository();

    @FXML
    public void CLose_Login_CLick(MouseEvent e) {
        ((Stage) btnClose.getScene().getWindow()).close();
    }

    @FXML
    public void signIn_CLick() throws SQLException {
        Optional<Utilisateur> utilisateur = utilisateurs.trouver(txtUsername.getText(), txtPassword.getText());
        wrongLbl.setVisible(utilisateur.isEmpty());
        if (utilisateur.isPresent()) {
            Session.ouvrir(utilisateur.get());
            Navigator.open("Home", StageStyle.TRANSPARENT);
            ((Stage) btnSignup.getScene().getWindow()).close();
        }
    }

    @FXML
    public void Inscrire_Click() {
        Navigator.open("inscrire", StageStyle.UNDECORATED);
    }
}
