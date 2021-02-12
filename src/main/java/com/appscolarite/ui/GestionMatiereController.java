package com.appscolarite.ui;

import com.appscolarite.model.Matiere;
import com.appscolarite.repository.MatiereRepository;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Region;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class GestionMatiereController implements Initializable {

    @FXML
    private TableView<Matiere> matiereTableView;
    @FXML
    private TableColumn<Matiere, Integer> refMatiere_col;
    @FXML
    private TableColumn<Matiere, String> libelleMati_col;
    @FXML
    private TableColumn<Matiere, Integer> coeffMatiere_col;
    @FXML
    private TextField txt_matiere;
    @FXML
    private TextField txt_coeff;

    private final MatiereRepository matieres = new MatiereRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        refMatiere_col.setCellValueFactory(new PropertyValueFactory<>("id"));
        libelleMati_col.setCellValueFactory(new PropertyValueFactory<>("libelle"));
        coeffMatiere_col.setCellValueFactory(new PropertyValueFactory<>("coefficient"));
        charger();
    }

    private void charger() {
        try {
            matiereTableView.getItems().setAll(matieres.lister());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void btnClose_clicked() {
        ((Stage) matiereTableView.getScene().getWindow()).close();
    }

    @FXML
    private void supprimerMatiere() throws SQLException {
        Matiere matiere = matiereTableView.getSelectionModel().getSelectedItem();
        if (matiere == null) {
            return;
        }
        if (matieres.estUtilisee(matiere.getId())) {
            Dialogs.erreur("Suppression impossible", "La matière " + matiere.getLibelle()
                    + " est enseignée ou possède des notes : elle ne peut pas être supprimée.");
            return;
        }
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Supression d'une matière !");
        alert.setContentText("Etes vous totalement sur de vouloir supprimer la matière <" + matiere.getId() + "-" + matiere.getLibelle() + "> ??\n");
        alert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
        if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            matieres.supprimer(matiere.getId());
            charger();
        }
    }

    @FXML
    private void ajoutmatiere_clicked() throws SQLException {
        matieres.ajouter(txt_matiere.getText(), Integer.parseInt(txt_coeff.getText().trim()));
        txt_matiere.clear();
        txt_coeff.clear();
        charger();
    }
}
