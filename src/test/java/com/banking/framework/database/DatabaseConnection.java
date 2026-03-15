package com.banking.framework.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static Connection connection;

    public static Connection getConnection() {

        try {

            if (connection == null) {

                connection = DriverManager.getConnection(
                        "jdbc:postgresql://localhost:5432/parabank",
                        "postgres",
                        "password"
                );

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return connection;
    }
}