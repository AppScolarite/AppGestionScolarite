package com.appscolarite.repository;

import com.appscolarite.db.Database;
import com.appscolarite.model.Niveau;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NiveauRepository {

    public List<Niveau> lister() throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("select id_niveau, libelle_niveau from NIVEAU order by id_niveau");
             ResultSet rs = statement.executeQuery()) {
            List<Niveau> niveaux = new ArrayList<>();
            while (rs.next()) {
                niveaux.add(new Niveau(rs.getInt("id_niveau"), rs.getString("libelle_niveau")));
            }
            return niveaux;
        }
    }
}
