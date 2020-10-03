package com.appscolarite.db;

import java.sql.Connection;
import java.sql.SQLException;

public class Gestionnaire_De_Connection {

    private Connection connection;
    public static int personnel_connecte;//= -1;
    public static String etudiant_connecte;//= "H1897";
    public static String prof_connecte;//= "P1";

    public static String nom_connecte;//= "null";

    public Connection getConnection() {
        try {
            connection = Database.connect();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }
}
