package com.appscolarite.ui;

import com.appscolarite.Session;
import com.appscolarite.db.Database;
import com.appscolarite.model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.sql.*;

import java.net.URL;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.*;
import java.util.Date;

public class Controller implements Initializable {

    @FXML
    public VBox VboxMenu;

    @FXML
    private Pane contenu;

    private Stage stage;

    //*****************************************************

    //*****************************************************

    //*****************************************************

    //************* Panels ********************************

    //*****************************************************

    //*****************************************************

    //*****************************************************

    //****************** Menu ************************
    @FXML
    private Button btnAccueil;

    @FXML
    private Button btnListes;

    @FXML
    private Button btnStatistiques;

    @FXML
    private Button btnGestion;

    @FXML
    private Button btnStatistiquesetudiant;

    @FXML
    private Button btnNotes;

    @FXML
    private Button btnLogOut;

    @FXML
    private Button btnClose;

    @FXML
    private Button btnMinimize;

    @FXML
    private Button btnAlert;

    @FXML
    private Button btnProfil_etd;

    @FXML
    private Label userLBL;

    @FXML
    private ImageView imgUser;

    //*****************************************************

    //*****************************************************
    //******************** util ******************

    //************************

    //**************Gestion Prof********************
    @FXML
    private Button btnGestionProf;

    //**********************************************

    //********************Profile Page *************
    @FXML
    private void profil_show() {
        GererEffect(btnProfil_etd);
        if (Session.est(Role.ETUDIANT)) {
            afficher("ProfilEtudiant");
        } else if (Session.est(Role.PROFESSEUR)) {
            afficher("ProfilProfesseur");
        } else {
            afficher("ProfilAdmin");
        }
    }
    //**********************************************

    @FXML
    public void gestionProf_click() {
        GererEffect(btnGestionProf);
        afficher("Professeurs");
    }

    @FXML
    public void logOut_Click() {
        Session.fermer();
        Navigator.open("Login", StageStyle.UNDECORATED);
        ((Stage) btnLogOut.getScene().getWindow()).close();
    }

    @FXML
    private void btnClose_Click(ActionEvent e) {
        stage = (Stage) ((Button) e.getSource()).getScene().getWindow();
        stage.close();
    }

    @FXML
    private void btnMinimize_Click(ActionEvent e) {
        stage = (Stage) ((Button) e.getSource()).getScene().getWindow();
        stage.setIconified(true);
    }

    @FXML
    public void GestionNote_Click(ActionEvent event) {
        GererEffect(btnListes);
        afficher("NotesProfesseur");
    }

    @FXML
    public void btnNotes_click() {
        GererEffect(btnNotes);
        afficher("MesNotes");
    }

    @FXML
    public void panelGestionEtudiant_click(ActionEvent e) {
        GererEffect(btnGestion);
        afficher("Etudiants");
    }

    @FXML
    public void statistiquePersonnel_Click(ActionEvent event) {
        GererEffect(btnStatistiques);
        afficher("StatistiquesAdmin");
    }

    @FXML
    private void btnStatistiquesetudiant_click(ActionEvent e) {
        GererEffect(btnStatistiquesetudiant);
        afficher("StatistiquesEtudiant");
    }

    private void GererEffect(Button buttonException) {
        btnAccueil.setEffect(null);
        btnProfil_etd.setEffect(null);
        btnGestionProf.setEffect(null);
        btnListes.setEffect(null);
        btnStatistiques.setEffect(null);
        btnGestion.setEffect(null);
        btnStatistiquesetudiant.setEffect(null);
        btnAlert.setEffect(null);
        btnNotes.setEffect(null);

        buttonException.setEffect(new DropShadow());
    }

    @FXML
    private void btnAccueil_click() {
        GererEffect(btnAccueil);
        afficher("Accueil");
    }

    private void afficher(String panneau) {
        Navigator.afficher(panneau);
        contenu.toFront();
        btnClose.toFront();
        btnMinimize.toFront();
    }

    private void Form_Load() {
        userLBL.setText(Session.nomComplet());
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        Navigator.setContenu(contenu);
        Form_Load();

        if (Session.est(Role.ETUDIANT)) {
            VboxMenu.getChildren().remove(btnListes);
            VboxMenu.getChildren().remove(btnStatistiques);
            VboxMenu.getChildren().remove(btnGestion);
            VboxMenu.getChildren().remove(btnAlert);
            VboxMenu.getChildren().remove(btnGestionProf);
            btnStatistiquesetudiant.setVisible(true);
            btnNotes.setVisible(true);
            imgUser.setImage(Navigator.image("graduation.png"));

        } else if (Session.est(Role.PROFESSEUR)) {
            VboxMenu.getChildren().remove(btnStatistiques);
            VboxMenu.getChildren().remove(btnGestion);
            VboxMenu.getChildren().remove(btnStatistiquesetudiant);
            VboxMenu.getChildren().remove(btnGestionProf);
            btnListes.setVisible(true);
            btnAlert.setVisible(true);
            imgUser.setImage(Navigator.image("prof.png"));
        } else {
            VboxMenu.getChildren().remove(btnListes);
            VboxMenu.getChildren().remove(btnAlert);
            VboxMenu.getChildren().remove(btnStatistiquesetudiant);
            btnGestionProf.setVisible(true);
            btnGestion.setVisible(true);
            btnStatistiques.setVisible(true);
        }
        btnAccueil_click();

    }

    @FXML
    public void btnAlert_click() {
        GererEffect(btnAlert);
        afficher("AlerteControle");
    }

}
