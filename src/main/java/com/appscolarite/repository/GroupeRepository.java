package com.appscolarite.repository;

import com.appscolarite.db.Database;
import com.appscolarite.model.Enseignant;
import com.appscolarite.model.Groupe;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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

    public boolean existe(String libelle) throws SQLException {
        return !requete("select id_groupe, libelle_grp from GROUPE where libelle_grp = ?", libelle).isEmpty();
    }

    /** Crée le groupe et ses enseignements dans une même transaction. */
    public void ajouter(int brancheId, int niveauId, String libelle, List<Enseignant> enseignants) throws SQLException {
        try (Connection connection = Database.connect()) {
            connection.setAutoCommit(false);
            try (PreparedStatement groupe = connection.prepareStatement(
                         "insert into GROUPE (branche#, niveau#, libelle_grp) values (?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
                 PreparedStatement enseignement = connection.prepareStatement(
                         "insert into ENSEIGNEMENT (professeur#, groupe#, matiere#) values (?, ?, ?)")) {
                groupe.setInt(1, brancheId);
                groupe.setInt(2, niveauId);
                groupe.setString(3, libelle);
                groupe.executeUpdate();
                int groupeId;
                try (ResultSet cle = groupe.getGeneratedKeys()) {
                    cle.next();
                    groupeId = cle.getInt(1);
                }
                for (Enseignant enseignant : enseignants) {
                    enseignement.setString(1, enseignant.getCodeProfesseur());
                    enseignement.setInt(2, groupeId);
                    enseignement.setInt(3, enseignant.getMatiereId());
                    enseignement.executeUpdate();
                }
                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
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
