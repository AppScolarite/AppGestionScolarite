package com.appscolarite.repository;

import com.appscolarite.db.Database;
import com.appscolarite.model.Enseignant;
import com.appscolarite.model.GestionProfViewModel;
import com.appscolarite.model.Groupe;
import com.appscolarite.model.Professeur;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProfesseurRepository {

    public Professeur trouver(String code) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("select * from PROFESSEUR where Code_Pro_Nationnal = ?")) {
            statement.setString(1, code);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next() ? lire(rs) : null;
            }
        }
    }

    /** Une ligne par enseignement (professeur, matière, groupe). */
    public List<GestionProfViewModel> listerEnseignements() throws SQLException {
        String sql = "select p.Code_Pro_Nationnal, p.Cin, concat(p.Nom, ' ', p.Prenom) as nom, p.Type_Contrat, m.LBL_Matiere, g.libelle_grp"
                + " from PROFESSEUR p"
                + " join ENSEIGNEMENT en on en.professeur# = p.Code_Pro_Nationnal"
                + " join MATIERE m on m.id_matiere = en.matiere#"
                + " join GROUPE g on g.id_groupe = en.groupe#";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            List<GestionProfViewModel> lignes = new ArrayList<>();
            while (rs.next()) {
                lignes.add(new GestionProfViewModel(rs.getString("Code_Pro_Nationnal"), rs.getString("Cin"), rs.getString("nom"),
                        rs.getString("Type_Contrat"), rs.getString("LBL_Matiere"), rs.getString("libelle_grp")));
            }
            return lignes;
        }
    }

    /** Code du professeur qui porte ce CIN, ou null. */
    public String codeParCin(String cin) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("select Code_Pro_Nationnal from PROFESSEUR where Cin = ?")) {
            statement.setString(1, cin);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next() ? rs.getString(1) : null;
            }
        }
    }

    public List<Enseignant> listerEnseignants() throws SQLException {
        String sql = "select distinct p.Code_Pro_Nationnal, concat(p.Nom, ' ', p.Prenom) as nom, m.id_matiere, m.LBL_Matiere"
                + " from PROFESSEUR p"
                + " join ENSEIGNEMENT en on en.professeur# = p.Code_Pro_Nationnal"
                + " join MATIERE m on m.id_matiere = en.matiere#"
                + " order by m.LBL_Matiere, nom";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            List<Enseignant> enseignants = new ArrayList<>();
            while (rs.next()) {
                enseignants.add(new Enseignant(rs.getString("Code_Pro_Nationnal"), rs.getString("nom"),
                        rs.getInt("id_matiere"), rs.getString("LBL_Matiere")));
            }
            return enseignants;
        }
    }

    /** Nom du professeur qui enseigne la matière au groupe de l'étudiant, ou null. */
    public String nomEnseignant(String codeMassar, int matiereId) throws SQLException {
        String sql = "select concat(p.Nom, ' ', p.Prenom) as nom from PROFESSEUR p"
                + " join ENSEIGNEMENT en on en.professeur# = p.Code_Pro_Nationnal"
                + " join ETUDIANT e on e.groupe# = en.groupe#"
                + " where e.code_massar = ? and en.matiere# = ?";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, codeMassar);
            statement.setInt(2, matiereId);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next() ? rs.getString("nom") : null;
            }
        }
    }

    public void ajouter(Professeur professeur, int matiereId, List<Groupe> groupes) throws SQLException {
        String sql = "insert into PROFESSEUR (Cin, Nom, Prenom, Date_Naissance, Date_Commencement_Contrat, Type_Contrat, Email, Telephone,"
                + " sexe, Adresse, Situation_Familliale, username, mot_de_passe, Code_Pro_Nationnal) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        enregistrer(sql, professeur, matiereId, groupes);
    }

    /** Met à jour la fiche et remplace ses enseignements par ceux donnés. */
    public void modifier(Professeur professeur, int matiereId, List<Groupe> groupes) throws SQLException {
        String sql = "update PROFESSEUR set Cin = ?, Nom = ?, Prenom = ?, Date_Naissance = ?, Date_Commencement_Contrat = ?, Type_Contrat = ?,"
                + " Email = ?, Telephone = ?, sexe = ?, Adresse = ?, Situation_Familliale = ?, username = ?, mot_de_passe = coalesce(?, mot_de_passe)"
                + " where Code_Pro_Nationnal = ?";
        enregistrer(sql, professeur, matiereId, groupes);
    }

    private void enregistrer(String sql, Professeur p, int matiereId, List<Groupe> groupes) throws SQLException {
        try (Connection connection = Database.connect()) {
            connection.setAutoCommit(false);
            try (PreparedStatement fiche = connection.prepareStatement(sql);
                 PreparedStatement anciens = connection.prepareStatement("delete from ENSEIGNEMENT where professeur# = ?");
                 PreparedStatement enseignement = connection.prepareStatement(
                         "insert into ENSEIGNEMENT (professeur#, groupe#, matiere#) values (?, ?, ?)")) {
                fiche.setString(1, p.getCin());
                fiche.setString(2, p.getNom());
                fiche.setString(3, p.getPrenom());
                fiche.setDate(4, Date.valueOf(p.getDateNaissance()));
                fiche.setDate(5, Date.valueOf(p.getDateDebutContrat()));
                fiche.setString(6, p.getTypeContrat());
                fiche.setString(7, p.getEmail());
                fiche.setString(8, p.getTelephone());
                fiche.setString(9, p.getSexe());
                fiche.setString(10, p.getAdresse());
                fiche.setString(11, p.getSituationFamiliale());
                fiche.setString(12, p.getUsername());
                fiche.setString(13, p.getMotDePasse());
                fiche.setString(14, p.getCode());
                fiche.executeUpdate();

                anciens.setString(1, p.getCode());
                anciens.executeUpdate();
                for (Groupe groupe : groupes) {
                    enseignement.setString(1, p.getCode());
                    enseignement.setInt(2, groupe.getId());
                    enseignement.setInt(3, matiereId);
                    enseignement.executeUpdate();
                }
                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }

    public void supprimer(String code) throws SQLException {
        try (Connection connection = Database.connect()) {
            connection.setAutoCommit(false);
            try (PreparedStatement enseignements = connection.prepareStatement("delete from ENSEIGNEMENT where professeur# = ?");
                 PreparedStatement professeur = connection.prepareStatement("delete from PROFESSEUR where Code_Pro_Nationnal = ?")) {
                enseignements.setString(1, code);
                enseignements.executeUpdate();
                professeur.setString(1, code);
                professeur.executeUpdate();
                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }

    public void mettreAJourProfil(Professeur professeur) throws SQLException {
        String sql = "update PROFESSEUR set Date_Naissance = ?, Email = ?, Telephone = ?, Adresse = ?, username = ?, mot_de_passe = coalesce(?, mot_de_passe),"
                + " Type_Contrat = ?, Situation_Familliale = ? where Code_Pro_Nationnal = ?";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDate(1, Date.valueOf(professeur.getDateNaissance()));
            statement.setString(2, professeur.getEmail());
            statement.setString(3, professeur.getTelephone());
            statement.setString(4, professeur.getAdresse());
            statement.setString(5, professeur.getUsername());
            statement.setString(6, professeur.getMotDePasse());
            statement.setString(7, professeur.getTypeContrat());
            statement.setString(8, professeur.getSituationFamiliale());
            statement.setString(9, professeur.getCode());
            statement.executeUpdate();
        }
    }

    private static Professeur lire(ResultSet rs) throws SQLException {
        Professeur professeur = new Professeur();
        professeur.setCode(rs.getString("Code_Pro_Nationnal"));
        professeur.setCin(rs.getString("Cin"));
        professeur.setNom(rs.getString("Nom"));
        professeur.setPrenom(rs.getString("Prenom"));
        professeur.setDateNaissance(rs.getObject("Date_Naissance", LocalDate.class));
        professeur.setDateDebutContrat(rs.getObject("Date_Commencement_Contrat", LocalDate.class));
        professeur.setTypeContrat(rs.getString("Type_Contrat"));
        professeur.setEmail(rs.getString("Email"));
        professeur.setTelephone(rs.getString("Telephone"));
        professeur.setSexe(rs.getString("sexe"));
        professeur.setAdresse(rs.getString("Adresse"));
        professeur.setSituationFamiliale(rs.getString("Situation_Familliale"));
        professeur.setUsername(rs.getString("username"));
        professeur.setMotDePasse(rs.getString("mot_de_passe"));
        return professeur;
    }
}
