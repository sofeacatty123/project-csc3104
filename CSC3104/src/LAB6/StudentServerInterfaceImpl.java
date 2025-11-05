//224704 NUR SOFEA BINTI MUHALIS
package LAB6;
import java.rmi.*;
import java.rmi.server.*;
import java.sql.*;

//@SuppressWarnings("serial")
public class StudentServerInterfaceImpl extends UnicastRemoteObject implements StudentServerInterface {
	//database connection details
    private static final String DB_URL = "jdbc:mysql://localhost:3306/studentDB";
    private static final String USERNAME = "sofea123";
    private static final String PASSWORD = "KemasKot321*";
    private Connection connection; // Database connection object

    public StudentServerInterfaceImpl() throws RemoteException {
        super();
        initializeDatabaseConnection(); //establish db connection
    }
/**    private void initializeDatabaseConnection() {
        try {
            String dbUrl = "jdbc:mysql://localhost:3306/studentDB"; // Specify database here
            String username = "sofea123";
            String password = "KemasKot321*";

            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(dbUrl, username, password);

            // Explicitly select the database using the USE statement
            try (Statement statement = connection.createStatement()) {
                statement.executeUpdate("USE studentDB");
            }
            System.out.println("Database connection established and switched to studentDB.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
**/
   private void initializeDatabaseConnection() {
        try {
        	//load mysql jdbc driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            //establish database connection
            connection = DriverManager.getConnection(DB_URL, USERNAME, PASSWORD);
            System.out.println("Database connection established.");
        } catch (Exception e) {
            System.err.println("Failed to establish database connection.");
            e.printStackTrace();
        }
    } 

    public double findScore(String name) throws RemoteException {
        double score = -1;  // Default value if the student is not found
        String query = "SELECT score FROM students WHERE name = ?"; //to fetch the score 
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, name);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    score = resultSet.getDouble("score"); // Retrieve the score from the result set
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return score;
    } 
  //Closes the database connection when the server is shut down.
    public void closeDatabaseConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

	@Override
	public String getScoreStatement(String studentName) throws RemoteException {
		// TODO Auto-generated method stub
		return null;
	}
}
