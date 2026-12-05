
package org.hms.config;

import io.github.cdimascio.dotenv.Dotenv;
import java.sql.*;

public class DatabaseConfig {

    private static final Dotenv dotenv = Dotenv.load();

    private static final String DB_URL = dotenv.get("DB_URL");
    private static final String USER = dotenv.get("DB_USER");
    private static final String PASS = dotenv.get("DB_PASSWORD");
    private static final String DB_NAME = dotenv.get("DB_NAME");

    // Initialize database and tables
    public static void initDatabase() {
        try {
            // Load MySQL driver explicitly
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create database if it doesn't exist
            try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
                 Statement stmt = conn.createStatement()) {

                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS `" + DB_NAME + "`");

                System.out.println("Database created/verified: " + DB_NAME);

                // Connect to the newly created database
                try (Connection dbConn = DriverManager.getConnection(
                        DB_URL + DB_NAME + "?useSSL=false&serverTimezone=UTC",
                        USER, PASS);

                     Statement dbStmt = dbConn.createStatement()) {

                    // Patients table
                    dbStmt.executeUpdate("CREATE TABLE IF NOT EXISTS patients (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY," +
                            "firstName VARCHAR(100)," +
                            "lastName VARCHAR(100)," +
                            "dateOfBirth DATE," +
                            "registrationDate TIMESTAMP," +
                            "residences VARCHAR(40)," +
                            "phoneNumber VARCHAR(50))");

                    // Doctors table
                    dbStmt.executeUpdate("CREATE TABLE IF NOT EXISTS doctors (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY," +
                            "firstName VARCHAR(100)," +
                            "lastName VARCHAR(100)," +
                            "phoneNumber VARCHAR(20)," +
                            "speciality VARCHAR(100))");

                    // Appointments table
                    dbStmt.executeUpdate("CREATE TABLE IF NOT EXISTS appointments (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY," +
                            "patient_id INT," +
                            "doctor_id INT," +
                            "date TIMESTAMP," +
                            "status VARCHAR(20)," +
                            "FOREIGN KEY (patient_id) REFERENCES patients(id)," +
                            "FOREIGN KEY (doctor_id) REFERENCES doctors(id))");

                    // Queue table
                    dbStmt.executeUpdate("CREATE TABLE IF NOT EXISTS queue (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY," +
                            "patient_id INT," +
                            "queue_number INT," +
                            "status VARCHAR(20)," +
                            "FOREIGN KEY (patient_id) REFERENCES patients(id))");

                    System.out.println("Database and tables initialized successfully!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Utility method to get a connection to the hospital database
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                DB_URL + DB_NAME + "?useSSL=false&serverTimezone=UTC",
                USER,
                PASS
        );
    }
}
