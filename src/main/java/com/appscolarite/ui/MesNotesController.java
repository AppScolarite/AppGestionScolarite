package com.appscolarite.ui;

import com.appscolarite.Session;
import com.appscolarite.model.Matiere;
import com.appscolarite.repository.MatiereRepository;
import com.appscolarite.repository.NoteRepository;
import com.appscolarite.repository.ProfesseurRepository;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;

import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class MesNotesController implements Initializable {

    @FXML
    private ComboBox<Matiere> CB_Matiere;
    @FXML
    private Label matiereLbl;
    @FXML
    private Label CoeffLbl;
    @FXML
    private Label ProfLbl;
    @FXML
    private Label Cntrol1;
    @FXML
    private Label Cntrol2;
    @FXML
    private Label Cntrol3;
    @FXML
    private Label MyenneLbl;

    private final NoteRepository notes = new NoteRepository();
    private final ProfesseurRepository professeurs = new ProfesseurRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            CB_Matiere.getItems().setAll(new MatiereRepository().lister());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void afficherNotes() throws SQLException {
        Matiere matiere = CB_Matiere.getValue();
        String professeur = professeurs.nomEnseignant(Session.identifiant(), matiere.getId());
        matiereLbl.setText(professeur == null ? "" : matiere.getLibelle());
        CoeffLbl.setText(professeur == null ? "" : String.valueOf(matiere.getCoefficient()));
        ProfLbl.setText(professeur == null ? "" : professeur);

        List<Double> valeurs = notes.lister(Session.identifiant(), matiere.getId());
        Label[] controles = {Cntrol1, Cntrol2, Cntrol3};
        double somme = 0;
        for (int i = 0; i < controles.length; i++) {
            controles[i].setText(i < valeurs.size() ? String.valueOf(valeurs.get(i)) : "");
            somme += i < valeurs.size() ? valeurs.get(i) : 0;
        }
        MyenneLbl.setText(valeurs.isEmpty() ? "" : String.valueOf(somme / Math.min(valeurs.size(), controles.length)));
    }
}
