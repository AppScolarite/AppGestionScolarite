package com.appscolarite.repository;

import com.appscolarite.db.Database;
import com.appscolarite.model.Etudiant;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class EtudiantRepository {

    private static final Set<String> COLONNES_MODIFIABLES = Set.of("nom", "prenom", "email", "telephone", "a_deja_redouble", "adresse", "sexe");

    public List<Etudiant> listerParGroupe(int groupeId) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("select * from ETUDIANT where groupe# = ? and inscription_validee = 1 order by code_massar")) {
            statement.setInt(1, groupeId);
            try (ResultSet rs = statement.executeQuery()) {
                List<Etudiant> etudiants = new ArrayList<>();
                while (rs.next()) {
                    Etudiant etudiant = new Etudiant();
                    etudiant.setCodeMassar(rs.getString("code_massar"));
                    etudiant.setNom(rs.getString("nom"));
                    etudiant.setPrenom(rs.getString("prenom"));
                    etudiant.setDateInscription(rs.getObject("date_inscription", LocalDate.class));
                    etudiant.setEmail(rs.getString("email"));
                    etudiant.setTelephone(rs.getString("telephone"));
                    etudiant.setRedoublant(rs.getBoolean("a_deja_redouble"));
                    etudiant.setSexe(rs.getString("sexe"));
                    etudiant.setAdresse(rs.getString("adresse"));
                    etudiants.add(etudiant);
                }
                return etudiants;
            }
        }
    }

    public void modifierChamp(String codeMassar, String colonne, Object valeur) throws SQLException {
        if (!COLONNES_MODIFIABLES.contains(colonne)) {
            throw new IllegalArgumentException("Colonne non modifiable : " + colonne);
        }
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("update ETUDIANT set " + colonne + " = ? where code_massar = ?")) {
            statement.setObject(1, valeur);
            statement.setString(2, codeMassar);
            statement.executeUpdate();
        }
    }

    public void supprimer(String codeMassar) throws SQLException {
        try (Connection connection = Database.connect()) {
            connection.setAutoCommit(false);
            try (PreparedStatement notes = connection.prepareStatement("delete from NOTE where etudiant_ = ?");
                 PreparedStatement etudiant = connection.prepareStatement("delete from ETUDIANT where code_massar = ?")) {
                notes.setString(1, codeMassar);
                notes.executeUpdate();
                etudiant.setString(1, codeMassar);
                etudiant.executeUpdate();
                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }

    public Etudiant trouver(String codeMassar) throws SQLException {
        String sql = "select e.*, g.libelle_grp from ETUDIANT e left join GROUPE g on g.id_groupe = e.groupe# where e.code_massar = ?";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, codeMassar);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next() ? lire(rs) : null;
            }
        }
    }

    /** Inscriptions en attente de validation, les plus anciennes d'abord. */
    public List<Etudiant> listerEnAttente() throws SQLException {
        String sql = "select e.*, g.libelle_grp from ETUDIANT e left join GROUPE g on g.id_groupe = e.groupe#"
                + " where e.inscription_validee = 0 order by e.date_inscription, e.code_massar";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            List<Etudiant> etudiants = new ArrayList<>();
            while (rs.next()) {
                etudiants.add(lire(rs));
            }
            return etudiants;
        }
    }

    public void validerInscription(String codeMassar) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("update ETUDIANT set inscription_validee = 1 where code_massar = ?")) {
            statement.setString(1, codeMassar);
            statement.executeUpdate();
        }
    }

    public void inscrire(Etudiant etudiant) throws SQLException {
        String sql = "insert into ETUDIANT (code_massar, nom, prenom, date_naissance, email, telephone, a_deja_redouble,"
                + " sexe, adresse, groupe#, username, mot_de_passe, inscription_validee) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0)";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, etudiant.getCodeMassar());
            statement.setString(2, etudiant.getNom());
            statement.setString(3, etudiant.getPrenom());
            statement.setDate(4, Date.valueOf(etudiant.getDateNaissance()));
            statement.setString(5, etudiant.getEmail());
            statement.setString(6, etudiant.getTelephone());
            statement.setBoolean(7, etudiant.isRedoublant());
            statement.setString(8, etudiant.getSexe());
            statement.setString(9, etudiant.getAdresse());
            statement.setInt(10, etudiant.getGroupeId());
            statement.setString(11, etudiant.getUsername());
            statement.setString(12, etudiant.getMotDePasse());
            statement.executeUpdate();
        }
    }

    public boolean inscriptionValidee(String codeMassar) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("select inscription_validee from ETUDIANT where code_massar = ?")) {
            statement.setString(1, codeMassar);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next() && rs.getBoolean(1);
            }
        }
    }

    public void mettreAJourProfil(Etudiant etudiant) throws SQLException {
        String sql = "update ETUDIANT set date_naissance = ?, email = ?, telephone = ?, adresse = ?,"
                + " username = ?, mot_de_passe = coalesce(?, mot_de_passe) where code_massar = ?";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDate(1, Date.valueOf(etudiant.getDateNaissance()));
            statement.setString(2, etudiant.getEmail());
            statement.setString(3, etudiant.getTelephone());
            statement.setString(4, etudiant.getAdresse());
            statement.setString(5, etudiant.getUsername());
            statement.setString(6, etudiant.getMotDePasse());
            statement.setString(7, etudiant.getCodeMassar());
            statement.executeUpdate();
        }
    }

    private static Etudiant lire(ResultSet rs) throws SQLException {
        Etudiant etudiant = new Etudiant();
        etudiant.setCodeMassar(rs.getString("code_massar"));
        etudiant.setNom(rs.getString("nom"));
        etudiant.setPrenom(rs.getString("prenom"));
        etudiant.setDateNaissance(rs.getObject("date_naissance", LocalDate.class));
        etudiant.setDateInscription(rs.getObject("date_inscription", LocalDate.class));
        etudiant.setEmail(rs.getString("email"));
        etudiant.setTelephone(rs.getString("telephone"));
        etudiant.setRedoublant(rs.getBoolean("a_deja_redouble"));
        etudiant.setSexe(rs.getString("sexe"));
        etudiant.setAdresse(rs.getString("adresse"));
        etudiant.setGroupeId(rs.getInt("groupe#"));
        etudiant.setGroupe(rs.getString("libelle_grp"));
        etudiant.setUsername(rs.getString("username"));
        etudiant.setMotDePasse(rs.getString("mot_de_passe"));
        return etudiant;
    }
}
