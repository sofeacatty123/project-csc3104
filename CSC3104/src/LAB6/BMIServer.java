//224704 NUR SOFEA BINTI MUHALIS
package LAB6;

//BMIServer.java
//BMIServer.java
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Date;

public class BMIServer extends Application {
	
	// Database connection for storing client BMI data.
    private Connection connection;

    @Override
    public void start(Stage primaryStage) {
        TextArea ta = new TextArea();
        Scene scene = new Scene(new ScrollPane(ta), 450, 200);
        primaryStage.setTitle("BMI Server");
        primaryStage.setScene(scene);
        primaryStage.show();

        new Thread(() -> {
            try {
            	// Establishes a connection to the database.
                initializeDatabase();
                
             // Opens a server socket to listen for client connections.
                ServerSocket serverSocket = new ServerSocket(8056);
                Platform.runLater(() -> ta.appendText("BMI Server started at " + new Date() + "\n"));

                while (true) {
                	// Accepts a client connection.
                    Socket socket = serverSocket.accept();
                    Platform.runLater(() -> ta.appendText("Client connected: " + socket + "\n"));
                 // Creates a new thread to handle the connected client.
                    new Thread(new HandleClient(socket, ta, connection)).start();
                }
            } catch (IOException | SQLException ex) {
                Platform.runLater(() -> ta.appendText("Error: " + ex.getMessage() + "\n"));
            }
        }).start();
    }
 // Connects to the MySQL database
    private void initializeDatabase() throws SQLException {
        connection = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/bmiSofea", // Update with your database details
            "sofea123",
            "KemasKot321*"
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
 // A nested class to handle communication with a single client.
    class HandleClient implements Runnable {
        private final Socket socket;
        private final TextArea ta;
        private final Connection connection;

        public HandleClient(Socket socket, TextArea ta, Connection connection) {
            this.socket = socket;
            this.ta = ta;
            this.connection = connection;
        }

        @Override
     // Processes client requests and sends responses.
        public void run() {
            try (DataInputStream inputFromClient = new DataInputStream(socket.getInputStream());
                 DataOutputStream outputToClient = new DataOutputStream(socket.getOutputStream())) {

                String name = inputFromClient.readUTF();
                int age = inputFromClient.readInt();
                double weight = inputFromClient.readDouble();
                double height = inputFromClient.readDouble();

                if (height <= 0) {
                    throw new IllegalArgumentException("Height must be greater than zero.");
                }
             // Calculates the BMI based on the client's input.
                double bmi = weight / (height * height);
                String status = getStatus(bmi);
             // Saves the client data and BMI information to the database
                saveToDatabase(name, age, weight, height, bmi, status);

                outputToClient.writeDouble(bmi);
                outputToClient.writeUTF(status);

                Platform.runLater(() -> {
                    ta.appendText("Name: " + name + "\n");
                    ta.appendText("Age: " + age + "\n");
                    ta.appendText("Weight: " + weight + "\n");
                    ta.appendText("Height: " + height + "\n");
                    ta.appendText("BMI: " + String.format("%.2f", bmi) + "\n");
                    ta.appendText("Status: " + status + "\n\n");
                });

            } catch (IOException | IllegalArgumentException ex) {
                Platform.runLater(() -> ta.appendText("Error handling client: " + ex.getMessage() + "\n"));
            }
        }

        private String getStatus(double bmi) {
        	// Determines BMI classification (e.g., Normal, Overweight, Obese).
            if (bmi >= 40.0) return "Obese Class III";
            if (bmi >= 35.0) return "Obese Class II";
            if (bmi >= 30.0) return "Obese Class I";
            if (bmi >= 25.0) return "Overweight";
            if (bmi >= 18.5) return "Normal Weight";
            return "Underweight";
        }
     // Inserts the client data into the database.
        private void saveToDatabase(String name, int age, double weight, double height, double bmi, String status) {
            String sql = "INSERT INTO bmi_records (name, age, weight, height, bmi, status) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setString(1, name);
                ps.setInt(2, age);
                ps.setDouble(3, weight);
                ps.setDouble(4, height);
                ps.setDouble(5, bmi);
                ps.setString(6, status);
                ps.executeUpdate();
            } catch (SQLException ex) {
                Platform.runLater(() -> ta.appendText("Database error: " + ex.getMessage() + "\n"));
            }
        }
    }
}
