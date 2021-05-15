package com.appscolarite;

import com.appscolarite.db.Database;
import com.appscolarite.ui.Dialogs;
import com.appscolarite.ui.Navigator;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class App extends Application {
    private double x, y;

    @Override
    public void init() {
        try {
            Database.migrate();
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void start(Stage primaryStage) {
        // Une exception non gérée d'un écran (base arrêtée…) s'affiche au lieu d'être seulement écrite en console.
        Thread.currentThread().setUncaughtExceptionHandler((thread, e) -> {
            e.printStackTrace();
            Platform.runLater(() -> Dialogs.erreur(e));
        });
        Parent root = Navigator.load("LandingPage");
        primaryStage.initStyle(StageStyle.TRANSPARENT);
        root.setOnMousePressed(event -> {
            x = event.getSceneX();
            y = event.getSceneY();
        });
        root.setOnMouseDragged(event -> {
            primaryStage.setX(event.getScreenX() - x);
            primaryStage.setY(event.getScreenY() - y);
        });
        Navigator.show(primaryStage, root);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
