package com.appscolarite.ui;

import com.appscolarite.Session;
import com.appscolarite.db.Database;
import com.appscolarite.model.ClassementViewModel;
import com.appscolarite.model.Etudiant;
import com.appscolarite.model.Matiere;
import com.appscolarite.repository.EtudiantRepository;
import com.appscolarite.repository.NoteRepository;
import com.appscolarite.service.NoteService;
import com.appscolarite.service.StatistiqueService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

// TODO : remplacer les données de démonstration par de vraies statistiques.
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

            chargerMoyennes();
            chargerClassement();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /** Une barre par matière, de la couleur suivante de la palette. */
    private void chargerMoyennes() throws SQLException {
        barchartEtudiant.setTitle("Mes matiéres & moyennes");
        barchartEtudiant.setLegendVisible(false);
        XYChart.Series<Number, String> serie = new XYChart.Series<>();
        for (Map.Entry<Matiere, Double[]> matiere : new NoteRepository().listerParMatiere(Session.identifiant()).entrySet()) {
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

    /** Classement du groupe de l'étudiant connecté, sa ligne sélectionnée. */
    private void chargerClassement() throws SQLException {
        EtudiantRepository etudiants = new EtudiantRepository();
        Etudiant connecte = etudiants.trouver(Session.identifiant());
        Map<String, Double> moyennes = StatistiqueService.moyennesGenerales(new NoteRepository().listerParEtudiant());
        List<ClassementViewModel> lignes = new ArrayList<>();
        ClassementViewModel maLigne = null;
        for (Etudiant etudiant : etudiants.listerParGroupe(connecte.getGroupeId())) {
            Double moyenne = moyennes.get(etudiant.getCodeMassar());
            if (moyenne != null) {
                ClassementViewModel ligne = new ClassementViewModel(etudiant.getNom() + " " + etudiant.getPrenom(), moyenne, 0);
                lignes.add(ligne);
                if (etudiant.getCodeMassar().equals(connecte.getCodeMassar())) {
                    maLigne = ligne;
                }
            }
        }
        lignes.sort(Comparator.comparing(ClassementViewModel::getNom_complet_etudiant));
        tblViewCLassement.getItems().setAll(StatistiqueService.classer(lignes));
        tblViewCLassement.getSelectionModel().select(maLigne);
        tblViewCLassement.scrollTo(Math.max(0, tblViewCLassement.getItems().indexOf(maLigne) - 10));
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
}
