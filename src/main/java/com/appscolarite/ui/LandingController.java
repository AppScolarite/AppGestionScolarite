package com.appscolarite.ui;

import com.appscolarite.db.Database;
import com.appscolarite.db.ParametresConnexion;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

/** Écran de démarrage : affiché le temps de préparer la base (migrations Flyway). */
public class LandingController implements Initializable {

    private static final long DUREE_MINIMALE = 1500;

    @FXML
    private Button btnClose;

    @FXML
    private ProgressBar progressBar;

    // Les paramètres saisis ne sont enregistrés qu'une fois la connexion réussie.
    private boolean saisis;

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
            if (saisis) {
                enregistrerParametres();
            }
            goTologin();
            btnClose_Click();
        });
        migration.setOnFailed(e -> {
            Optional<ParametresConnexion> parametres = ConnexionDialog.demander(Database.parametres(),
                    Dialogs.cause(migration.getException()).getMessage());
            if (parametres.isPresent()) {
                Database.utiliser(parametres.get());
                saisis = true;
                preparerBase();
            } else {
                btnClose_Click();
            }
        });
        Thread thread = new Thread(migration);
        thread.setDaemon(true);
        thread.start();
    }

    private void enregistrerParametres() {
        try {
            Database.parametres().enregistrer();
        } catch (IOException e) {
            Dialogs.erreur("Paramètres de connexion", "Impossible d'enregistrer "
                    + ParametresConnexion.fichierUtilisateur() + " :\n" + e.getMessage());
        }
    }
}
