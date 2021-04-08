package com.appscolarite.repository;

import com.appscolarite.db.Database;
import com.appscolarite.model.Matiere;
import com.appscolarite.model.NotesEtudiant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class NoteRepository {

    /** Étudiants d'un groupe avec leurs notes dans la matière que le professeur y enseigne. */
    public List<NotesEtudiant> listerPourProfesseur(String codeProfesseur, int groupeId) throws SQLException {
        String sql = "select e.code_massar, concat(e.prenom, ' ', e.nom) as nom_complet, en.matiere#,"
                + " n.numero_controle, n.Valeur_Note"
                + " from ETUDIANT e"
                + " join ENSEIGNEMENT en on en.groupe# = e.groupe# and en.professeur# = ?"
                + " left join NOTE n on n.etudiant_ = e.code_massar and n.matiere# = en.matiere#"
                + " where e.groupe# = ? and e.inscription_validee = 1"
                + " order by e.code_massar";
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
                        notes = new NotesEtudiant(code, rs.getString("nom_complet"), rs.getInt("matiere#"));
                        parEtudiant.put(code, notes);
                    }
                    int controle = rs.getInt("numero_controle");
                    if (!rs.wasNull()) {
                        notes.setControle(controle, rs.getDouble("Valeur_Note"));
                    }
                }
                return new ArrayList<>(parEtudiant.values());
            }
        }
    }

    /** Enregistre la note d'un contrôle, ou la supprime si elle est vide. */
    public void enregistrer(String codeMassar, int matiereId, int controle, Double valeur) throws SQLException {
        try (Connection connection = Database.connect()) {
            if (valeur == null) {
                executer(connection, "delete from NOTE where etudiant_ = ? and matiere# = ? and numero_controle = ?",
                        codeMassar, matiereId, controle);
            } else if (executer(connection, "update NOTE set Valeur_Note = ? where etudiant_ = ? and matiere# = ? and numero_controle = ?",
                    valeur, codeMassar, matiereId, controle) == 0) {
                executer(connection, "insert into NOTE (Valeur_Note, etudiant_, matiere#, numero_controle) values (?, ?, ?, ?)",
                        valeur, codeMassar, matiereId, controle);
            }
        }
    }

    /** Notes d'un étudiant aux contrôles 1 à 3 d'une matière (null = contrôle non passé). */
    public Double[] lister(String codeMassar, int matiereId) throws SQLException {
        String sql = "select numero_controle, Valeur_Note from NOTE where etudiant_ = ? and matiere# = ?";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, codeMassar);
            statement.setInt(2, matiereId);
            try (ResultSet rs = statement.executeQuery()) {
                Double[] notes = new Double[3];
                while (rs.next()) {
                    notes[rs.getInt("numero_controle") - 1] = rs.getDouble("Valeur_Note");
                }
                return notes;
            }
        }
    }

    /** Toutes les notes d'un étudiant, par matière. */
    public Map<Matiere, Double[]> listerParMatiere(String codeMassar) throws SQLException {
        String sql = "select m.id_matiere, m.LBL_Matiere, m.Coeff, n.numero_controle, n.Valeur_Note"
                + " from NOTE n join MATIERE m on m.id_matiere = n.matiere#"
                + " where n.etudiant_ = ? order by m.id_matiere";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, codeMassar);
            try (ResultSet rs = statement.executeQuery()) {
                Map<Matiere, Double[]> notes = new LinkedHashMap<>();
                Matiere matiere = null;
                while (rs.next()) {
                    if (matiere == null || matiere.getId() != rs.getInt("id_matiere")) {
                        matiere = new Matiere(rs.getInt("id_matiere"), rs.getString("LBL_Matiere"), rs.getInt("Coeff"));
                        notes.put(matiere, new Double[3]);
                    }
                    notes.get(matiere)[rs.getInt("numero_controle") - 1] = rs.getDouble("Valeur_Note");
                }
                return notes;
            }
        }
    }

    /** Notes de tous les étudiants : code Massar → notes par matière. */
    public Map<String, Map<Matiere, Double[]>> listerParEtudiant() throws SQLException {
        String sql = "select n.etudiant_, m.id_matiere, m.LBL_Matiere, m.Coeff, n.numero_controle, n.Valeur_Note"
                + " from NOTE n join MATIERE m on m.id_matiere = n.matiere#";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            Map<Integer, Matiere> matieres = new HashMap<>();
            Map<String, Map<Matiere, Double[]>> notes = new LinkedHashMap<>();
            while (rs.next()) {
                Matiere matiere = matieres.get(rs.getInt("id_matiere"));
                if (matiere == null) {
                    matiere = new Matiere(rs.getInt("id_matiere"), rs.getString("LBL_Matiere"), rs.getInt("Coeff"));
                    matieres.put(matiere.getId(), matiere);
                }
                notes.computeIfAbsent(rs.getString("etudiant_"), code -> new LinkedHashMap<>())
                        .computeIfAbsent(matiere, m -> new Double[3])[rs.getInt("numero_controle") - 1] = rs.getDouble("Valeur_Note");
            }
            return notes;
        }
    }

    private static int executer(Connection connection, String sql, Object... parametres) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            for (int i = 0; i < parametres.length; i++) {
                statement.setObject(i + 1, parametres[i]);
            }
            return statement.executeUpdate();
        }
    }
}
