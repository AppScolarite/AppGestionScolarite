package com.appscolarite.repository;

import com.appscolarite.db.Database;
import com.appscolarite.model.Branche;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BrancheRepository {

    public List<Branche> lister() throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("select * from BRANCHE order by id_branche");
             ResultSet rs = statement.executeQuery()) {
            List<Branche> branches = new ArrayList<>();
            while (rs.next()) {
                branches.add(new Branche(rs.getInt("id_branche"), rs.getString("libelle_branche"),
                        rs.getDouble("prerequis_note"), rs.getString("description_branche")));
            }
            return branches;
        }
    }

    public boolean existe(String libelle) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("select 1 from BRANCHE where libelle_branche = ?")) {
            statement.setString(1, libelle);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void ajouter(String libelle, double prerequisNote, String description) throws SQLException {
        String sql = "insert into BRANCHE (libelle_branche, prerequis_note, description_branche) values (?, ?, ?)";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, libelle);
            statement.setDouble(2, prerequisNote);
            statement.setString(3, description);
            statement.executeUpdate();
        }
    }

    public boolean estUtilisee(int id) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("select 1 from GROUPE where branche# = ?")) {
            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void supprimer(int id) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("delete from BRANCHE where id_branche = ?")) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}
