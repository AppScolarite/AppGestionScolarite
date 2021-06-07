package com.appscolarite.ui;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.Region;

import java.sql.SQLException;

public final class Dialogs {

    private Dialogs() {
    }

    public static void info(String titre, String entete, String message) {
        afficher(new Alert(Alert.AlertType.INFORMATION), titre, entete, message);
    }

    public static void erreur(String titre, String message) {
        afficher(new Alert(Alert.AlertType.ERROR), titre, null, message);
    }

    /** Erreur technique : la base de données est mise en avant si elle est en cause. */
    public static void erreur(Throwable e) {
        Throwable cause = cause(e);
        String entete = cause instanceof SQLException
                ? "La base de données est inaccessible ou a refusé l'opération."
                : "Une erreur inattendue s'est produite.";
        afficher(new Alert(Alert.AlertType.ERROR), "Erreur", entete, cause.getMessage());
    }

    /** L'erreur SQL à l'origine de e, sinon sa cause la plus profonde. */
    static Throwable cause(Throwable e) {
        Throwable cause = e;
        while (!(cause instanceof SQLException) && cause.getCause() != null) {
            cause = cause.getCause();
        }
        return cause;
    }

    public static boolean confirmer(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        afficher(alert, titre, null, message);
        return alert.getResult() == ButtonType.OK;
    }

    private static void afficher(Alert alert, String titre, String entete, String message) {
        alert.setTitle(titre);
        alert.setHeaderText(entete);
        alert.setContentText(message);
        // Sans cette hauteur minimale, un message sur deux lignes est coupé par « … ».
        alert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
        alert.getDialogPane().getStylesheets().add(Navigator.THEME);
        alert.showAndWait();
    }
}
