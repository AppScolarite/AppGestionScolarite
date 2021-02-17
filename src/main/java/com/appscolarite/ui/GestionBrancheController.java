package com.appscolarite.ui;

import com.appscolarite.model.Branche;
import com.appscolarite.repository.BrancheRepository;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Region;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class GestionBrancheController implements Initializable {

    @FXML
    private TableView<Branche> brancheTableView;
    @FXML
    private TableColumn<Branche, Integer> refbranche_col;
    @FXML
    private TableColumn<Branche, String> libelle_col;
    @FXML
    private TableColumn<Branche, String> detail_col;
    @FXML
    private TextField txt_branche;
    @FXML
    private TextField txt_seuil;
    @FXML
    private TextArea txt_description;

    private final BrancheRepository branches = new BrancheRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        refbranche_col.setCellValueFactory(new PropertyValueFactory<>("id"));
        libelle_col.setCellValueFactory(new PropertyValueFactory<>("libelle"));
        detail_col.setCellValueFactory(new PropertyValueFactory<>("description"));
        charger();
    }

    private void charger() {
        try {
            brancheTableView.getItems().setAll(branches.lister());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void btnClose_clicked() {
        ((Stage) brancheTableView.getScene().getWindow()).close();
    }

    @FXML
    private void supprimerBranche() throws SQLException {
        Branche branche = brancheTableView.getSelectionModel().getSelectedItem();
        if (branche == null) {
            return;
        }
        if (branches.estUtilisee(branche.getId())) {
            Dialogs.erreur("Suppression impossible", "La branche " + branche.getLibelle()
                    + " est utilisée par au moins un groupe : supprimez d'abord ses groupes.");
            return;
        }
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Supression d'une branche !");
        alert.setContentText("Etes vous totalement sur de vouloir supprimer une branche <" + branche.getId() + "-" + branche.getLibelle() + "> ??\n");
        alert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
        if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            branches.supprimer(branche.getId());
            charger();
        }
    }

    @FXML
    private void btnAjouter_clicked() throws SQLException {
        String libelle = txt_branche.getText().trim();
        String description = txt_description.getText().trim();
        double seuil;
        try {
            seuil = Double.parseDouble(txt_seuil.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            seuil = -1;
        }
        String erreur = null;
        if (libelle.isEmpty() || libelle.length() > 50) {
            erreur = "Le libellé est obligatoire (50 caractères au plus).";
        } else if (!(seuil >= 0 && seuil <= 20)) {
            erreur = "Le seuil doit être une note entre 0 et 20.";
        } else if (description.length() > 250) {
            erreur = "La description fait au plus 250 caractères.";
        } else if (branches.existe(libelle)) {
            erreur = "La branche " + libelle + " existe déjà.";
        }
        if (erreur != null) {
            Dialogs.erreur("Nouvelle branche", erreur);
            return;
        }
        branches.ajouter(libelle, seuil, description);
        txt_branche.clear();
        txt_seuil.clear();
        txt_description.clear();
        charger();
    }
}
