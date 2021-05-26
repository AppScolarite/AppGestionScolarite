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
import javafx.scene.control.ToggleGroup;

import java.net.URL;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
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

    private static final DateTimeFormatter HEURE = DateTimeFormatter.ofPattern("HH:mm");

    private final AlerteRepository alertes = new AlerteRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ToggleGroup statut = new ToggleGroup();
        radio_modif.setToggleGroup(statut);
        radio_fix.setToggleGroup(statut);
        Taches.lancer(new GroupeRepository()::lister, groupes -> cb_groupesAlert.getItems().setAll(groupes));
    }

    @FXML
    private void exam_soumis() {
        LocalTime debut = Saisie.heure(heureDebut_controle.getText());
        LocalTime fin = Saisie.heure(heureFin_controle.getText());
        String erreur = null;
        if (cb_groupesAlert.getValue() == null || Saisie.date(date_control) == null) {
            erreur = "Choisissez le groupe et la date du contrôle.";
        } else if (date_control.getValue().isBefore(LocalDate.now())) {
            erreur = "La date du contrôle est déjà passée.";
        } else if (debut == null || fin == null || !debut.isBefore(fin)) {
            erreur = "Saisissez les heures de début et de fin (ex. 9h30, 14:00), la fin après le début.";
        } else if (!radio_modif.isSelected() && !radio_fix.isSelected()) {
            erreur = "Indiquez si la date est modifiable ou fixe.";
        }
        if (erreur != null) {
            Dialogs.erreur("Alerte de contrôle", erreur);
            return;
        }
        String statut = radio_modif.isSelected() ? radio_modif.getText() : radio_fix.getText();
        String description = "Par Mr/Mme " + Session.nomComplet() + "\n" + txt_description.getText();
        if (description.length() > 250) {
            Dialogs.erreur("Alerte de contrôle", "Les détails sont trop longs de " + (description.length() - 250) + " caractère(s).");
            return;
        }
        AlerteControle alerte = new AlerteControle(cb_groupesAlert.getValue().getId(), null, date_control.getValue(),
                HEURE.format(debut), HEURE.format(fin), statut, description);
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
