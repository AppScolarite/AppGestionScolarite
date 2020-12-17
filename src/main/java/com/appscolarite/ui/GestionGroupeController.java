package com.appscolarite.ui;

import com.appscolarite.model.Branche;
import com.appscolarite.model.Matiere;
import com.appscolarite.model.Niveau;
import com.appscolarite.repository.BrancheRepository;
import com.appscolarite.repository.GroupeRepository;
import com.appscolarite.repository.MatiereRepository;
import com.appscolarite.repository.NiveauRepository;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.FlowPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class GestionGroupeController implements Initializable {

    @FXML
    private ComboBox<Matiere> cb_branche;
    @FXML
    private ComboBox<Branche> cb_brc;
    @FXML
    private ComboBox<Niveau> cb_niveau;
    @FXML
    private FlowPane floawLayout_matiere;
    @FXML
    private TextField titleGrp;
    @FXML
    private TextField mg_txt;
    @FXML
    private TextField title;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        floawLayout_matiere.setHgap(10);
        floawLayout_matiere.setVgap(10);
        charger();
    }

    private void charger() {
        try {
            cb_branche.getItems().setAll(new MatiereRepository().lister());
            cb_brc.getItems().setAll(new BrancheRepository().lister());
            cb_niveau.getItems().setAll(new NiveauRepository().lister());
            floawLayout_matiere.getChildren().clear();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void cb_branche_selected() {
        title.setText(titleGrp.getText());
        Matiere matiere = cb_branche.getValue();
        if (matiere == null) {
            return;
        }
        Label pastille = new Label(matiere.getLibelle());
        pastille.setAlignment(Pos.CENTER);
        pastille.setFont(Font.font("System", FontWeight.BOLD, 12));
        pastille.setPrefHeight(18.0);
        pastille.setPrefWidth(pastille.getText().length() + 80);
        pastille.setBackground(new Background(new BackgroundFill(Color.DODGERBLUE, new CornerRadii(30), Insets.EMPTY)));
        pastille.setOnMouseClicked(e -> {
            floawLayout_matiere.getChildren().remove(pastille);
            cb_branche.getItems().add(matiere);
        });
        floawLayout_matiere.getChildren().add(pastille);
        Platform.runLater(() -> {
            cb_branche.getItems().remove(matiere);
            cb_branche.getSelectionModel().clearSelection();
        });
    }

    @FXML
    private void Br_Selected() {
        Branche branche = cb_brc.getValue();
        if (branche != null) {
            mg_txt.setText(String.valueOf(branche.getPrerequisNote()));
        }
    }

    @FXML
    private void Nouveau() throws SQLException {
        new GroupeRepository().ajouter(cb_brc.getValue().getId(), cb_niveau.getValue().getId(), titleGrp.getText());
    }

    @FXML
    private void btn_gestion_matiere_click() {
        Navigator.open("GestionMatiere", StageStyle.TRANSPARENT);
    }

    @FXML
    private void btn_gestion_branche_click() {
        Navigator.open("GestionBranche", StageStyle.TRANSPARENT);
    }

    @FXML
    private void actualiser() {
        charger();
    }

    @FXML
    private void refresh_click() {
        charger();
    }

    @FXML
    private void btnClose_Click() {
        ((Stage) title.getScene().getWindow()).close();
    }
}
