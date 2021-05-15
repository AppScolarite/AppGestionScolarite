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
        String code = Session.identifiant();
        Taches.lancer(() -> new MatiereRepository().listerPourEtudiant(code), matieres -> CB_Matiere.getItems().setAll(matieres));
        Taches.lancer(() -> NoteService.moyenneGenerale(notes.listerParMatiere(code)), moyenne ->
                moyenneGenerale.setText(moyenne == null ? "" : "Moyenne générale : " + NoteService.formater(moyenne) + " / 20"));
    }

    @FXML
    private void afficherNotes() {
        Matiere matiere = CB_Matiere.getValue();
        String code = Session.identifiant();
        matiereLbl.setText(matiere.getLibelle());
        CoeffLbl.setText(String.valueOf(matiere.getCoefficient()));
        Taches.lancer(() -> professeurs.nomEnseignant(code, matiere.getId()), professeur ->
                ProfLbl.setText(professeur == null ? "" : professeur));
        Taches.lancer(() -> notes.lister(code, matiere.getId()), valeurs -> {
            Cntrol1.setText(NoteService.formater(valeurs[0]));
            Cntrol2.setText(NoteService.formater(valeurs[1]));
            Cntrol3.setText(NoteService.formater(valeurs[2]));
            MyenneLbl.setText(NoteService.formater(NoteService.moyenne(valeurs)));
        });
    }
}
