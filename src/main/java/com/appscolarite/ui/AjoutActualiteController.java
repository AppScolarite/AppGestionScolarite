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
        String sujet = txt_Sujet.getText().trim();
        String description = txt_Description.getText().trim();
        if (sujet.isEmpty() || sujet.length() > 25) {
            Dialogs.erreur("Nouvelle actualité", "Le sujet est obligatoire (25 caractères au plus).");
            return;
        }
        if (description.isEmpty() || description.length() > 250) {
            Dialogs.erreur("Nouvelle actualité", "La description est obligatoire (250 caractères au plus).");
            return;
        }
        int auteur = Integer.parseInt(Session.identifiant());
        Taches.lancer(btn_send, () -> {
            new ActualiteRepository().ajouter(sujet, description, auteur);
            return null;
        }, fait -> btnClose_Click());
    }

    @FXML
    private void initialize() {
        txt_Description.textProperty().addListener((propriete, avant, texte) -> {
            int restants = 250 - texte.length();
            lbl_limit.setText(String.valueOf(restants));
            lbl_limit.setTextFill(restants < 0 ? Color.RED : Color.valueOf("#0075f3"));
        });
    }
}
