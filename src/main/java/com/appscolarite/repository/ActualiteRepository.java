package com.appscolarite.repository;

import com.appscolarite.db.Database;
import com.appscolarite.model.Actualite;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ActualiteRepository {

    public List<Actualite> lister() throws SQLException {
        String sql = "select a.sujet, a.description_actualite, concat(p.nom_personnel, ' ', p.prenom_personnel) as auteur"
                + " from ACTUALITE a join PERSONNEL p on a.ajoute_par_personnel# = p.id_personnel order by a.id_actualite";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            List<Actualite> actualites = new ArrayList<>();
            while (rs.next()) {
                actualites.add(new Actualite(rs.getString("sujet"), rs.getString("description_actualite"), rs.getString("auteur")));
            }
            return actualites;
        }
    }

    public void ajouter(String sujet, String description, int personnelId) throws SQLException {
        String sql = "insert into ACTUALITE (sujet, description_actualite, ajoute_par_personnel#) values (?, ?, ?)";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, sujet);
            statement.setString(2, description);
            statement.setInt(3, personnelId);
            statement.executeUpdate();
        }
    }
}
