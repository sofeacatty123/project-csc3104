//224704 NUR SOFEA BINTI MUHALIS
package LAB6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class StudentServer {

    // Database connection method
    public static Connection getConnection() throws SQLException {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Connect to MySQL database
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/studentDB", "sofea123", "KemasKot321*");
        } catch (Exception e) {
            throw new SQLException("Failed to connect to the database", e);
        }
    }}