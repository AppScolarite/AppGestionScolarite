package com.appscolarite.ui;

import com.appscolarite.model.Branche;
import com.appscolarite.repository.BrancheRepository;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.net.URL;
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
        Taches.lancer(branches::lister, liste -> brancheTableView.getItems().setAll(liste));
    }

    @FXML
    private void btnClose_clicked() {
        ((Stage) brancheTableView.getScene().getWindow()).close();
    }

    @FXML
    private void supprimerBranche() {
        Branche branche = brancheTableView.getSelectionModel().getSelectedItem();
        if (branche == null) {
            return;
        }
        Taches.lancer(() -> branches.estUtilisee(branche.getId()), utilisee -> {
            if (utilisee) {
                Dialogs.erreur("Suppression impossible", "La branche " + branche.getLibelle()
                        + " est utilisée par au moins un groupe : supprimez d'abord ses groupes.");
            } else if (Dialogs.confirmer("Supression d'une branche !",
                    "Etes vous totalement sur de vouloir supprimer une branche <" + branche.getId() + "-" + branche.getLibelle() + "> ??")) {
                Taches.lancer(() -> {
                    branches.supprimer(branche.getId());
                    return null;
                }, fait -> charger());
            }
        });
    }

    @FXML
    private void btnAjouter_clicked() {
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
        }
        if (erreur != null) {
            Dialogs.erreur("Nouvelle branche", erreur);
            return;
        }
        double note = seuil;
        Taches.lancer(() -> {
            if (branches.existe(libelle)) {
                return "La branche " + libelle + " existe déjà.";
            }
            branches.ajouter(libelle, note, description);
            return null;
        }, refus -> {
            if (refus != null) {
                Dialogs.erreur("Nouvelle branche", refus);
                return;
            }
            txt_branche.clear();
            txt_seuil.clear();
            txt_description.clear();
            charger();
        });
    }
}
