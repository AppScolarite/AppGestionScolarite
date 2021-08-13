package com.appscolarite.db;

import org.flywaydb.core.Flyway;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Database {

    private static volatile ParametresConnexion parametres = ParametresConnexion.charger();

    private Database() {
    }

    public static ParametresConnexion parametres() {
        return parametres;
    }

    public static void utiliser(ParametresConnexion nouveaux) {
        parametres = nouveaux;
    }

    public static Connection connect() throws SQLException {
        ParametresConnexion p = parametres;
        return DriverManager.getConnection(p.url(), p.utilisateur(), p.motDePasse());
    }

    public static void migrate() {
        ParametresConnexion p = parametres;
        Flyway.configure().dataSource(p.url(), p.utilisateur(), p.motDePasse()).load().migrate();
    }
}
