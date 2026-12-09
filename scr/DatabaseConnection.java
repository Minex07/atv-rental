package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/centru_inchirieri_atv";
    private static final String USER = "root";  // sau ce user ai tu
    private static final String PASSWORD = "admin";

    public static Connection connect() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println("Conexiunea a esuat: " + e.getMessage());
            return null;
        }
    }
}
