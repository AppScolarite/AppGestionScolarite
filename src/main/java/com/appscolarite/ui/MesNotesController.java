package com.appscolarite.ui;

import com.appscolarite.Session;
import com.appscolarite.model.Matiere;
import com.appscolarite.repository.MatiereRepository;
import com.appscolarite.repository.NoteRepository;
import com.appscolarite.repository.ProfesseurRepository;
import com.appscolarite.service.NoteService;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;

import java.net.URL;
import java.sql.SQLException;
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
    @FXML
    private Label moyenneGenerale;

    private final NoteRepository notes = new NoteRepository();
    private final ProfesseurRepository professeurs = new ProfesseurRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            CB_Matiere.getItems().setAll(new MatiereRepository().lister());
            Double moyenne = NoteService.moyenneGenerale(notes.listerParMatiere(Session.identifiant()));
            moyenneGenerale.setText(moyenne == null ? "" : "Moyenne générale : " + NoteService.formater(moyenne) + " / 20");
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

        Double[] valeurs = notes.lister(Session.identifiant(), matiere.getId());
        Cntrol1.setText(NoteService.formater(valeurs[0]));
        Cntrol2.setText(NoteService.formater(valeurs[1]));
        Cntrol3.setText(NoteService.formater(valeurs[2]));
        MyenneLbl.setText(NoteService.formater(NoteService.moyenne(valeurs)));
    }
}
