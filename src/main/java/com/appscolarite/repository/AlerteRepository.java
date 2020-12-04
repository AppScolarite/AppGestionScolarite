package com.appscolarite.repository;

import com.appscolarite.db.Database;
import com.appscolarite.model.AlerteControle;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlerteRepository {

    public List<AlerteControle> listerPourEtudiant(String codeMassar) throws SQLException {
        String sql = "select a.*, g.libelle_grp from ALERT_CONTROLE a"
                + " join GROUPE g on a.groupe# = g.id_groupe"
                + " join ETUDIANT e on e.groupe# = g.id_groupe"
                + " where e.code_massar = ? order by a.date_control";
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, codeMassar);
            try (ResultSet rs = statement.executeQuery()) {
                List<AlerteControle> alertes = new ArrayList<>();
                while (rs.next()) {
                    alertes.add(new AlerteControle(rs.getInt("groupe#"), rs.getString("libelle_grp"), rs.getDate("date_control").toLocalDate(),
                            rs.getString("heure_debut"), rs.getString("heure_fin"), rs.getString("statut"), rs.getString("description_control")));
                }
                return alertes;
            }
        }
    }
}
