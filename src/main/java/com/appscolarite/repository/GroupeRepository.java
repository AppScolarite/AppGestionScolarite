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
        return requete("select id_groupe, libelle_grp from GROUPE order by id_groupe", null);
    }

    public List<Groupe> listerParProfesseur(String codeProfesseur) throws SQLException {
        return requete("select distinct g.id_groupe, g.libelle_grp from GROUPE g"
                + " join ENSEIGNEMENT en on en.groupe# = g.id_groupe"
                + " where en.professeur# = ? order by g.id_groupe", codeProfesseur);
    }

    public void ajouter(int brancheId, int niveauId, String libelle) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("insert into GROUPE (branche#, niveau#, libelle_grp) values (?, ?, ?)")) {
            statement.setInt(1, brancheId);
            statement.setInt(2, niveauId);
            statement.setString(3, libelle);
            statement.executeUpdate();
        }
    }

    private List<Groupe> requete(String sql, String parametre) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            if (parametre != null) {
                statement.setString(1, parametre);
            }
            try (ResultSet rs = statement.executeQuery()) {
                List<Groupe> groupes = new ArrayList<>();
                while (rs.next()) {
                    groupes.add(new Groupe(rs.getInt("id_groupe"), rs.getString("libelle_grp")));
                }
                return groupes;
            }
        }
    }
}
