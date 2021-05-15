package com.appscolarite.ui;

import com.appscolarite.Session;
import com.appscolarite.model.Actualite;
import com.appscolarite.model.AlerteControle;
import com.appscolarite.model.Role;
import com.appscolarite.repository.ActualiteRepository;
import com.appscolarite.repository.AlerteRepository;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.StageStyle;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class AccueilController implements Initializable {

    @FXML
    private ImageView img1_Accueil;
    @FXML
    private ImageView img2_Accueil;
    @FXML
    private ImageView img3_Accueil;
    @FXML
    private Label labelinfo_Accueil;
    @FXML
    private VBox vbox_messagerie;
    @FXML
    private ScrollPane scroll;
    @FXML
    private Button btn_AjoutNews;
    @FXML
    private Button btn_refresh;

    private final ActualiteRepository actualites = new ActualiteRepository();
    private final AlerteRepository alertes = new AlerteRepository();
    private double hauteurInitiale;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        boolean admin = Session.est(Role.ADMIN);
        btn_AjoutNews.setVisible(admin);
        btn_refresh.setVisible(admin);
        hauteurInitiale = vbox_messagerie.getPrefHeight();
        charger();
    }

    private void charger() {
        vbox_messagerie.getChildren().clear();
        vbox_messagerie.setPrefHeight(hauteurInitiale);
        vbox_messagerie.setSpacing(30);
        boolean etudiant = Session.est(Role.ETUDIANT);
        String identifiant = Session.identifiant();
        Taches.lancer(() -> etudiant ? alertes.listerPourEtudiant(identifiant) : List.<AlerteControle>of(), liste -> {
            for (AlerteControle alerte : liste) {
                img3_Accueil.setVisible(true);
                ajouter(String.format("Pour les étudiants du groupe : %s ,Vous avez un controle le %s , à partir de %s jusqu'à %s , la date reste alors %s !\n"
                                + "Plus d'information : %s",
                        alerte.getGroupe(), alerte.getDate(), alerte.getHeureDebut(), alerte.getHeureFin(), alerte.getStatut(), alerte.getDescription()),
                        Color.valueOf("#24ACF2"));
            }
            Taches.lancer(actualites::lister, publiees -> {
                for (Actualite actualite : publiees) {
                    ajouter("sujet : " + actualite.getSujet() + "\n\n" + actualite.getDescription() + "\n\nPar Mr/Mme : " + actualite.getAuteur(),
                            Color.BLACK);
                }
            });
        });
    }

    private void ajouter(String texte, Color couleurOmbre) {
        labelinfo_Accueil.setVisible(false);
        img1_Accueil.setVisible(false);
        img2_Accueil.setVisible(false);
        vbox_messagerie.setVisible(true);
        scroll.setVisible(true);

        TextArea zone = new TextArea(texte);
        zone.setPrefHeight(150);
        zone.setMaxHeight(150);
        zone.setMinHeight(150);
        zone.setEditable(false);
        zone.setWrapText(true);
        zone.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        DropShadow ombre = new DropShadow();
        ombre.setColor(couleurOmbre);
        zone.setEffect(ombre);
        zone.getStylesheets().add(getClass().getResource("/com/appscolarite/css/AccueilStyle.css").toExternalForm());

        vbox_messagerie.getChildren().add(zone);
        vbox_messagerie.setPrefHeight(vbox_messagerie.getPrefHeight() + 150);
    }

    @FXML
    private void refresh_click() {
        charger();
    }

    @FXML
    private void btn_AjoutNews_click() {
        Navigator.open("AjoutActualite", StageStyle.TRANSPARENT);
    }
}
