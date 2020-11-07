package com.appscolarite.repository;

import com.appscolarite.db.Database;
import com.appscolarite.model.Groupe;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GroupeRepository {

    public List<Groupe> lister() throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("select id_groupe, libelle_grp from GROUPE order by id_groupe");
             ResultSet rs = statement.executeQuery()) {
            List<Groupe> groupes = new ArrayList<>();
            while (rs.next()) {
                groupes.add(new Groupe(rs.getInt("id_groupe"), rs.getString("libelle_grp")));
            }
            return groupes;
        }
    }
}
