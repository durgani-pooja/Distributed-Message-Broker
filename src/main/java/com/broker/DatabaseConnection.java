package com.broker;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            System.getenv().getOrDefault(
                    "DB_URL",
                    "jdbc:mysql://localhost:3306/message_broker_db"
            );

    private static final String USER =
            System.getenv().getOrDefault("DB_USER", "root");

    public static Connection getConnection() throws SQLException {

        String password = System.getenv("DB_PASSWORD");

        if (password == null || password.isBlank()) {
            throw new IllegalStateException(
                    "Please configure the DB_PASSWORD environment variable."
            );
        }

        return DriverManager.getConnection(URL, USER, password);
    }
}