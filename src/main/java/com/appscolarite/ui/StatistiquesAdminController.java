package com.appscolarite.ui;

import com.appscolarite.repository.NoteRepository;
import com.appscolarite.repository.StatistiqueRepository;
import com.appscolarite.service.StatistiqueService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.Map;
import java.util.ResourceBundle;

public class StatistiquesAdminController implements Initializable {

    @FXML
    private PieChart pieChartPersonnel;
    @FXML
    private BarChart<String, Number> barChartPersonnel;
    @FXML
    private PieChart pieChartMoyenne;
    @FXML
    private PieChart pieChartNote;
    @FXML
    private Label NbreEtudiant;
    @FXML
    private Label nbreProf;
    @FXML
    private Label nbreGroupe;

    private final StatistiqueRepository statistiques = new StatistiqueRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        charger();
    }

    @FXML
    private void Actualisation() {
        charger();
    }

    private void charger() {
        Taches.lancer(() -> new int[]{statistiques.nombreEtudiants("Homme"), statistiques.nombreEtudiants("Femme")}, n -> {
            camembert(pieChartPersonnel, new PieChart.Data("Homme", n[0]), new PieChart.Data("Femme", n[1]));
            Graphiques.colorer(pieChartPersonnel, "#5398EC", "#BB5656");
        });
        Taches.lancer(() -> new int[]{statistiques.nombreNotes(false), statistiques.nombreNotes(true)}, n -> {
            camembert(pieChartMoyenne, new PieChart.Data("Notes négatives", n[0]), new PieChart.Data("Notes positives", n[1]));
            Graphiques.colorer(pieChartMoyenne, "#EAA029", "#DB5A2A");
        });
        Taches.lancer(() -> StatistiqueService.repartir(
                StatistiqueService.moyennesGenerales(new NoteRepository().listerParEtudiant()).values()), n -> {
            camembert(pieChartNote, new PieChart.Data("Moyenne >= 10", n[0]), new PieChart.Data("Moyenne < 10", n[1]));
            Graphiques.colorer(pieChartNote, "#00cc00", "#ff4d4d");
        });
        Taches.lancer(statistiques::effectifsParGroupe, effectifs -> {
            barChartPersonnel.getData().clear();
            for (Map.Entry<String, Integer> groupe : effectifs.entrySet()) {
                ajouterBarre(groupe.getKey(), groupe.getValue());
            }
        });
        Taches.lancer(() -> new int[]{statistiques.nombreEtudiants(), statistiques.nombreProfesseurs(), statistiques.nombreGroupes()}, n -> {
            NbreEtudiant.setText(String.valueOf(n[0]));
            nbreProf.setText(String.valueOf(n[1]));
            nbreGroupe.setText(String.valueOf(n[2]));
        });
    }

    private static void camembert(PieChart graphique, PieChart.Data... parts) {
        ObservableList<PieChart.Data> donnees = FXCollections.observableArrayList(parts);
        graphique.setData(donnees);
        graphique.setClockwise(true);
        graphique.setStartAngle(180);
    }

    private void ajouterBarre(String nom, int valeur) {
        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        serie.setName(nom);
        serie.getData().add(new XYChart.Data<>("", valeur));
        barChartPersonnel.getData().add(serie);
    }
}
