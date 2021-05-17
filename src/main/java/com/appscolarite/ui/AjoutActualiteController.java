package com.appscolarite.ui;

import com.appscolarite.Session;
import com.appscolarite.repository.ActualiteRepository;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.stage.Stage;


public class AjoutActualiteController {

    @FXML
    private TextArea txt_Description;
    @FXML
    private Label lbl_limit;
    @FXML
    private Button btn_send;
    @FXML
    private TextField txt_Sujet;

    @FXML
    private void btnClose_Click() {
        ((Stage) btn_send.getScene().getWindow()).close();
    }

    @FXML
    private void btn_send_click() {
        String sujet = txt_Sujet.getText();
        String description = txt_Description.getText();
        int auteur = Integer.parseInt(Session.identifiant());
        Taches.lancer(btn_send, () -> {
            new ActualiteRepository().ajouter(sujet, description, auteur);
            return null;
        }, fait -> btnClose_Click());
    }

    @FXML
    private void description_keyPressed() {
        int restants = 250 - (txt_Description.getText().length() + 1);
        if (restants < 0) {
            btn_send.setDisable(true);
            lbl_limit.setTextFill(Color.RED);
        } else {
            lbl_limit.setTextFill(Color.valueOf("#0075f3"));
            lbl_limit.setText(String.valueOf(restants));
        }
    }
}
