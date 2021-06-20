package com.appscolarite.ui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.io.UncheckedIOException;

public final class Navigator {

    private static final String VIEWS = "/com/appscolarite/views/";
    private static final String IMAGES = "/com/appscolarite/images/";
    static final String THEME = Navigator.class.getResource("/com/appscolarite/css/theme.css").toExternalForm();

    private static Pane contenu;

    private Navigator() {
    }

    /** Zone de l'écran principal où s'affichent les panneaux. */
    public static void setContenu(Pane pane) {
        contenu = pane;
    }

    public static void afficher(String view) {
        contenu.getChildren().setAll(load(view));
    }

    public static Parent load(String view) {
        try {
            return FXMLLoader.load(Navigator.class.getResource(VIEWS + view + ".fxml"));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public static Stage open(String view, StageStyle style) {
        Stage stage = new Stage(style);
        show(stage, load(view));
        return stage;
    }

    public static void show(Stage stage, Parent root) {
        Scene scene = new Scene(root);
        scene.getStylesheets().add(THEME);
        if (stage.getStyle() == StageStyle.TRANSPARENT) {
            scene.setFill(Color.TRANSPARENT);
        }
        stage.setScene(scene);
        stage.setTitle("Gestion de scolarité");
        stage.getIcons().add(image("LoginIcons/icons8_Google_Wallet_50px.png"));
        stage.show();
    }

    public static Image image(String path) {
        return new Image(Navigator.class.getResourceAsStream(IMAGES + path));
    }
}
