package com.appscolarite.db;

import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ParametresConnexionTest {

    @Test
    void valeursParDefaut() {
        ParametresConnexion p = ParametresConnexion.lire(Map.of(), new Properties());
        assertEquals("jdbc:sqlserver://localhost:1433;databaseName=system_scolarite", p.url());
        assertEquals("sa", p.utilisateur());
        assertEquals("", p.motDePasse());
    }

    @Test
    void lEnvironnementLEmporteSurLeFichier() {
        Properties fichier = new Properties();
        fichier.setProperty("db.url", "jdbc:sqlserver://serveur:1432;databaseName=ecole");
        fichier.setProperty("db.password", "fichier");
        ParametresConnexion p = ParametresConnexion.lire(Map.of("DB_PASSWORD", "env"), fichier);
        assertEquals("serveur", p.serveur());
        assertEquals(1432, p.port());
        assertEquals("ecole", p.base());
        assertEquals("env", p.motDePasse());
    }

    @Test
    void urlSansPortNiBase() {
        ParametresConnexion p = new ParametresConnexion("jdbc:sqlserver://srv\\SQLEXPRESS", "sa", "");
        assertEquals("srv\\SQLEXPRESS", p.serveur());
        assertEquals(1433, p.port());
        assertEquals("system_scolarite", p.base());
    }
}
