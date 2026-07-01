package com.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    // Create and return database connection
    public static Connection getConnection() {

        Connection con = null;

        try {

            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to MySQL database
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/event_mgm",
                    "root",
                    ""
            );

        } catch (Exception e) {

            // Print database connection error
            e.printStackTrace();
        }

        return con;
    }
}