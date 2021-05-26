package com.appscolarite.ui;

import com.appscolarite.model.Groupe;
import com.appscolarite.model.Matiere;
import com.appscolarite.model.Professeur;
import com.appscolarite.model.Role;
import com.appscolarite.repository.GroupeRepository;
import com.appscolarite.repository.MatiereRepository;
import com.appscolarite.repository.ProfesseurRepository;
import com.appscolarite.repository.UtilisateurRepository;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.FlowPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class ProfesseursController implements Initializable {

    private static final String NOUVEAU = "Nouveau Professeur";
    private static final String MODIFIER = "Modifier";

    @FXML
    private TextField txtCodeProf;
    @FXML
    private TextField txtCIN;
    @FXML
    private TextField txtNomProf;
    @FXML
    private TextField txtEmail;
    @FXML
    private TextField txtTel;
    @FXML
    private TextField txtAdresse;
    @FXML
    private TextField txtUsername;
    @FXML
    private PasswordField txtPassword;
    @FXML
    private DatePicker DP_naissance;
    @FXML
    private DatePicker DP_commencement;
    @FXML
    private ComboBox<String> CB_contrat;
    @FXML
    private RadioButton RB_Femme;
    @FXML
    private RadioButton RB_Homme;
    @FXML
    private RadioButton RB_Marie;
    @FXML
    private RadioButton RB_Ccelib;
    @FXML
    private RadioButton RB_Div;
    @FXML
    private ComboBox<Matiere> CB_Matieres;
    @FXML
    private ComboBox<Groupe> CB_Groupes;
    @FXML
    private FlowPane floawLayout_groupe;
    @FXML
    private TextField txtSearch;
    @FXML
    private Button Btn_Ajouter;
    @FXML
    private Button Btn_Rechercher;
    @FXML
    private ImageView iconBtnProf;

    private final ProfesseurRepository professeurs = new ProfesseurRepository();
    private final MatiereRepository matieres = new MatiereRepository();
    private final GroupeRepository groupes = new GroupeRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        CB_contrat.getItems().setAll("CDD", "CDI");
        CB_Groupes.setPromptText("-Choisir-");
        floawLayout_groupe.setHgap(10);
        floawLayout_groupe.setVgap(10);
        Taches.lancer(matieres::listerNonEnseignees, liste -> CB_Matieres.getItems().setAll(liste));
        Taches.lancer(groupes::lister, liste -> CB_Groupes.getItems().setAll(liste));
    }

    @FXML
    private void Mode_Click(ActionEvent e) {
        boolean modification = ((ToggleButton) e.getSource()).isSelected();
        Btn_Rechercher.setVisible(modification);
        txtSearch.setVisible(modification);
        Btn_Ajouter.setText(modification ? "Mettre à jour" : NOUVEAU);
        iconBtnProf.setImage(Navigator.image(modification ? "refresh.png" : "add.png"));
        if (!modification) {
            vider();
        }
    }

    @FXML
    private void cb_groupe_selected() {
        Groupe groupe = CB_Groupes.getValue();
        if (groupe != null && !groupesChoisis().contains(groupe)) {
            ajouterPastille(groupe);
        }
        Platform.runLater(() -> CB_Groupes.getSelectionModel().clearSelection());
    }

    private void ajouterPastille(Groupe groupe) {
        Label pastille = new Label(groupe.getLibelle());
        pastille.setUserData(groupe);
        pastille.setAlignment(Pos.CENTER);
        pastille.setFont(Font.font("System", FontWeight.BOLD, 12));
        pastille.setPrefHeight(18.0);
        pastille.setPrefWidth(pastille.getText().length() + 80);
        pastille.setBackground(new Background(new BackgroundFill(Color.DODGERBLUE, new CornerRadii(30), Insets.EMPTY)));
        pastille.setOnMouseClicked(e -> floawLayout_groupe.getChildren().remove(pastille));
        floawLayout_groupe.getChildren().add(pastille);
    }

    private List<Groupe> groupesChoisis() {
        List<Groupe> choisis = new ArrayList<>();
        for (Node pastille : floawLayout_groupe.getChildren()) {
            choisis.add((Groupe) pastille.getUserData());
        }
        return choisis;
    }

    @FXML
    private void ajouterProf_click() {
        boolean ajout = Btn_Ajouter.getText().equals(NOUVEAU);
        if (!ajout && !Btn_Ajouter.getText().equals(MODIFIER)) {
            Dialogs.erreur("Professeurs", "Recherchez d'abord le professeur à modifier par son code.");
            return;
        }
        String erreur = verifier(ajout);
        if (erreur != null) {
            Dialogs.erreur("Professeurs", erreur);
            return;
        }
        Professeur professeur = professeurDuFormulaire();
        int matiere = CB_Matieres.getValue().getId();
        List<Groupe> choisis = groupesChoisis();
        Taches.lancer(Btn_Ajouter, () -> enregistrer(professeur, matiere, choisis, ajout), refus -> {
            if (refus != null) {
                Dialogs.erreur("Professeurs", refus);
                return;
            }
            if (ajout) {
                Dialogs.info("Saisie avec succées", "Un Professeur ajouté", "Professeur a bien été ajouté !! ");
            } else {
                Dialogs.info("Information", "Mis à jour de données.", "Professeur a bien été Modifier !!");
                txtSearch.clear();
            }
            vider();
            Taches.lancer(matieres::listerNonEnseignees, liste -> CB_Matieres.getItems().setAll(liste));
        });
    }

    /** Message d'erreur sur le formulaire, ou null s'il est valide. */
    private String verifier(boolean ajout) {
        String code = txtCodeProf.getText().trim();
        String cin = txtCIN.getText().trim();
        String[] nomComplet = txtNomProf.getText().trim().split("\\s+", 2);
        if (code.isEmpty() || cin.isEmpty()) {
            return "Le code et le CIN sont obligatoires.";
        }
        if (code.length() > 20 || cin.length() > 10) {
            return "Le code fait au plus 20 caractères et le CIN au plus 10.";
        }
        if (nomComplet.length < 2) {
            return "Saisissez le nom complet : le nom puis le prénom.";
        }
        if (nomComplet[0].length() > 25 || nomComplet[1].length() > 25) {
            return "Le nom et le prénom font au plus 25 caractères chacun.";
        }
        if (CB_contrat.getValue() == null || Saisie.date(DP_commencement) == null) {
            return "Choisissez le type de contrat et la date de commencement.";
        }
        if (txtEmail.getText().length() > 100 || txtAdresse.getText().length() > 100 || txtTel.getText().length() > 15) {
            return "L'email et l'adresse font au plus 100 caractères, le téléphone au plus 15.";
        }
        if (CB_Matieres.getValue() == null || groupesChoisis().isEmpty()) {
            return "Choisissez la matière et au moins un groupe.";
        }
        if (ajout && txtPassword.getText().isEmpty()) {
            return "Le mot de passe est obligatoire pour un nouveau professeur.";
        }
        return Saisie.verifierCompte(Saisie.date(DP_naissance), txtUsername.getText(), txtPassword.getText());
    }

    /** Enregistre le professeur, ou renvoie pourquoi c'est refusé (code, CIN ou nom d'utilisateur déjà pris). */
    private String enregistrer(Professeur professeur, int matiere, List<Groupe> choisis, boolean ajout) throws SQLException {
        String code = professeur.getCode();
        String cin = professeur.getCin();
        if (ajout && professeurs.trouver(code) != null) {
            return "Le code " + code + " est déjà attribué à un professeur.";
        }
        String titulaire = professeurs.codeParCin(cin);
        if (titulaire != null && !titulaire.equals(code)) {
            return "Le CIN " + cin + " appartient déjà au professeur " + titulaire + ".";
        }
        if (new UtilisateurRepository().estPris(professeur.getUsername(), Role.PROFESSEUR, ajout ? null : code)) {
            return "Le nom d'utilisateur " + professeur.getUsername() + " est déjà utilisé.";
        }
        if (ajout) {
            professeurs.ajouter(professeur, matiere, choisis);
        } else {
            professeurs.modifier(professeur, matiere, choisis);
        }
        return null;
    }

    private Professeur professeurDuFormulaire() {
        String[] nomComplet = txtNomProf.getText().trim().split("\\s+", 2);
        Professeur professeur = new Professeur();
        professeur.setCode(txtCodeProf.getText().trim());
        professeur.setCin(txtCIN.getText().trim());
        professeur.setNom(nomComplet[0]);
        professeur.setPrenom(nomComplet.length > 1 ? nomComplet[1] : "");
        professeur.setDateNaissance(DP_naissance.getValue());
        professeur.setDateDebutContrat(DP_commencement.getValue());
        professeur.setTypeContrat(CB_contrat.getValue());
        professeur.setEmail(txtEmail.getText());
        professeur.setTelephone(txtTel.getText());
        professeur.setSexe(RB_Femme.isSelected() ? RB_Femme.getText() : RB_Homme.getText());
        professeur.setAdresse(txtAdresse.getText());
        professeur.setSituationFamiliale(RB_Ccelib.isSelected() ? RB_Ccelib.getText() : RB_Div.isSelected() ? RB_Div.getText() : RB_Marie.getText());
        professeur.setUsername(txtUsername.getText());
        professeur.setMotDePasse(Saisie.nouveauMotDePasse(txtPassword.getText()));
        return professeur;
    }

    @FXML
    private void chercherProf_click() {
        Btn_Ajouter.setText(MODIFIER);
        String code = txtSearch.getText();
        Taches.lancer(Btn_Rechercher, () -> professeurs.trouver(code), professeur -> afficher(code, professeur));
    }

    private void afficher(String code, Professeur professeur) {
        vider();
        txtSearch.setText(code);
        if (professeur == null) {
            Dialogs.erreur("Professeurs", "Aucun professeur avec le code " + code + ".");
            return;
        }
        txtCodeProf.setText(professeur.getCode());
        txtCodeProf.setEditable(false);
        txtCIN.setText(professeur.getCin());
        txtNomProf.setText(professeur.getNom() + " " + professeur.getPrenom());
        DP_naissance.setValue(professeur.getDateNaissance());
        DP_commencement.setValue(professeur.getDateDebutContrat());
        CB_contrat.setValue(professeur.getTypeContrat());
        txtEmail.setText(professeur.getEmail());
        txtTel.setText(professeur.getTelephone());
        RB_Femme.setSelected("Femme".equals(professeur.getSexe()));
        RB_Homme.setSelected(!RB_Femme.isSelected());
        txtAdresse.setText(professeur.getAdresse());
        RB_Ccelib.setSelected(RB_Ccelib.getText().equals(professeur.getSituationFamiliale()));
        RB_Div.setSelected(RB_Div.getText().equals(professeur.getSituationFamiliale()));
        RB_Marie.setSelected(RB_Marie.getText().equals(professeur.getSituationFamiliale()));
        txtUsername.setText(professeur.getUsername());
        txtPassword.clear();

        Taches.lancer(() -> groupes.listerParProfesseur(code), liste -> liste.forEach(this::ajouterPastille));
        Taches.lancer(() -> matieres.matiereDe(code), matiere -> {
            if (matiere != null) {
                CB_Matieres.getItems().removeIf(m -> m.getId() == matiere.getId());
                CB_Matieres.getItems().add(0, matiere);
                CB_Matieres.setValue(matiere);
            }
        });
    }

    private void vider() {
        for (TextField champ : List.of(txtCodeProf, txtCIN, txtNomProf, txtEmail, txtTel, txtAdresse, txtUsername, txtPassword, txtSearch)) {
            champ.clear();
        }
        txtCodeProf.setEditable(true);
        DP_naissance.setValue(null);
        DP_commencement.setValue(null);
        CB_contrat.setValue(null);
        CB_Matieres.setValue(null);
        RB_Homme.setSelected(true);
        RB_Marie.setSelected(true);
        floawLayout_groupe.getChildren().clear();
    }

    @FXML
    private void listProf_click() {
        Navigator.afficher("ListeProfesseurs");
    }
}
