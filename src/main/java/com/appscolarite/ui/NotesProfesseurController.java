package com.appscolarite.ui;

import com.appscolarite.Session;
import com.appscolarite.model.GestionNotesViewModel;
import com.appscolarite.model.Groupe;
import com.appscolarite.model.NotesEtudiant;
import com.appscolarite.repository.GroupeRepository;
import com.appscolarite.repository.NoteRepository;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.TextFieldTableCell;

import java.net.URL;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.List;
import java.util.ResourceBundle;

public class NotesProfesseurController implements Initializable {

    @FXML
    private ComboBox<Groupe> CB_grp_gestionNotes;
    @FXML
    private TableView<GestionNotesViewModel> tableView_GestionNotes;
    @FXML
    private TableColumn<GestionNotesViewModel, String> col_cntrl1;
    @FXML
    private TableColumn<GestionNotesViewModel, String> col_cntrl2;
    @FXML
    private TableColumn<GestionNotesViewModel, String> col_cntrl3;

    private final NoteRepository notes = new NoteRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            CB_grp_gestionNotes.getItems().setAll(new GroupeRepository().listerParProfesseur(Session.identifiant()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        tableView_GestionNotes.setEditable(true);
        rendreModifiable(col_cntrl1, 1);
        rendreModifiable(col_cntrl2, 2);
        rendreModifiable(col_cntrl3, 3);
    }

    private void rendreModifiable(TableColumn<GestionNotesViewModel, String> colonne, int controle) {
        colonne.setCellFactory(TextFieldTableCell.forTableColumn());
        colonne.setOnEditCommit(e -> {
            GestionNotesViewModel ligne = e.getRowValue();
            if (controle == 1) {
                ligne.setControl_1(e.getNewValue());
            } else if (controle == 2) {
                ligne.setControl_2(e.getNewValue());
            } else {
                ligne.setControl_3(e.getNewValue());
            }
            ligne.setMoyenne(moyenne(Double.parseDouble(ligne.getControl_1()), Double.parseDouble(ligne.getControl_2()),
                    Double.parseDouble(ligne.getControl_3())));
            tableView_GestionNotes.refresh();
        });
    }

    @FXML
    private void CB_grp_gestionNotes_selected() throws SQLException {
        tableView_GestionNotes.getItems().clear();
        for (NotesEtudiant etudiant : notes.listerPourProfesseur(Session.identifiant(), CB_grp_gestionNotes.getValue().getId())) {
            List<Double> valeurs = etudiant.getNotes();
            double c1 = valeurs.size() > 0 ? valeurs.get(0) : 0;
            double c2 = valeurs.size() > 1 ? valeurs.get(1) : 0;
            double c3 = valeurs.size() > 2 ? valeurs.get(2) : 0;
            tableView_GestionNotes.getItems().add(new GestionNotesViewModel(etudiant.getCodeMassar(), etudiant.getNomComplet(),
                    texte(valeurs, 0), texte(valeurs, 1), texte(valeurs, 2),
                    valeurs.isEmpty() ? "0.00" : moyenne(c1, c2, c3)));
        }
    }

    private static String texte(List<Double> valeurs, int index) {
        return index < valeurs.size() ? String.valueOf(valeurs.get(index)) : "0.00";
    }

    private static String moyenne(double note1, double note2, double note3) {
        return new DecimalFormat("###.##").format((note1 + note2 + note3) / 3);
    }
}
