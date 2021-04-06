package com.appscolarite.repository;

import com.appscolarite.db.Database;
import com.appscolarite.model.Role;
import com.appscolarite.model.Utilisateur;
import com.appscolarite.service.MotDePasseService;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class UtilisateurRepository {

    private static final String SQL_TROUVER =
            "select 'ADMIN' as role, cast(id_personnel as varchar(20)) as identifiant, concat(nom_personnel, ' ', prenom_personnel) as nom,"
                    + " mot_de_passe from PERSONNEL where username = ?"
                    + " union all"
                    + " select 'PROFESSEUR', Code_Pro_Nationnal, concat(Nom, ' ', Prenom), mot_de_passe"
                    + " from PROFESSEUR where username = ?"
                    + " union all"
                    + " select 'ETUDIANT', code_massar, concat(nom, ' ', prenom), mot_de_passe"
                    + " from ETUDIANT where username = ?";

    /** Vrai si un autre compte, quel que soit son profil, utilise déjà ce nom d'utilisateur (casse ignorée). */
    public boolean estPris(String username, Role role, String identifiant) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(SQL_TROUVER)) {
            for (int i = 1; i <= 3; i++) {
                statement.setString(i, username);
            }
            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    if (Role.valueOf(rs.getString("role")) != role || !rs.getString("identifiant").equals(identifiant)) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /** Compte dont le nom d'utilisateur et le mot de passe (comparé à son hachage) correspondent. */
    public Optional<Utilisateur> trouver(String username, String motDePasse) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(SQL_TROUVER)) {
            for (int i = 1; i <= 3; i++) {
                statement.setString(i, username);
            }
            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    if (MotDePasseService.verifier(motDePasse, rs.getString("mot_de_passe"))) {
                        return Optional.of(new Utilisateur(Role.valueOf(rs.getString("role")), rs.getString("identifiant"), rs.getString("nom")));
                    }
                }
                return Optional.empty();
            }
        }
    }
}
