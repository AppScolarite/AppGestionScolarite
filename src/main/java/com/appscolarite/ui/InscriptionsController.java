package com.appscolarite.ui;

import com.appscolarite.model.Etudiant;
import com.appscolarite.repository.EtudiantRepository;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class InscriptionsController implements Initializable {

    @FXML
    private TableView<Etudiant> tableInscriptions;
    @FXML
    private TableColumn<Etudiant, String> colMassar;
    @FXML
    private TableColumn<Etudiant, String> colNom;
    @FXML
    private TableColumn<Etudiant, String> colPrenom;
    @FXML
    private TableColumn<Etudiant, String> colGroupe;
    @FXML
    private TableColumn<Etudiant, LocalDate> colDate;

    private final EtudiantRepository etudiants = new EtudiantRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colMassar.setCellValueFactory(new PropertyValueFactory<>("codeMassar"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        colGroupe.setCellValueFactory(new PropertyValueFactory<>("groupe"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateInscription"));
        tableInscriptions.setPlaceholder(new Label("Aucune inscription en attente."));
        charger();
    }

    private void charger() {
        try {
            tableInscriptions.getItems().setAll(etudiants.listerEnAttente());
        } catch (SQLException e) {
            Dialogs.erreur("Inscriptions", "Chargement impossible : " + e.getMessage());
        }
    }

    @FXML
    private void valider() throws SQLException {
        Etudiant etudiant = tableInscriptions.getSelectionModel().getSelectedItem();
        if (etudiant == null) {
            return;
        }
        etudiants.validerInscription(etudiant.getCodeMassar());
        charger();
    }

    @FXML
    private void refuser() throws SQLException {
        Etudiant etudiant = tableInscriptions.getSelectionModel().getSelectedItem();
        if (etudiant == null) {
            return;
        }
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Refuser et supprimer l'inscription de "
                + etudiant.getNom() + " " + etudiant.getPrenom() + " (" + etudiant.getCodeMassar() + ") ?");
        alert.setTitle("Inscriptions");
        alert.setHeaderText(null);
        if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            etudiants.supprimer(etudiant.getCodeMassar());
            charger();
        }
    }

    @FXML
    private void fermer() {
        ((Stage) tableInscriptions.getScene().getWindow()).close();
    }
}
