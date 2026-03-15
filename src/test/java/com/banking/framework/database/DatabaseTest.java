package com.banking.framework.database;

import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseTest {

    @Test
    public void verifyAccountsTable() {

        try {

            Connection connection = DatabaseConnection.getConnection();

            Statement statement = connection.createStatement();

            ResultSet resultSet = statement.executeQuery("SELECT * FROM account");

            while (resultSet.next()) {

                System.out.println("Account ID: " + resultSet.getInt("id"));

            }

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}