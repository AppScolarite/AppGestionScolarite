package com.appscolarite.repository;

import com.appscolarite.db.Database;
import com.appscolarite.model.Professeur;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class ProfesseurRepository {

    public Professeur trouver(String code) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("select * from PROFESSEUR where Code_Pro_Nationnal = ?")) {
            statement.setString(1, code);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next() ? lire(rs) : null;
            }
        }
    }

    /** Nom du professeur qui enseigne la matière au groupe de l'étudiant, ou null. */
    public String nomEnseignant(String codeMassar, int matiereId) throws SQLException {
        String sql = "select concat(p.Nom, ' ', p.Prenom) as nom from PROFESSEUR p"
                + " join ENSEIGNEMENT en on en.professeur# = p.Code_Pro_Nationnal"
                + " join ETUDIANT e on e.groupe# = en.groupe#"
                + " where e.code_massar = ? and en.matiere# = ?";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, codeMassar);
            statement.setInt(2, matiereId);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next() ? rs.getString("nom") : null;
            }
        }
    }

    public void mettreAJourProfil(Professeur professeur) throws SQLException {
        String sql = "update PROFESSEUR set Date_Naissance = ?, Email = ?, Telephone = ?, Adresse = ?, username = ?, mot_de_passe = ?,"
                + " Type_Contrat = ?, Situation_Familliale = ? where Code_Pro_Nationnal = ?";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDate(1, Date.valueOf(professeur.getDateNaissance()));
            statement.setString(2, professeur.getEmail());
            statement.setString(3, professeur.getTelephone());
            statement.setString(4, professeur.getAdresse());
            statement.setString(5, professeur.getUsername());
            statement.setString(6, professeur.getMotDePasse());
            statement.setString(7, professeur.getTypeContrat());
            statement.setString(8, professeur.getSituationFamiliale());
            statement.setString(9, professeur.getCode());
            statement.executeUpdate();
        }
    }

    private static Professeur lire(ResultSet rs) throws SQLException {
        Professeur professeur = new Professeur();
        professeur.setCode(rs.getString("Code_Pro_Nationnal"));
        professeur.setCin(rs.getString("Cin"));
        professeur.setNom(rs.getString("Nom"));
        professeur.setPrenom(rs.getString("Prenom"));
        professeur.setDateNaissance(rs.getObject("Date_Naissance", LocalDate.class));
        professeur.setDateDebutContrat(rs.getObject("Date_Commencement_Contrat", LocalDate.class));
        professeur.setTypeContrat(rs.getString("Type_Contrat"));
        professeur.setEmail(rs.getString("Email"));
        professeur.setTelephone(rs.getString("Telephone"));
        professeur.setSexe(rs.getString("sexe"));
        professeur.setAdresse(rs.getString("Adresse"));
        professeur.setSituationFamiliale(rs.getString("Situation_Familliale"));
        professeur.setUsername(rs.getString("username"));
        professeur.setMotDePasse(rs.getString("mot_de_passe"));
        return professeur;
    }
}
