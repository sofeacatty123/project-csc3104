package LAB6;

//224704 NUR SOFEA BINTI MUHALIS
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLConnector {
    public static void main(String[] args) {
        // JDBC URL for MySQL (adjust accordingly)
        String url = "jdbc:mysql://localhost:3306/bmiSofea";
        String username = "sofea123";
        String password = "KemasKot321*";

        try {
            // Load the JDBC driver (optional with recent JDBC versions)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to the database
            Connection connection = DriverManager.getConnection(url, username, password);

            System.out.println("Connected to the database!");

            // Don't forget to close the connection
            connection.close();
        } catch (SQLException | ClassNotFoundException ex) {
            ex.printStackTrace();
        }
    }
}
