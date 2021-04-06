package com.appscolarite.ui;

import javafx.scene.control.Alert;
import javafx.scene.layout.Region;

public final class Dialogs {

    private Dialogs() {
    }

    public static void info(String titre, String entete, String message) {
        afficher(Alert.AlertType.INFORMATION, titre, entete, message);
    }

    public static void erreur(String titre, String message) {
        afficher(Alert.AlertType.ERROR, titre, null, message);
    }

    private static void afficher(Alert.AlertType type, String titre, String entete, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(titre);
        alert.setHeaderText(entete);
        alert.setContentText(message);
        // Sans cette hauteur minimale, un message sur deux lignes est coupé par « … ».
        alert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
        alert.showAndWait();
    }
}
