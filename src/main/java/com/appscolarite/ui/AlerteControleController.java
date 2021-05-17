package com.appscolarite.ui;

import com.appscolarite.Session;
import com.appscolarite.model.AlerteControle;
import com.appscolarite.model.Groupe;
import com.appscolarite.repository.AlerteRepository;
import com.appscolarite.repository.GroupeRepository;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class AlerteControleController implements Initializable {

    @FXML
    private ComboBox<Groupe> cb_groupesAlert;
    @FXML
    private DatePicker date_control;
    @FXML
    private RadioButton radio_modif;
    @FXML
    private RadioButton radio_fix;
    @FXML
    private TextField heureDebut_controle;
    @FXML
    private TextField heureFin_controle;
    @FXML
    private TextArea txt_description;

    private final AlerteRepository alertes = new AlerteRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Taches.lancer(new GroupeRepository()::lister, groupes -> cb_groupesAlert.getItems().setAll(groupes));
    }

    @FXML
    private void exam_soumis() {
        String statut = radio_modif.isSelected() ? radio_modif.getText() : radio_fix.getText();
        String description = "Par Mr/Mme " + Session.nomComplet() + "\n" + txt_description.getText();
        AlerteControle alerte = new AlerteControle(cb_groupesAlert.getValue().getId(), null, date_control.getValue(),
                heureDebut_controle.getText(), heureFin_controle.getText(), statut, description);
        Taches.lancer(() -> {
            alertes.ajouter(alerte);
            return null;
        }, fait -> vider());
    }

    private void vider() {
        cb_groupesAlert.getSelectionModel().clearSelection();
        date_control.setValue(null);
        heureDebut_controle.clear();
        heureFin_controle.clear();
        radio_modif.setSelected(false);
        radio_fix.setSelected(false);
        txt_description.clear();
    }
}
