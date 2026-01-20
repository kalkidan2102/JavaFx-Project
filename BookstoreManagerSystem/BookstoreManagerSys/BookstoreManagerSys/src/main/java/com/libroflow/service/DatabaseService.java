package com.libroflow.service;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.stream.Collectors;

public class DatabaseService {

    // Ideally move to properties file
    private static final String BASE_URL = "jdbc:postgresql://localhost:5432/";
    private static final String DB_NAME = "libroflow";
    private static final String USER = "postgres";
    private static final String PASS = "12345678"; // As updated by user

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(BASE_URL + DB_NAME, USER, PASS);
    }

    public static void initDatabase() {
        // 1. Check if DB exists, if not create it
        createDatabaseIfNotExists();

        // 2. Run schema
        try (Connection conn = getConnection();
                Statement stmt = conn.createStatement()) {

            // Load schema.sql from resources
            try (InputStream is = DatabaseService.class.getResourceAsStream("/sql/schema.sql")) {
                if (is == null) {
                    System.err.println("Schema.sql not found!");
                    return;
                }

                String sql = new BufferedReader(new InputStreamReader(is))
                        .lines().collect(Collectors.joining("\n"));

                stmt.execute(sql);

                // Ensure columns added later exist in existing tables
                try {
                    stmt.execute("ALTER TABLE books ADD COLUMN IF NOT EXISTS active BOOLEAN DEFAULT TRUE");
                } catch (Exception e) {
                    // Suppress if already exists (postgres version < 9.6 might not support IF NOT
                    // EXISTS in ALTER)
                }

                System.out.println("Database schema initialized successfully.");
            }

        } catch (Exception e) {
            System.err.println("Database initialization/schema failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void createDatabaseIfNotExists() {
        try (Connection conn = DriverManager.getConnection(BASE_URL + "postgres", USER, PASS);
                Statement stmt = conn.createStatement()) {

            // Check existence
            boolean exists = false;
            try (java.sql.ResultSet rs = conn.getMetaData().getCatalogs()) {
                while (rs.next()) {
                    if (DB_NAME.equals(rs.getString(1))) {
                        exists = true;
                        break;
                    }
                }
            }

            if (!exists) {
                System.out.println("Database 'libroflow' not found. Creating...");
                stmt.executeUpdate("CREATE DATABASE " + DB_NAME);
                System.out.println("Database 'libroflow' created.");
            }

        } catch (SQLException e) {
            System.err.println("Failed to check/create database: " + e.getMessage());
            // It might fail if we can't connect to postgres DB, but we'll try to proceed
        }
    }
}
