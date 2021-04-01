package com.appscolarite.repository;

import com.appscolarite.db.Database;
import com.appscolarite.model.Personnel;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class PersonnelRepository {

    public Personnel trouver(int id) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("select * from PERSONNEL where id_personnel = ?")) {
            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                Personnel personnel = new Personnel();
                personnel.setId(rs.getInt("id_personnel"));
                personnel.setNom(rs.getString("nom_personnel"));
                personnel.setPrenom(rs.getString("prenom_personnel"));
                personnel.setDateNaissance(rs.getObject("date_naissance_personnel", LocalDate.class));
                personnel.setEmail(rs.getString("email_personnel"));
                personnel.setTelephone(rs.getString("telephone_personnel"));
                personnel.setSexe(rs.getString("sexe"));
                personnel.setAdresse(rs.getString("adresse"));
                personnel.setUsername(rs.getString("username"));
                personnel.setMotDePasse(rs.getString("mot_de_passe"));
                return personnel;
            }
        }
    }

    public void mettreAJourProfil(Personnel personnel) throws SQLException {
        String sql = "update PERSONNEL set date_naissance_personnel = ?, email_personnel = ?, telephone_personnel = ?, adresse = ?,"
                + " username = ?, mot_de_passe = coalesce(?, mot_de_passe) where id_personnel = ?";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDate(1, Date.valueOf(personnel.getDateNaissance()));
            statement.setString(2, personnel.getEmail());
            statement.setString(3, personnel.getTelephone());
            statement.setString(4, personnel.getAdresse());
            statement.setString(5, personnel.getUsername());
            statement.setString(6, personnel.getMotDePasse());
            statement.setInt(7, personnel.getId());
            statement.executeUpdate();
        }
    }
}
