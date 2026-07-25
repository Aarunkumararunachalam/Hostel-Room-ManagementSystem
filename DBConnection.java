package com.hostel.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection.java
 * -------------------------------------------------
 * Utility class to manage the JDBC connection
 * to the MySQL hostel_db database.
 *
 * SETUP:
 *   1. Make sure MySQL is running.
 *   2. Run hostel_db.sql to create the DB & table.
 *   3. Change DB_URL / DB_USER / DB_PASS if needed.
 * -------------------------------------------------
 */
public class DBConnection {

    // ---- Connection constants ----
    private static final String DB_URL  = "jdbc:mysql://localhost:3306/hostel_db?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";       // Change to your MySQL username
    private static final String DB_PASS = "root";       // Change to your MySQL password

    /**
     * Returns a live Connection to hostel_db.
     * Callers are responsible for closing it.
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Load the MySQL JDBC driver (not required for JDBC 4+, kept for clarity)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found. Add mysql-connector-j to your classpath.", e);
        }
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }
}
