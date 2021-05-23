package com.appscolarite.ui;

import com.appscolarite.model.Etudiant;
import com.appscolarite.model.GestionEtudiantsViewModel;
import com.appscolarite.model.Groupe;
import com.appscolarite.repository.EtudiantRepository;
import com.appscolarite.repository.GroupeRepository;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.stage.StageStyle;

import java.net.URL;
import java.sql.Date;
import java.util.ResourceBundle;
import java.util.function.BiConsumer;

public class EtudiantsController implements Initializable {

    @FXML
    private ComboBox<Groupe> CB_grp_gestionEtudiant;
    @FXML
    private TableView<GestionEtudiantsViewModel> tableView_GestionEtudiant;
    @FXML
    private TableColumn<GestionEtudiantsViewModel, String> col_nom;
    @FXML
    private TableColumn<GestionEtudiantsViewModel, String> col_prenom;
    @FXML
    private TableColumn<GestionEtudiantsViewModel, String> col_mail;
    @FXML
    private TableColumn<GestionEtudiantsViewModel, String> col_tlph;
    @FXML
    private TableColumn<GestionEtudiantsViewModel, String> col_doublant;
    @FXML
    private TableColumn<GestionEtudiantsViewModel, String> col_adrs;
    @FXML
    private TableColumn<GestionEtudiantsViewModel, String> col_sexe;
    @FXML
    private Button btnInscriptions;

    private final EtudiantRepository etudiants = new EtudiantRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Taches.lancer(new GroupeRepository()::lister, groupes -> CB_grp_gestionEtudiant.getItems().setAll(groupes));
        compterInscriptions();
        tableView_GestionEtudiant.setEditable(true);
        rendreModifiable(col_nom, "nom", GestionEtudiantsViewModel::setNom);
        rendreModifiable(col_prenom, "prenom", GestionEtudiantsViewModel::setPrenom);
        rendreModifiable(col_mail, "email", GestionEtudiantsViewModel::setEmail);
        rendreModifiable(col_tlph, "telephone", GestionEtudiantsViewModel::setTelephone);
        rendreModifiable(col_doublant, "a_deja_redouble", GestionEtudiantsViewModel::setA_deja_redouble);
        rendreModifiable(col_adrs, "adresse", GestionEtudiantsViewModel::setAdresse);
        rendreModifiable(col_sexe, "sexe", GestionEtudiantsViewModel::setSexe);
    }

    private void rendreModifiable(TableColumn<GestionEtudiantsViewModel, String> colonne, String champ,
                                  BiConsumer<GestionEtudiantsViewModel, String> modifier) {
        colonne.setCellFactory(TextFieldTableCell.forTableColumn());
        colonne.setOnEditCommit(e -> {
            GestionEtudiantsViewModel ligne = e.getRowValue();
            String valeur = e.getNewValue().trim();
            // La cellule réaffiche la valeur en base jusqu'à l'enregistrement.
            tableView_GestionEtudiant.refresh();
            String erreur = verifier(champ, valeur);
            if (erreur != null) {
                Dialogs.erreur("Modification d'un étudiant", erreur);
                return;
            }
            Object enBase = champ.equals("a_deja_redouble") ? valeur.equals("oui") : valeur;
            Taches.lancer(() -> {
                etudiants.modifierChamp(ligne.getCode_massar(), champ, enBase);
                return null;
            }, fait -> {
                modifier.accept(ligne, valeur);
                tableView_GestionEtudiant.refresh();
            });
        });
    }

    /** Message d'erreur sur la valeur saisie dans le tableau, ou null si elle est valide. */
    private static String verifier(String champ, String valeur) {
        switch (champ) {
            case "nom":
            case "prenom":
                return valeur.isEmpty() || valeur.length() > 25 ? "Le nom et le prénom sont obligatoires (25 caractères au plus)." : null;
            case "telephone":
                return valeur.length() > 15 ? "Le téléphone fait au plus 15 caractères." : null;
            case "a_deja_redouble":
                return valeur.equals("oui") || valeur.equals("non") ? null : "Redoublant : saisissez oui ou non.";
            case "sexe":
                return valeur.equals("Homme") || valeur.equals("Femme") ? null : "Sexe : saisissez Homme ou Femme.";
            default:
                return valeur.length() > 100 ? "L'email et l'adresse font au plus 100 caractères." : null;
        }
    }

    @FXML
    private void CB_grp_gestionEtudiant_selected() {
        int groupe = CB_grp_gestionEtudiant.getValue().getId();
        Taches.lancer(() -> etudiants.listerParGroupe(groupe), liste -> {
            tableView_GestionEtudiant.getItems().clear();
            for (Etudiant e : liste) {
                tableView_GestionEtudiant.getItems().add(new GestionEtudiantsViewModel(e.getCodeMassar(), e.getNom(), e.getPrenom(),
                        Date.valueOf(e.getDateInscription()), e.getEmail(), e.getTelephone(), e.isRedoublant() ? "oui" : "non",
                        e.getAdresse(), e.getSexe()));
            }
        });
    }

    @FXML
    private void supprimer_click() {
        GestionEtudiantsViewModel etudiant = tableView_GestionEtudiant.getSelectionModel().getSelectedItem();
        if (etudiant == null) {
            return;
        }
        if (Dialogs.confirmer("Supression d'un étudiant !", "Etes vous totalement sur de vouloir supprimer l'étudiant <"
                + etudiant.getCode_massar() + "-" + etudiant.getNom() + " " + etudiant.getPrenom()
                + "> ??\n Toutes ses notes seront ainsi supprimer !!")) {
            Taches.lancer(() -> {
                etudiants.supprimer(etudiant.getCode_massar());
                return null;
            }, fait -> tableView_GestionEtudiant.getItems().remove(etudiant));
        }
    }

    private void compterInscriptions() {
        Taches.lancer(() -> etudiants.listerEnAttente().size(), n -> btnInscriptions.setText("Inscriptions en attente : " + n));
    }

    @FXML
    private void inscriptions_click() {
        Navigator.open("Inscriptions", StageStyle.TRANSPARENT).setOnHidden(e -> compterInscriptions());
    }

    @FXML
    private void gestionGroupe_click() {
        Navigator.open("GestionGroupe", StageStyle.TRANSPARENT);
    }
}
