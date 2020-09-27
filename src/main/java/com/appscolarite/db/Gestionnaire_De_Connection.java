package com.appscolarite.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Gestionnaire_De_Connection {

    private Connection connection;
    public static int personnel_connecte;//= -1;
    public static String etudiant_connecte;//= "H1897";
    public static String prof_connecte;//= "P1";

    public static String nom_connecte;//= "null";

    public Connection getConnection() {

        String url = env("DB_URL", "jdbc:sqlserver://localhost:1433;databaseName=system_scolarite");
        String userName = env("DB_USER", "sa");
        String password = env("DB_PASSWORD", "@*9292");

        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver").newInstance();
            connection = DriverManager.getConnection(url, userName, password);


        } catch (Exception e) {
            e.printStackTrace();
        }


        return connection;
    }

    private static String env(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isEmpty() ? fallback : value;
    }


}
