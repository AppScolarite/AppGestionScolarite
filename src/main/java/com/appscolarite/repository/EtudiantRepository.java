package com.appscolarite.repository;

import com.appscolarite.db.Database;
import com.appscolarite.model.Etudiant;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EtudiantRepository {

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
}
