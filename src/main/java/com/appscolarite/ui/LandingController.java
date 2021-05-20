package com.appscolarite.ui;

import com.appscolarite.db.Database;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.net.URL;
import java.util.ResourceBundle;

/** Écran de démarrage : affiché le temps de préparer la base (migrations Flyway). */
public class LandingController implements Initializable {

    private static final long DUREE_MINIMALE = 1500;

    @FXML
    private Button btnClose;

    @FXML
    private ProgressBar progressBar;

    public void goTologin() {
        Navigator.open("Login", StageStyle.UNDECORATED);
    }

    @FXML
    public void btnClose_Click() {
        Stage stage = (Stage) btnClose.getScene().getWindow();
        stage.close();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        progressBar.setProgress(ProgressBar.INDETERMINATE_PROGRESS);
        preparerBase();
    }

    private void preparerBase() {
        Task<Void> migration = new Task<>() {
            @Override
            protected Void call() throws InterruptedException {
                long debut = System.currentTimeMillis();
                Database.migrate();
                // Base déjà à jour : l'écran ne ferait que clignoter.
                Thread.sleep(Math.max(0, DUREE_MINIMALE - (System.currentTimeMillis() - debut)));
                return null;
            }
        };
        migration.setOnSucceeded(e -> {
            goTologin();
            btnClose_Click();
        });
        migration.setOnFailed(e -> {
            if (Dialogs.confirmer("Démarrage", "La base de données est inaccessible :\n"
                    + Dialogs.cause(migration.getException()).getMessage() + "\n\nRéessayer ?")) {
                preparerBase();
            } else {
                btnClose_Click();
            }
        });
        Thread thread = new Thread(migration);
        thread.setDaemon(true);
        thread.start();
    }
}
