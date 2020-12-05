package com.appscolarite.repository;

import com.appscolarite.db.Database;
import com.appscolarite.model.Etudiant;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class EtudiantRepository {

    public Etudiant trouver(String codeMassar) throws SQLException {
        String sql = "select e.*, g.libelle_grp from ETUDIANT e left join GROUPE g on g.id_groupe = e.groupe# where e.code_massar = ?";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, codeMassar);
            try (ResultSet rs = statement.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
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
    }

    public void inscrire(Etudiant etudiant) throws SQLException {
        String sql = "insert into ETUDIANT (code_massar, nom, prenom, date_naissance, email, telephone, a_deja_redouble,"
                + " sexe, adresse, groupe#, username, mot_de_passe) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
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

    public void mettreAJourProfil(Etudiant etudiant) throws SQLException {
        String sql = "update ETUDIANT set date_naissance = ?, date_inscription = ?, email = ?, telephone = ?, adresse = ?,"
                + " username = ?, mot_de_passe = ? where code_massar = ?";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDate(1, Date.valueOf(etudiant.getDateNaissance()));
            statement.setDate(2, Date.valueOf(etudiant.getDateInscription()));
            statement.setString(3, etudiant.getEmail());
            statement.setString(4, etudiant.getTelephone());
            statement.setString(5, etudiant.getAdresse());
            statement.setString(6, etudiant.getUsername());
            statement.setString(7, etudiant.getMotDePasse());
            statement.setString(8, etudiant.getCodeMassar());
            statement.executeUpdate();
        }
    }
}
