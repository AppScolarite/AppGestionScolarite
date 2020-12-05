package com.appscolarite.ui;

import javafx.scene.control.Alert;

public final class Dialogs {

    private Dialogs() {
    }

    public static void info(String titre, String entete, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titre);
        alert.setHeaderText(entete);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
