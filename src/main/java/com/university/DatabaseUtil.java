package com.university;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// This class handles the connection to the database (the "bridge" in EDA)
public class DatabaseUtil {

    // The URL of the database. "university_db" is the name we created in Phase 1
    private static final String URL = "jdbc:mysql://localhost:3306/university_db";

    // The default username for MySQL
    private static final String USER = "root";

    // CHANGE THIS TO YOUR ACTUAL MYSQL PASSWORD
    private static final String PASSWORD = "your_password";

    // Returns a Connection object. Throws SQLException if it fails.
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
