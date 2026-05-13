/*package org.hms.config;
import java.sql.*;
public class DatabaseConfig {

    private static final String URL = "jdbc:mysql://localhost:3306/?useSSL=false&serverTimezone=UTC";
    private static final String USER = "kemboi";
    private static final String PASS = "Kipngeno@1536";// change to your password
    private static final String DB_NAME="hospital_ict";

    public static void initDatabase() {
        try {
            // Explicitly load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
                 Statement stmt = conn.createStatement()) {

                // Create database
                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS "+ DB_NAME);
                System.out.println("Database created/verified: " + DB_NAME);

                // Create tables
                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS patients (" +
                        "id INT AUTO_INCREMENT PRIMARY KEY," +
                        "firstName VARCHAR(100)," +
                        "lastName VARCHAR(100)," +
                        "dateOfBirth DATE," +
                        "registrationDate TIMESTAMP," +
                        "residences VARCHAR (40),"+
                        "phoneNumber VARCHAR(50) )");

                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS doctors (" +
                        "id INT AUTO_INCREMENT PRIMARY KEY," +
                        "firstName VARCHAR(100)," +
                        "lastName VARCHAR(100)," +
                        "phoneNumber VARCHAR (20)," +
                        "speciality VARCHAR(100))");

                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS appointments (" +
                        "id INT AUTO_INCREMENT PRIMARY KEY," +
                        "patient_id INT," +
                        "doctor_id INT," +
                        "date TIMESTAMP," +
                        "status VARCHAR(20)," +
                        "FOREIGN KEY (patient_id) REFERENCES patients(id)," +
                        "FOREIGN KEY (doctor_id) REFERENCES doctors(id))");

                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS queue (" +
                        "id INT AUTO_INCREMENT PRIMARY KEY," +
                        "patient_id INT," +
                        "queue_number INT," +
                        "status VARCHAR(20)," +
                        "FOREIGN KEY (patient_id) REFERENCES patients(id))");

                System.out.println("Database and tables initialized successfully!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}*/
package org.hms.config;

import java.sql.*;

public class DatabaseConfig {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/";
    private static final String USER = "kemboi";
    private static final String PASS = "Kipngeno@1536";
    private static final String DB_NAME = "hospital_ict_db";

    // Initialize database and tables
    public static void initDatabase() {
        try {
            // Load MySQL driver explicitly
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create database if it doesn't exist
            try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
                 Statement stmt = conn.createStatement()) {

                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
                System.out.println("Database created/verified: " + DB_NAME);

                // Connect to the newly created database to create tables
                try (Connection dbConn = DriverManager.getConnection(DB_URL + DB_NAME, USER, PASS);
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

    // Utility method to get a connection to the hospital_ict database
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL + DB_NAME + "?useSSL=false&serverTimezone=UTC", USER, PASS);
    }
}
