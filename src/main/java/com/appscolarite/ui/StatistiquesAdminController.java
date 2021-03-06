package com.appscolarite.ui;

import com.appscolarite.db.Database;
import com.appscolarite.repository.StatistiqueRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;
import java.util.ResourceBundle;

// TODO : remplacer les données de démonstration par de vraies statistiques.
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
        try (Connection connection = Database.connect()) {
            camembert(pieChartPersonnel,
                    new PieChart.Data("Femme", compter(connection, "select count(*) from ETUDIANT where sexe = 'Femme'")),
                    new PieChart.Data("Homme", compter(connection, "select count(*) from ETUDIANT where sexe = 'Homme'")));
            Graphiques.colorer(pieChartPersonnel.getData(), "#CB5B5A", "#529EFF");

            camembert(pieChartMoyenne,
                    new PieChart.Data("Moyenne >= 10", compter(connection, "select count(*) from NOTE where Valeur_Note >= 10")),
                    new PieChart.Data("Moyenne < 10", compter(connection, "select count(*) from NOTE where Valeur_Note < 10")));

            camembert(pieChartNote,
                    new PieChart.Data("Etudiant ayant note > = 10", compter(connection, "select distinct count(etudiant_) from NOTE")),
                    new PieChart.Data("Etudiant ayant note < 10", compter(connection,
                            "select count(*) from ETUDIANT where code_massar not in (select etudiant_ from NOTE)")));
            Graphiques.colorer(pieChartNote.getData(), "#00cc00", "#ff4d4d");

            barChartPersonnel.getData().clear();
            for (Map.Entry<String, Integer> groupe : statistiques.effectifsParGroupe().entrySet()) {
                ajouterBarre(groupe.getKey(), groupe.getValue());
            }

            NbreEtudiant.setText(String.valueOf(statistiques.nombreEtudiants()));
            nbreProf.setText(String.valueOf(statistiques.nombreProfesseurs()));
            nbreGroupe.setText(String.valueOf(statistiques.nombreGroupes()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static int compter(Connection connection, String sql) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            rs.next();
            return rs.getInt(1);
        }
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
