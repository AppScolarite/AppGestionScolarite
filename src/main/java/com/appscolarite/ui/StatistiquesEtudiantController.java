package com.appscolarite.ui;

import com.appscolarite.Session;
import com.appscolarite.model.ClassementViewModel;
import com.appscolarite.model.Etudiant;
import com.appscolarite.model.Matiere;
import com.appscolarite.repository.EtudiantRepository;
import com.appscolarite.repository.NoteRepository;
import com.appscolarite.repository.StatistiqueRepository;
import com.appscolarite.service.NoteService;
import com.appscolarite.service.StatistiqueService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

public class StatistiquesEtudiantController implements Initializable {

    @FXML
    private PieChart pieChartEtudiant;
    @FXML
    private BarChart<Number, String> barchartEtudiant;
    @FXML
    private TableView<ClassementViewModel> tblViewCLassement;
    @FXML
    private TableColumn<ClassementViewModel, Double> colMoyenne;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colMoyenne.setCellFactory(colonne -> new TableCell<>() {
            @Override
            protected void updateItem(Double moyenne, boolean vide) {
                super.updateItem(moyenne, vide);
                setText(vide ? null : NoteService.formater(moyenne));
            }
        });
        String code = Session.identifiant();
        StatistiqueRepository statistiques = new StatistiqueRepository();
        Taches.lancer(() -> new int[]{statistiques.nombreNotes(code, false), statistiques.nombreNotes(code, true)},
                this::afficherNotes);
        Taches.lancer(() -> new NoteRepository().listerParMatiere(code), this::afficherMoyennes);
        Taches.lancer(() -> classer(code), this::afficherClassement);
    }

    private void afficherNotes(int[] notes) {
        int negatives = notes[0];
        int positives = notes[1];
        if (negatives + positives > 0) {
            pieChartEtudiant.setData(FXCollections.observableArrayList(
                    new PieChart.Data("Notes négatives", negatives),
                    new PieChart.Data("Notes positives", positives)));
        }
        pieChartEtudiant.setTitle(negatives + positives > 0 ? "Mes notes" : "Mes notes : aucune note");
        pieChartEtudiant.setClockwise(true);
        pieChartEtudiant.setStartAngle(180);
        Graphiques.colorer(pieChartEtudiant, "#CB5B5A", "#EABD5D");
    }

    /** Une barre par matière, de la couleur suivante de la palette. */
    private void afficherMoyennes(Map<Matiere, Double[]> notesParMatiere) {
        barchartEtudiant.setTitle("Mes matiéres & moyennes");
        barchartEtudiant.setLegendVisible(false);
        // Animé, l'axe des matières reste sans libellés quand les données arrivent après l'affichage.
        barchartEtudiant.setAnimated(false);
        XYChart.Series<Number, String> serie = new XYChart.Series<>();
        for (Map.Entry<Matiere, Double[]> matiere : notesParMatiere.entrySet()) {
            Double moyenne = NoteService.moyenne(matiere.getValue());
            if (moyenne != null) {
                serie.getData().add(new XYChart.Data<>(moyenne, matiere.getKey().getLibelle()));
            }
        }
        barchartEtudiant.getData().setAll(serie);
        for (int i = 0; i < serie.getData().size(); i++) {
            serie.getData().get(i).getNode().setStyle("-fx-bar-fill: CHART_COLOR_" + (i % 8 + 1) + ";");
        }
    }

    /** Classement du groupe de l'étudiant, sa ligne repérée. */
    private static Classement classer(String code) throws SQLException {
        EtudiantRepository etudiants = new EtudiantRepository();
        Etudiant connecte = etudiants.trouver(code);
        Map<String, Double> moyennes = StatistiqueService.moyennesGenerales(new NoteRepository().listerParEtudiant());
        List<ClassementViewModel> lignes = new ArrayList<>();
        Classement classement = new Classement();
        for (Etudiant etudiant : etudiants.listerParGroupe(connecte.getGroupeId())) {
            Double moyenne = moyennes.get(etudiant.getCodeMassar());
            if (moyenne != null) {
                ClassementViewModel ligne = new ClassementViewModel(etudiant.getNom() + " " + etudiant.getPrenom(), moyenne, 0);
                lignes.add(ligne);
                if (etudiant.getCodeMassar().equals(code)) {
                    classement.maLigne = ligne;
                }
            }
        }
        lignes.sort(Comparator.comparing(ClassementViewModel::getNom_complet_etudiant));
        classement.lignes = StatistiqueService.classer(lignes);
        return classement;
    }

    /** Classement affiché, la ligne de l'étudiant sélectionnée. */
    private void afficherClassement(Classement classement) {
        tblViewCLassement.getItems().setAll(classement.lignes);
        tblViewCLassement.getSelectionModel().select(classement.maLigne);
        tblViewCLassement.scrollTo(Math.max(0, tblViewCLassement.getItems().indexOf(classement.maLigne) - 10));
    }

    private static final class Classement {
        private List<ClassementViewModel> lignes;
        private ClassementViewModel maLigne;
    }
}
