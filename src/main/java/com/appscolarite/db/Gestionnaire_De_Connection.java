package com.appscolarite.db;

import java.sql.Connection;
import java.sql.SQLException;

public class Gestionnaire_De_Connection {

    private Connection connection;

    public Connection getConnection() {
        try {
            connection = Database.connect();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }
}
