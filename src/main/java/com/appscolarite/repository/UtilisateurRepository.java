package com.appscolarite.repository;

import com.appscolarite.db.Database;
import com.appscolarite.model.Role;
import com.appscolarite.model.Utilisateur;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class UtilisateurRepository {

    private static final String SQL_TROUVER =
            "select 'ADMIN' as role, cast(id_personnel as varchar(20)) as identifiant, concat(nom_personnel, ' ', prenom_personnel) as nom"
                    + " from PERSONNEL where username = ? and mot_de_passe = ?"
                    + " union all"
                    + " select 'PROFESSEUR', Code_Pro_Nationnal, concat(Nom, ' ', Prenom)"
                    + " from PROFESSEUR where username = ? and mot_de_passe = ?"
                    + " union all"
                    + " select 'ETUDIANT', code_massar, concat(nom, ' ', prenom)"
                    + " from ETUDIANT where username = ? and mot_de_passe = ?";

    public Optional<Utilisateur> trouver(String username, String motDePasse) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(SQL_TROUVER)) {
            for (int i = 1; i <= 6; i += 2) {
                statement.setString(i, username);
                statement.setString(i + 1, motDePasse);
            }
            try (ResultSet rs = statement.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }
                return Optional.of(new Utilisateur(Role.valueOf(rs.getString("role")), rs.getString("identifiant"), rs.getString("nom")));
            }
        }
    }
}
