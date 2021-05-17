package com.appscolarite.ui;

import com.appscolarite.Session;
import com.appscolarite.model.Groupe;
import com.appscolarite.model.NotesEtudiant;
import com.appscolarite.repository.GroupeRepository;
import com.appscolarite.repository.NoteRepository;
import com.appscolarite.service.NoteService;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.TextFieldTableCell;

import java.net.URL;
import java.util.ResourceBundle;

public class NotesProfesseurController implements Initializable {

    @FXML
    private ComboBox<Groupe> CB_grp_gestionNotes;
    @FXML
    private TableView<NotesEtudiant> tableView_GestionNotes;
    @FXML
    private TableColumn<NotesEtudiant, String> col_cntrl1;
    @FXML
    private TableColumn<NotesEtudiant, String> col_cntrl2;
    @FXML
    private TableColumn<NotesEtudiant, String> col_cntrl3;
    @FXML
    private TableColumn<NotesEtudiant, String> col_moyenne;

    private final NoteRepository notes = new NoteRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        String code = Session.identifiant();
        Taches.lancer(() -> new GroupeRepository().listerParProfesseur(code), groupes -> CB_grp_gestionNotes.getItems().setAll(groupes));
        rendreModifiable(col_cntrl1, 1);
        rendreModifiable(col_cntrl2, 2);
        rendreModifiable(col_cntrl3, 3);
        col_moyenne.setCellValueFactory(c ->
                new SimpleStringProperty(NoteService.formater(NoteService.moyenne(c.getValue().getControles()))));
    }

    private void rendreModifiable(TableColumn<NotesEtudiant, String> colonne, int controle) {
        colonne.setCellValueFactory(c -> new SimpleStringProperty(NoteService.formater(c.getValue().getControle(controle))));
        colonne.setCellFactory(TextFieldTableCell.forTableColumn());
        colonne.setOnEditCommit(e -> {
            NotesEtudiant ligne = e.getRowValue();
            // La cellule réaffiche la note en base jusqu'à l'enregistrement.
            tableView_GestionNotes.refresh();
            Double note;
            try {
                note = NoteService.lire(e.getNewValue());
            } catch (IllegalArgumentException ex) {
                Dialogs.erreur("Note invalide", ex.getMessage());
                return;
            }
            Taches.lancer(() -> {
                notes.enregistrer(ligne.getCodeMassar(), ligne.getMatiereId(), controle, note);
                return note;
            }, enregistree -> {
                ligne.setControle(controle, enregistree);
                tableView_GestionNotes.refresh();
            });
        });
    }

    @FXML
    private void CB_grp_gestionNotes_selected() {
        String code = Session.identifiant();
        int groupe = CB_grp_gestionNotes.getValue().getId();
        Taches.lancer(() -> notes.listerPourProfesseur(code, groupe), lignes -> tableView_GestionNotes.getItems().setAll(lignes));
    }
}
