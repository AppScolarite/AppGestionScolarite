package com.appscolarite.ui;

import com.appscolarite.model.GestionProfViewModel;
import com.appscolarite.repository.ProfesseurRepository;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Region;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class ListeProfesseursController implements Initializable {

    @FXML
    private TableView<GestionProfViewModel> TableViewProfs;
    @FXML
    private TableColumn<GestionProfViewModel, String> col_codeProf;
    @FXML
    private TableColumn<GestionProfViewModel, String> col_CIN;
    @FXML
    private TableColumn<GestionProfViewModel, String> col_NomComplet;
    @FXML
    private TableColumn<GestionProfViewModel, String> col_typeContrat;
    @FXML
    private TableColumn<GestionProfViewModel, String> col_matiere;
    @FXML
    private TableColumn<GestionProfViewModel, String> col_groupe;

    private final ProfesseurRepository professeurs = new ProfesseurRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        col_codeProf.setCellValueFactory(new PropertyValueFactory<>("nomCodeProf"));
        col_CIN.setCellValueFactory(new PropertyValueFactory<>("CIN"));
        col_NomComplet.setCellValueFactory(new PropertyValueFactory<>("nomComplet"));
        col_typeContrat.setCellValueFactory(new PropertyValueFactory<>("typeContrat"));
        col_matiere.setCellValueFactory(new PropertyValueFactory<>("Matiere"));
        col_groupe.setCellValueFactory(new PropertyValueFactory<>("Groupes"));
        charger();
    }

    private void charger() {
        try {
            TableViewProfs.getItems().setAll(professeurs.listerEnseignements());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void supprimerProf() throws SQLException {
        GestionProfViewModel professeur = TableViewProfs.getSelectionModel().getSelectedItem();
        if (professeur == null) {
            return;
        }
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Supression d'un enseignant !");
        alert.setContentText("Etes vous totalement sur de vouloir supprimer l'enseignant <" + professeur.getNomCodeProf() + "-"
                + professeur.getNomComplet() + " " + professeur.getCIN() + "> ??\n");
        alert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
        if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            professeurs.supprimer(professeur.getNomCodeProf());
            charger();
        }
    }

    @FXML
    private void backGestionProf_click() {
        Navigator.afficher("Professeurs");
    }
}
