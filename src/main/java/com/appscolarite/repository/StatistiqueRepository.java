package com.appscolarite.repository;

import com.appscolarite.db.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

public class StatistiqueRepository {

    public int nombreEtudiants() throws SQLException {
        return entier("select count(*) from ETUDIANT where inscription_validee = 1");
    }

    public int nombreProfesseurs() throws SQLException {
        return entier("select count(*) from PROFESSEUR");
    }

    public int nombreGroupes() throws SQLException {
        return entier("select count(*) from GROUPE");
    }

    public int nombreEtudiants(String sexe) throws SQLException {
        return entier("select count(*) from ETUDIANT where inscription_validee = 1 and sexe = ?", sexe);
    }

    /** Nombre de notes supérieures ou égales à 10 (reussies) ou inférieures à 10. */
    public int nombreNotes(boolean reussies) throws SQLException {
        return entier("select count(*) from NOTE where Valeur_Note " + (reussies ? ">=" : "<") + " 10");
    }

    /** Nombre de notes de l'étudiant supérieures ou égales à 10 (reussies) ou inférieures à 10. */
    public int nombreNotes(String codeMassar, boolean reussies) throws SQLException {
        return entier("select count(*) from NOTE where etudiant_ = ? and Valeur_Note " + (reussies ? ">=" : "<") + " 10", codeMassar);
    }

    /** Nombre d'étudiants de chaque groupe, groupes vides compris. */
    public Map<String, Integer> effectifsParGroupe() throws SQLException {
        String sql = "select g.libelle_grp, count(e.code_massar) from GROUPE g"
                + " left join ETUDIANT e on e.groupe# = g.id_groupe and e.inscription_validee = 1"
                + " group by g.id_groupe, g.libelle_grp order by g.libelle_grp";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            Map<String, Integer> effectifs = new LinkedHashMap<>();
            while (rs.next()) {
                effectifs.put(rs.getString(1), rs.getInt(2));
            }
            return effectifs;
        }
    }

    private static int entier(String sql, Object... parametres) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            for (int i = 0; i < parametres.length; i++) {
                statement.setObject(i + 1, parametres[i]);
            }
            try (ResultSet rs = statement.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }
}
