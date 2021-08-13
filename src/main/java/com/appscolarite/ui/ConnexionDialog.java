package com.appscolarite.ui;

import com.appscolarite.db.ParametresConnexion;
import javafx.application.Platform;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;

import java.util.Optional;

/** Saisie du serveur de base de données quand il est injoignable. */
public final class ConnexionDialog {

    private ConnexionDialog() {
    }

    public static Optional<ParametresConnexion> demander(ParametresConnexion actuels, String erreur) {
        Dialog<ParametresConnexion> dialog = new Dialog<>();
        dialog.setTitle("Paramètres de connexion");
        dialog.setHeaderText("La base de données est inaccessible :\n" + erreur);

        TextField serveur = new TextField(actuels.serveur());
        TextField port = new TextField(String.valueOf(actuels.port()));
        TextField base = new TextField(actuels.base());
        TextField utilisateur = new TextField(actuels.utilisateur());
        PasswordField motDePasse = new PasswordField();
        motDePasse.setText(actuels.motDePasse());
        port.textProperty().addListener((obs, avant, apres) -> {
            if (!apres.matches("\\d{0,5}")) {
                port.setText(avant);
            }
        });

        GridPane grille = new GridPane();
        grille.setHgap(10);
        grille.setVgap(10);
        grille.addRow(0, new Label("Serveur"), serveur);
        grille.addRow(1, new Label("Port"), port);
        grille.addRow(2, new Label("Base"), base);
        grille.addRow(3, new Label("Utilisateur"), utilisateur);
        grille.addRow(4, new Label("Mot de passe"), motDePasse);
        grille.add(new Label("Enregistré dans " + ParametresConnexion.fichierUtilisateur()), 0, 5, 2, 1);

        ButtonType connecter = new ButtonType("Se connecter", ButtonBar.ButtonData.OK_DONE);
        ButtonType quitter = new ButtonType("Quitter", ButtonBar.ButtonData.CANCEL_CLOSE);
        dialog.getDialogPane().getButtonTypes().addAll(connecter, quitter);
        dialog.getDialogPane().setContent(grille);
        dialog.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
        dialog.getDialogPane().getStylesheets().add(Navigator.THEME);
        dialog.getDialogPane().lookupButton(connecter).disableProperty().bind(
                serveur.textProperty().isEmpty().or(port.textProperty().isEmpty()).or(base.textProperty().isEmpty()));

        dialog.setResultConverter(bouton -> bouton == connecter
                ? ParametresConnexion.de(serveur.getText().trim(), Integer.parseInt(port.getText()),
                        base.getText().trim(), utilisateur.getText().trim(), motDePasse.getText())
                : null);
        Platform.runLater(motDePasse::requestFocus);
        return dialog.showAndWait();
    }
}
