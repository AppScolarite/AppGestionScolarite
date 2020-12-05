package com.appscolarite.repository;

import com.appscolarite.db.Database;
import com.appscolarite.model.Matiere;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MatiereRepository {

    public List<Matiere> lister() throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("select id_matiere, LBL_Matiere, Coeff from MATIERE order by id_matiere");
             ResultSet rs = statement.executeQuery()) {
            List<Matiere> matieres = new ArrayList<>();
            while (rs.next()) {
                matieres.add(new Matiere(rs.getInt("id_matiere"), rs.getString("LBL_Matiere"), rs.getInt("Coeff")));
            }
            return matieres;
        }
    }
}
