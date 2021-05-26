package com.appscolarite.ui;

import com.appscolarite.Session;
import com.appscolarite.model.Role;
import com.appscolarite.model.Utilisateur;
import com.appscolarite.repository.EtudiantRepository;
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


public class LoginController {

    @FXML
    private ImageView btnClose;
    @FXML
    private Button btnSignin;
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
    public void signIn_CLick() {
        String username = txtUsername.getText();
        String motDePasse = txtPassword.getText();
        Taches.lancer(btnSignin, () -> utilisateurs.trouver(username, motDePasse), trouve -> {
            wrongLbl.setVisible(trouve.isEmpty());
            if (trouve.isEmpty()) {
                return;
            }
            Utilisateur utilisateur = trouve.get();
            if (utilisateur.getRole() != Role.ETUDIANT) {
                ouvrir(utilisateur);
                return;
            }
            Taches.lancer(btnSignin, () -> new EtudiantRepository().inscriptionValidee(utilisateur.getIdentifiant()), validee -> {
                if (validee) {
                    ouvrir(utilisateur);
                } else {
                    Dialogs.info("Connexion", "Inscription en attente.", "Votre inscription doit être validée par l'administration.");
                }
            });
        });
    }

    private void ouvrir(Utilisateur utilisateur) {
        Session.ouvrir(utilisateur);
        Navigator.open("Home", StageStyle.TRANSPARENT);
        ((Stage) btnSignup.getScene().getWindow()).close();
    }

    @FXML
    private void motDePasseOublie() {
        Dialogs.info("Mot de passe oublié", "Adressez-vous à l'administration de l'établissement.",
                "La réinitialisation en ligne n'est pas encore disponible.");
    }

    @FXML
    public void Inscrire_Click() {
        Navigator.open("inscrire", StageStyle.UNDECORATED);
    }
}
