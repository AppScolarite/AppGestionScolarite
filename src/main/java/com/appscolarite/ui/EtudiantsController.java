package com.appscolarite.ui;

import com.appscolarite.model.Etudiant;
import com.appscolarite.model.GestionEtudiantsViewModel;
import com.appscolarite.model.Groupe;
import com.appscolarite.repository.EtudiantRepository;
import com.appscolarite.repository.GroupeRepository;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.Region;
import javafx.stage.StageStyle;

import java.net.URL;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class EtudiantsController implements Initializable {

    @FXML
    private ComboBox<Groupe> CB_grp_gestionEtudiant;
    @FXML
    private TableView<GestionEtudiantsViewModel> tableView_GestionEtudiant;
    @FXML
    private TableColumn<GestionEtudiantsViewModel, String> col_nom;
    @FXML
    private TableColumn<GestionEtudiantsViewModel, String> col_prenom;
    @FXML
    private TableColumn<GestionEtudiantsViewModel, String> col_mail;
    @FXML
    private TableColumn<GestionEtudiantsViewModel, String> col_tlph;
    @FXML
    private TableColumn<GestionEtudiantsViewModel, String> col_doublant;
    @FXML
    private TableColumn<GestionEtudiantsViewModel, String> col_adrs;
    @FXML
    private TableColumn<GestionEtudiantsViewModel, String> col_sexe;
    @FXML
    private Button btnInscriptions;

    private final EtudiantRepository etudiants = new EtudiantRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            CB_grp_gestionEtudiant.getItems().setAll(new GroupeRepository().lister());
            compterInscriptions();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        tableView_GestionEtudiant.setEditable(true);
        rendreModifiable(col_nom, "nom");
        rendreModifiable(col_prenom, "prenom");
        rendreModifiable(col_mail, "email");
        rendreModifiable(col_tlph, "telephone");
        rendreModifiable(col_doublant, "a_deja_redouble");
        rendreModifiable(col_adrs, "adresse");
        rendreModifiable(col_sexe, "sexe");
    }

    private void rendreModifiable(TableColumn<GestionEtudiantsViewModel, String> colonne, String champ) {
        colonne.setCellFactory(TextFieldTableCell.forTableColumn());
        colonne.setOnEditCommit(e -> {
            Object valeur = champ.equals("a_deja_redouble") ? e.getNewValue().equals("oui") : e.getNewValue();
            try {
                etudiants.modifierChamp(e.getRowValue().getCode_massar(), champ, valeur);
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });
    }

    @FXML
    private void CB_grp_gestionEtudiant_selected() throws SQLException {
        tableView_GestionEtudiant.getItems().clear();
        for (Etudiant e : etudiants.listerParGroupe(CB_grp_gestionEtudiant.getValue().getId())) {
            tableView_GestionEtudiant.getItems().add(new GestionEtudiantsViewModel(e.getCodeMassar(), e.getNom(), e.getPrenom(),
                    Date.valueOf(e.getDateInscription()), e.getEmail(), e.getTelephone(), e.isRedoublant() ? "oui" : "non",
                    e.getAdresse(), e.getSexe()));
        }
    }

    @FXML
    private void supprimer_click() throws SQLException {
        GestionEtudiantsViewModel etudiant = tableView_GestionEtudiant.getSelectionModel().getSelectedItem();
        if (etudiant == null) {
            return;
        }
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Supression d'un étudiant !");
        alert.setContentText("Etes vous totalement sur de vouloir supprimer l'étudiant <" + etudiant.getCode_massar() + "-" + etudiant.getNom()
                + " " + etudiant.getPrenom() + "> ??\n Toutes ses notes seront ainsi supprimer !!");
        alert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
        if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            etudiants.supprimer(etudiant.getCode_massar());
            tableView_GestionEtudiant.getItems().remove(etudiant);
        }
    }

    private void compterInscriptions() throws SQLException {
        btnInscriptions.setText("Inscriptions en attente : " + etudiants.listerEnAttente().size());
    }

    @FXML
    private void inscriptions_click() {
        Navigator.open("Inscriptions", StageStyle.TRANSPARENT).setOnHidden(e -> {
            try {
                compterInscriptions();
            } catch (SQLException ex) {
                Dialogs.erreur("Inscriptions", ex.getMessage());
            }
        });
    }

    @FXML
    private void gestionGroupe_click() {
        Navigator.open("GestionGroupe", StageStyle.TRANSPARENT);
    }
}
