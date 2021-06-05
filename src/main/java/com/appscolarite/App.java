package com.appscolarite;

import com.appscolarite.ui.Dialogs;
import com.appscolarite.ui.Navigator;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class App extends Application {
    private static final String[] POLICES = {
            "Lato-Regular", "Lato-Italic", "Lato-Bold", "Lato-BoldItalic", "Lato-Black", "RussoOne-Regular"};

    private double x, y;

    @Override
    public void start(Stage primaryStage) {
        // Une exception non gérée d'un écran (base arrêtée…) s'affiche au lieu d'être seulement écrite en console.
        Thread.currentThread().setUncaughtExceptionHandler((thread, e) -> {
            e.printStackTrace();
            Platform.runLater(() -> Dialogs.erreur(e));
        });
        for (String police : POLICES) {
            Font.loadFont(App.class.getResource("/com/appscolarite/fonts/" + police + ".ttf").toExternalForm(), 12);
        }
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
