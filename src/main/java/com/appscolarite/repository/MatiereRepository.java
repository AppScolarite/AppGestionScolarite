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
        return requete("select id_matiere, LBL_Matiere, Coeff from MATIERE order by id_matiere", null);
    }

    public List<Matiere> listerNonEnseignees() throws SQLException {
        return requete("select id_matiere, LBL_Matiere, Coeff from MATIERE"
                + " where id_matiere not in (select matiere# from ENSEIGNEMENT) order by id_matiere", null);
    }

    /** Matières enseignées dans le groupe de l'étudiant. */
    public List<Matiere> listerPourEtudiant(String codeMassar) throws SQLException {
        return requete("select distinct m.id_matiere, m.LBL_Matiere, m.Coeff from MATIERE m"
                + " join ENSEIGNEMENT en on en.matiere# = m.id_matiere"
                + " join ETUDIANT e on e.groupe# = en.groupe#"
                + " where e.code_massar = ? order by m.id_matiere", codeMassar);
    }

    /** Matière enseignée par le professeur, ou null. */
    public Matiere matiereDe(String codeProfesseur) throws SQLException {
        List<Matiere> matieres = requete("select distinct m.id_matiere, m.LBL_Matiere, m.Coeff from MATIERE m"
                + " join ENSEIGNEMENT en on en.matiere# = m.id_matiere where en.professeur# = ?", codeProfesseur);
        return matieres.isEmpty() ? null : matieres.get(0);
    }

    public boolean existe(String libelle) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("select 1 from MATIERE where LBL_Matiere = ?")) {
            statement.setString(1, libelle);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void ajouter(String libelle, int coefficient) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("insert into MATIERE (LBL_Matiere, Date_Ajout, Coeff) values (?, getdate(), ?)")) {
            statement.setString(1, libelle);
            statement.setInt(2, coefficient);
            statement.executeUpdate();
        }
    }

    public boolean estUtilisee(int id) throws SQLException {
        String sql = "select 1 from ENSEIGNEMENT where matiere# = ? union all select 1 from NOTE where matiere# = ?";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.setInt(2, id);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void supprimer(int id) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("delete from MATIERE where id_matiere = ?")) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }

    private List<Matiere> requete(String sql, String parametre) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            if (parametre != null) {
                statement.setString(1, parametre);
            }
            try (ResultSet rs = statement.executeQuery()) {
                List<Matiere> matieres = new ArrayList<>();
                while (rs.next()) {
                    matieres.add(new Matiere(rs.getInt("id_matiere"), rs.getString("LBL_Matiere"), rs.getInt("Coeff")));
                }
                return matieres;
            }
        }
    }
}
