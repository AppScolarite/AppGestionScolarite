package com.appscolarite.ui;

import com.appscolarite.Session;
import com.appscolarite.model.Role;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

/** Écran principal : menu selon le rôle et zone où s'affichent les panneaux. */
public class HomeController implements Initializable {

    @FXML
    private VBox VboxMenu;
    @FXML
    private Pane contenu;
    @FXML
    private ProgressIndicator chargement;
    @FXML
    private Label userLBL;
    @FXML
    private ImageView imgUser;
    @FXML
    private Button btnAccueil;
    @FXML
    private Button btnProfil_etd;
    @FXML
    private Button btnGestion;
    @FXML
    private Button btnGestionProf;
    @FXML
    private Button btnStatistiques;
    @FXML
    private Button btnStatistiquesetudiant;
    @FXML
    private Button btnNotes;
    @FXML
    private Button btnListes;
    @FXML
    private Button btnAlert;
    @FXML
    private Button btnLogOut;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        Navigator.setContenu(contenu);
        Taches.setIndicateur(chargement);
        userLBL.setText(Session.nomComplet());

        if (Session.est(Role.ETUDIANT)) {
            VboxMenu.getChildren().removeAll(btnListes, btnStatistiques, btnGestion, btnAlert, btnGestionProf);
            btnStatistiquesetudiant.setVisible(true);
            btnNotes.setVisible(true);
            imgUser.setImage(Navigator.image("graduation.png"));
        } else if (Session.est(Role.PROFESSEUR)) {
            VboxMenu.getChildren().removeAll(btnStatistiques, btnGestion, btnStatistiquesetudiant, btnGestionProf);
            btnListes.setVisible(true);
            btnAlert.setVisible(true);
            imgUser.setImage(Navigator.image("prof.png"));
        } else {
            VboxMenu.getChildren().removeAll(btnListes, btnAlert, btnStatistiquesetudiant);
            btnGestionProf.setVisible(true);
            btnGestion.setVisible(true);
            btnStatistiques.setVisible(true);
        }
        afficherAccueil();
    }

    private void afficher(Button bouton, String panneau) {
        for (Button b : List.of(btnAccueil, btnProfil_etd, btnGestion, btnGestionProf, btnStatistiques,
                btnStatistiquesetudiant, btnNotes, btnListes, btnAlert)) {
            b.setEffect(null);
        }
        bouton.setEffect(new DropShadow());
        Navigator.afficher(panneau);
    }

    @FXML
    private void afficherAccueil() {
        afficher(btnAccueil, "Accueil");
    }

    @FXML
    private void afficherProfil() {
        if (Session.est(Role.ETUDIANT)) {
            afficher(btnProfil_etd, "ProfilEtudiant");
        } else if (Session.est(Role.PROFESSEUR)) {
            afficher(btnProfil_etd, "ProfilProfesseur");
        } else {
            afficher(btnProfil_etd, "ProfilAdmin");
        }
    }

    @FXML
    private void afficherEtudiants() {
        afficher(btnGestion, "Etudiants");
    }

    @FXML
    private void afficherProfesseurs() {
        afficher(btnGestionProf, "Professeurs");
    }

    @FXML
    private void afficherStatistiquesAdmin() {
        afficher(btnStatistiques, "StatistiquesAdmin");
    }

    @FXML
    private void afficherStatistiquesEtudiant() {
        afficher(btnStatistiquesetudiant, "StatistiquesEtudiant");
    }

    @FXML
    private void afficherMesNotes() {
        afficher(btnNotes, "MesNotes");
    }

    @FXML
    private void afficherNotesProfesseur() {
        afficher(btnListes, "NotesProfesseur");
    }

    @FXML
    private void afficherAlerteControle() {
        afficher(btnAlert, "AlerteControle");
    }

    @FXML
    private void deconnecter() {
        Session.fermer();
        Navigator.open("Login", StageStyle.UNDECORATED);
        fenetre().close();
    }

    @FXML
    private void fermer() {
        fenetre().close();
    }

    @FXML
    private void reduire() {
        fenetre().setIconified(true);
    }

    private Stage fenetre() {
        return (Stage) contenu.getScene().getWindow();
    }
}
