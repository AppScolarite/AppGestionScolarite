package com.appscolarite.ui;

import com.appscolarite.model.Matiere;
import com.appscolarite.repository.MatiereRepository;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.net.URL;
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
        Taches.lancer(matieres::lister, liste -> matiereTableView.getItems().setAll(liste));
    }

    @FXML
    private void btnClose_clicked() {
        ((Stage) matiereTableView.getScene().getWindow()).close();
    }

    @FXML
    private void supprimerMatiere() {
        Matiere matiere = matiereTableView.getSelectionModel().getSelectedItem();
        if (matiere == null) {
            return;
        }
        Taches.lancer(() -> matieres.estUtilisee(matiere.getId()), utilisee -> {
            if (utilisee) {
                Dialogs.erreur("Suppression impossible", "La matière " + matiere.getLibelle()
                        + " est enseignée ou possède des notes : elle ne peut pas être supprimée.");
            } else if (Dialogs.confirmer("Supression d'une matière !",
                    "Etes vous totalement sur de vouloir supprimer la matière <" + matiere.getId() + "-" + matiere.getLibelle() + "> ??")) {
                Taches.lancer(() -> {
                    matieres.supprimer(matiere.getId());
                    return null;
                }, fait -> charger());
            }
        });
    }

    @FXML
    private void ajoutmatiere_clicked() {
        String libelle = txt_matiere.getText().trim();
        int coefficient;
        try {
            coefficient = Integer.parseInt(txt_coeff.getText().trim());
        } catch (NumberFormatException e) {
            coefficient = 0;
        }
        String erreur = null;
        if (libelle.isEmpty() || libelle.length() > 25) {
            erreur = "Le libellé est obligatoire (25 caractères au plus).";
        } else if (coefficient < 1 || coefficient > 10) {
            erreur = "Le coefficient doit être un entier entre 1 et 10.";
        }
        if (erreur != null) {
            Dialogs.erreur("Nouvelle matière", erreur);
            return;
        }
        int coeff = coefficient;
        Taches.lancer(() -> {
            if (matieres.existe(libelle)) {
                return "La matière " + libelle + " existe déjà.";
            }
            matieres.ajouter(libelle, coeff);
            return null;
        }, refus -> {
            if (refus != null) {
                Dialogs.erreur("Nouvelle matière", refus);
                return;
            }
            txt_matiere.clear();
            txt_coeff.clear();
            charger();
        });
    }
}
