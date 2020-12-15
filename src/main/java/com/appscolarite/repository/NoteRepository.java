package com.appscolarite.repository;

import com.appscolarite.db.Database;
import com.appscolarite.model.NotesEtudiant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class NoteRepository {

    /** Étudiants d'un groupe avec leurs notes dans la matière que le professeur y enseigne. */
    public List<NotesEtudiant> listerPourProfesseur(String codeProfesseur, int groupeId) throws SQLException {
        String sql = "select e.code_massar, concat(e.prenom, ' ', e.nom) as nom_complet, n.Valeur_Note"
                + " from ETUDIANT e"
                + " join ENSEIGNEMENT en on en.groupe# = e.groupe# and en.professeur# = ?"
                + " left join NOTE n on n.etudiant_ = e.code_massar and n.matiere# = en.matiere#"
                + " where e.groupe# = ?"
                + " order by e.code_massar, n.id_note";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, codeProfesseur);
            statement.setInt(2, groupeId);
            try (ResultSet rs = statement.executeQuery()) {
                Map<String, NotesEtudiant> parEtudiant = new LinkedHashMap<>();
                while (rs.next()) {
                    String code = rs.getString("code_massar");
                    NotesEtudiant notes = parEtudiant.get(code);
                    if (notes == null) {
                        notes = new NotesEtudiant(code, rs.getString("nom_complet"));
                        parEtudiant.put(code, notes);
                    }
                    double valeur = rs.getDouble("Valeur_Note");
                    if (!rs.wasNull()) {
                        notes.getNotes().add(valeur);
                    }
                }
                return new ArrayList<>(parEtudiant.values());
            }
        }
    }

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
