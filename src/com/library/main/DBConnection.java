package com.library.main;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/library_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Prsnt#2oo8";   // change to your MySQL password

    public static Connection getConnection() {

        Connection conn = null;

        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database connected successfully.");
        } catch (Exception e) {
            System.out.println("Database connection failed.");
            e.printStackTrace();
        }

        return conn;
    }
}
