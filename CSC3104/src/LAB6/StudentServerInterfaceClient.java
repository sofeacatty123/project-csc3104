//224704 NUR SOFEA BINTI MUHALIS
package LAB6;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentServerInterfaceClient extends Application {

    // RMI reference to the StudentServerInterface
    private StudentServerInterface student;

    // UI components
    private Button btGetScore = new Button("Get Student Score");
    private TextField tfName = new TextField(); // Input for student name
    private TextField tfScore = new TextField(); // Output for student score
    private Label lblMessage = new Label(); // Message label for feedback

    @Override
    public void start(Stage primaryStage) {
        // Set up the UI layout
        GridPane gridPane = new GridPane();
        gridPane.setHgap(10); // Horizontal gap between components
        gridPane.setVgap(10); // Vertical gap between components
        gridPane.setPadding(new Insets(15)); // Add padding around the grid

        // Add components to the grid
        gridPane.add(new Label("Name:"), 0, 0); // Label for name
        gridPane.add(tfName, 1, 0); // Text field for name input

        gridPane.add(new Label("Score:"), 0, 1); // Label for score
        tfScore.setEditable(false); // Make the score field read-only
        gridPane.add(tfScore, 1, 1); // Text field for score output

        gridPane.add(btGetScore, 1, 2); // "Get Score" button
        gridPane.add(lblMessage, 0, 3, 2, 1); // Feedback label spanning two columns

        lblMessage.setTextFill(Color.RED); // Set the message text color to red

        // Create a scene and set it on the stage
        Scene scene = new Scene(gridPane, 300, 200); // Adjust the scene size
        primaryStage.setTitle("Student Score Client"); // Set the stage title
        primaryStage.setScene(scene); // Set the scene on the stage
        primaryStage.show(); // Show the stage

        initializeRMI(); // Initialize RMI
        btGetScore.setOnAction(e -> getScore()); // Set action for button click
    }

    /**
     * Retrieves and displays the score of a student whose name is entered in the text field.
     * This method invokes the `findScore` method on the RMI server.
     */
    private void getScore() {
        lblMessage.setText(""); // Clear any previous messages
        String name = tfName.getText().trim(); // Get the entered name

        if (name.isEmpty()) {
            lblMessage.setText("Please enter a student's name."); // Show error if name is empty
            return;
        }

        try {
            // Call the RMI server to find the student's score
            double score = student.findScore(name);

            // Display the result in the score text field
            if (score < 0) {
                tfScore.setText(""); // Clear the score field
                lblMessage.setText("Student not found."); // Show error message
            } else {
                tfScore.setText(String.valueOf(score)); // Display the score
                lblMessage.setText("Score retrieved successfully."); // Success message
                lblMessage.setTextFill(Color.GREEN); // Set text color to green for success
            }
        } catch (Exception ex) {
            lblMessage.setText("Error retrieving score."); // Show error message
            ex.printStackTrace(); // Print stack trace for debugging
        }
    }

    /**
     * Initializes the RMI connection and looks up the remote object.
     */
    protected void initializeRMI() {
        String host = ""; // Specify the host (use empty string for localhost)

        try {
            // Locate the RMI registry on the specified host and port
            Registry registry = LocateRegistry.getRegistry(host, 1021);

            // Look up the remote object by name
            student = (StudentServerInterface) registry.lookup("StudentServerInterfaceImpl");
            System.out.println("Server object " + student + " found.");
        } catch (Exception ex) {
            lblMessage.setText("Failed to connect to the server."); // Show error message
            ex.printStackTrace(); // Print stack trace for debugging
        }
    }

    /**
     * Main method to launch the JavaFX application.
     * Only needed for IDEs with limited JavaFX support.
     */
    public static void main(String[] args) {
        launch(args); // Launch the JavaFX application
    }
}