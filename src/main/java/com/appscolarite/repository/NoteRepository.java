package com.appscolarite.repository;

import com.appscolarite.db.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NoteRepository {

    /** Notes d'un étudiant dans une matière, dans l'ordre des contrôles. */
    public List<Double> lister(String codeMassar, int matiereId) throws SQLException {
        String sql = "select Valeur_Note from NOTE where etudiant_ = ? and matiere# = ? order by id_note";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, codeMassar);
            statement.setInt(2, matiereId);
            try (ResultSet rs = statement.executeQuery()) {
                List<Double> notes = new ArrayList<>();
                while (rs.next()) {
                    notes.add(rs.getDouble("Valeur_Note"));
                }
                return notes;
            }
        }
    }
}
