package com.hotel.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Database connection utility class.
 * Manages JDBC connections to the MySQL database.
 * 
 * ⚠️ CONFIGURE: Update DB_URL, DB_USER, DB_PASSWORD before running.
 */
public class DBConnection {

    // ===== DATABASE CONFIGURATION =====
    private static final String DB_URL      = "jdbc:mysql://localhost:3306/hotel_booking_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String DB_USER     = "root";       // Change to your MySQL username
    private static final String DB_PASSWORD = "root";       // Change to your MySQL password
    private static final String DB_DRIVER   = "com.mysql.cj.jdbc.Driver";
    // ==================================

    // Static block to load JDBC driver once
    static {
        try {
            Class.forName(DB_DRIVER);
            System.out.println("[DBConnection] MySQL JDBC Driver registered successfully.");
        } catch (ClassNotFoundException e) {
            System.err.println("[DBConnection] ERROR: MySQL JDBC Driver not found!");
            throw new ExceptionInInitializerError(e);
        }
    }

    /**
     * Returns a new database connection.
     * Caller is responsible for closing the connection.
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    /**
     * Tests the database connection.
     */
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("[DBConnection] Connection test failed: " + e.getMessage());
            return false;
        }
    }

    // Private constructor to prevent instantiation
    private DBConnection() {}
}
