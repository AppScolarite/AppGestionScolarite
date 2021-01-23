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
import java.sql.SQLException;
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
        try {
            CB_grp_gestionNotes.getItems().setAll(new GroupeRepository().listerParProfesseur(Session.identifiant()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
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
            try {
                Double note = NoteService.lire(e.getNewValue());
                notes.enregistrer(ligne.getCodeMassar(), ligne.getMatiereId(), controle, note);
                ligne.setControle(controle, note);
            } catch (IllegalArgumentException ex) {
                Dialogs.erreur("Note invalide", ex.getMessage());
            } catch (SQLException ex) {
                ex.printStackTrace();
                Dialogs.erreur("Note non enregistrée", "La note n'a pas pu être enregistrée.");
            }
            tableView_GestionNotes.refresh();
        });
    }

    @FXML
    private void CB_grp_gestionNotes_selected() throws SQLException {
        tableView_GestionNotes.getItems().setAll(notes.listerPourProfesseur(Session.identifiant(), CB_grp_gestionNotes.getValue().getId()));
    }
}
