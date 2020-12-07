package com.appscolarite.ui;

import com.appscolarite.Session;
import com.appscolarite.db.Database;
import com.appscolarite.model.ClassementViewModel;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.TableView;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

// TODO : remplacer les données de démonstration par de vraies statistiques.
public class StatistiquesEtudiantController implements Initializable {

    @FXML
    private PieChart pieChartEtudiant;
    @FXML
    private BarChart<String, Number> barchartEtudiant;
    @FXML
    private TableView<ClassementViewModel> tblViewCLassement;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try (Connection connection = Database.connect()) {
            int positives = compterNotes(connection, ">=");
            int negatives = compterNotes(connection, "<");
            ObservableList<PieChart.Data> parts = FXCollections.observableArrayList(
                    new PieChart.Data("Notes négatives", negatives),
                    new PieChart.Data("Notes positives", positives));
            pieChartEtudiant.setData(parts);
            pieChartEtudiant.setTitle("Mes notes");
            pieChartEtudiant.setClockwise(true);
            pieChartEtudiant.setStartAngle(180);
            Graphiques.colorer(parts, "#CB5B5A", "#EABD5D");

            barchartEtudiant.setTitle("Mes matiéres & moyennes");
            barchartEtudiant.setCategoryGap(3);
            String sql = "select ma.LBL_Matiere as matiere, sum(n.Valeur_Note) / count(*) as moyenne"
                    + " from NOTE n join MATIERE ma on n.matiere# = ma.id_matiere"
                    + " where n.etudiant_ = ? group by ma.LBL_Matiere";
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, Session.identifiant());
                try (ResultSet rs = statement.executeQuery()) {
                    while (rs.next()) {
                        ajouterBarre(rs.getString("matiere"), rs.getDouble("moyenne"));
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        ajouterBarre("Java", 10.0);
        ajouterBarre("Administration System", 11.0);
        ajouterBarre("Docker", 15.0);
        ajouterBarre("WPF", 18.0);
        ajouterBarre("Art of speaking", 11.0);
        tblViewCLassement.getItems().setAll(classementDeDemonstration());
    }

    private int compterNotes(Connection connection, String comparaison) throws SQLException {
        String sql = "select count(n.Valeur_Note) from ETUDIANT et"
                + " join GROUPE grp on et.groupe# = grp.id_groupe"
                + " join ENSEIGNEMENT en on en.groupe# = grp.id_groupe"
                + " join MATIERE ma on ma.id_matiere = en.matiere#"
                + " join NOTE n on n.matiere# = ma.id_matiere"
                + " where n.Valeur_Note " + comparaison + " 10 and n.etudiant_ = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, Session.identifiant());
            try (ResultSet rs = statement.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }

    private void ajouterBarre(String nom, double valeur) {
        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        serie.setName(nom);
        serie.getData().add(new XYChart.Data<>("", valeur));
        barchartEtudiant.getData().add(serie);
    }

    private static List<ClassementViewModel> classementDeDemonstration() {
        return List.of(
                new ClassementViewModel("Nourredine Yagoubi", 16.75, 1),
                new ClassementViewModel("Hicham Oussama Saffih", 15.9, 2),
                new ClassementViewModel("Amina Essirioui", 15.82, 3),
                new ClassementViewModel("Nisrine Hadiwi", 15.70, 4),
                new ClassementViewModel("Ahmed tizniti", 14.20, 5),
                new ClassementViewModel("Nihal Bkkay", 14.00, 6),
                new ClassementViewModel("Mustafa nourawi", 13.95, 7),
                new ClassementViewModel("Roqaya Aamari", 13.93, 8),
                new ClassementViewModel("Adam abdlawi", 13.00, 9),
                new ClassementViewModel("Ilyass Bekkal", 12.77, 10),
                new ClassementViewModel("Imane LLhlo", 11.37, 11),
                new ClassementViewModel("Noura Blkhir", 11.28, 12),
                new ClassementViewModel("Anass Boukhari", 10.9, 13),
                new ClassementViewModel("Mouslim saadani", 9.50, 14));
    }
}
