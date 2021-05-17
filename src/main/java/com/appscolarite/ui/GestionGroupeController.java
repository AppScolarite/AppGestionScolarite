package com.appscolarite.ui;

import com.appscolarite.model.Branche;
import com.appscolarite.model.Enseignant;
import com.appscolarite.model.Niveau;
import com.appscolarite.repository.BrancheRepository;
import com.appscolarite.repository.GroupeRepository;
import com.appscolarite.repository.NiveauRepository;
import com.appscolarite.repository.ProfesseurRepository;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.FlowPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class GestionGroupeController implements Initializable {

    @FXML
    private ComboBox<Enseignant> cb_branche;
    @FXML
    private ComboBox<Branche> cb_brc;
    @FXML
    private ComboBox<Niveau> cb_niveau;
    @FXML
    private FlowPane floawLayout_matiere;
    @FXML
    private TextField titleGrp;
    @FXML
    private TextField mg_txt;
    @FXML
    private TextField title;

    private final GroupeRepository groupes = new GroupeRepository();
    private final List<Enseignant> enseignants = new ArrayList<>();
    private final List<Enseignant> choisis = new ArrayList<>();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        floawLayout_matiere.setHgap(10);
        floawLayout_matiere.setVgap(10);
        charger();
    }

    private void charger() {
        choisis.clear();
        floawLayout_matiere.getChildren().clear();
        Taches.lancer(new ProfesseurRepository()::listerEnseignants, liste -> {
            enseignants.clear();
            enseignants.addAll(liste);
            proposer();
        });
        Taches.lancer(new BrancheRepository()::lister, liste -> cb_brc.getItems().setAll(liste));
        Taches.lancer(new NiveauRepository()::lister, liste -> cb_niveau.getItems().setAll(liste));
    }

    /** Une matière n'est proposée qu'une fois par groupe, avec chacun de ses professeurs. */
    private void proposer() {
        cb_branche.getItems().setAll(enseignants.stream()
                .filter(e -> choisis.stream().noneMatch(c -> c.getMatiereId() == e.getMatiereId()))
                .collect(Collectors.toList()));
    }

    @FXML
    private void cb_branche_selected() {
        title.setText(titleGrp.getText());
        Enseignant enseignant = cb_branche.getValue();
        if (enseignant == null) {
            return;
        }
        choisis.add(enseignant);
        Label pastille = new Label(enseignant.toString());
        pastille.setAlignment(Pos.CENTER);
        pastille.setFont(Font.font("System", FontWeight.BOLD, 12));
        pastille.setPrefHeight(18.0);
        pastille.setPadding(new Insets(0, 12, 0, 12));
        pastille.setBackground(new Background(new BackgroundFill(Color.DODGERBLUE, new CornerRadii(30), Insets.EMPTY)));
        pastille.setOnMouseClicked(e -> {
            floawLayout_matiere.getChildren().remove(pastille);
            choisis.remove(enseignant);
            proposer();
        });
        floawLayout_matiere.getChildren().add(pastille);
        Platform.runLater(() -> {
            cb_branche.getSelectionModel().clearSelection();
            proposer();
        });
    }

    @FXML
    private void Br_Selected() {
        Branche branche = cb_brc.getValue();
        if (branche != null) {
            mg_txt.setText(String.valueOf(branche.getPrerequisNote()));
        }
    }

    @FXML
    private void Nouveau() {
        String libelle = titleGrp.getText().trim();
        String erreur = null;
        if (cb_brc.getValue() == null || cb_niveau.getValue() == null) {
            erreur = "Choisissez la branche et le niveau du groupe.";
        } else if (libelle.isEmpty() || libelle.length() > 10) {
            erreur = "L'intitulé est obligatoire (10 caractères au plus).";
        }
        if (erreur != null) {
            Dialogs.erreur("Nouveau groupe", erreur);
            return;
        }
        int branche = cb_brc.getValue().getId();
        int niveau = cb_niveau.getValue().getId();
        List<Enseignant> matieres = new ArrayList<>(choisis);
        Taches.lancer(() -> {
            if (groupes.existe(libelle)) {
                return "Le groupe " + libelle + " existe déjà.";
            }
            groupes.ajouter(branche, niveau, libelle, matieres);
            return null;
        }, refus -> {
            if (refus != null) {
                Dialogs.erreur("Nouveau groupe", refus);
                return;
            }
            Dialogs.info("Nouveau groupe", "Le groupe " + libelle + " a bien été créé.", matieres.size() + " matière(s) enregistrée(s).");
            titleGrp.clear();
            title.clear();
            charger();
        });
    }

    @FXML
    private void btn_gestion_matiere_click() {
        Navigator.open("GestionMatiere", StageStyle.TRANSPARENT);
    }

    @FXML
    private void btn_gestion_branche_click() {
        Navigator.open("GestionBranche", StageStyle.TRANSPARENT);
    }

    @FXML
    private void actualiser() {
        charger();
    }

    @FXML
    private void refresh_click() {
        charger();
    }

    @FXML
    private void btnClose_Click() {
        ((Stage) title.getScene().getWindow()).close();
    }
}
