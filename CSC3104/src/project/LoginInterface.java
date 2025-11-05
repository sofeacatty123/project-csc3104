package project;
import javafx.animation.FadeTransition;
import javafx.animation.SequentialTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoginInterface extends Application {
	
	private Button loginButton; // Initialize the login button
	public static void main(String[] args) {
        launch(args); // This should launch the LoginInterface
    }

    // Method to connect to the database
    private Connection connectToDatabase() {
        try {
            //  database credentials
            String url = "jdbc:mysql://localhost:3306/tracker"; // database URL
            String user = "sofea123"; // database username
            String password = "KemasKot321*"; //  database password
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error", "Unable to connect to the database.");
            return null;
        }
    }
    // Method to validate user credentials
    private String validateCredentials(Connection conn, String username, String password) {
        try (PreparedStatement stmt = conn.prepareStatement(
                "SELECT role FROM users WHERE username = ? AND password = ?")) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("role"); // Return the user's role
            } else {
                showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid username or password.");
                return null; // Invalid credentials
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error", "An error occurred while validating credentials.");
            return null;
        }
    }
    // Method to open the Academic Tracker GUI for students
    private void openAcademicTrackerGUI() {
        // Close the login window using the Stage from the loginButton
        Stage currentStage = (Stage) loginButton.getScene().getWindow();
        currentStage.close(); // Close the login window

        // Launch the Academic Tracker GUI
        AcademicTrackerGUI academicTrackerGUI = new AcademicTrackerGUI();
        academicTrackerGUI.start(new Stage()); // Start the GUI with a new stage
    }


    // Method to open the Student Data GUI for lecturers
    private void openStudentData() {
        // Close the login window using the Stage from the loginButton
        Stage currentStage = (Stage) loginButton.getScene().getWindow();
        currentStage.close(); // Close the login window

        // Launch the Student Data GUI for lecturers
        StudentData studentDataGUI = new StudentData();
        studentDataGUI.start(new Stage()); // Start the GUI with a new stage
    }
    // Method to show an alert with a specific message and type
    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
 // Method to display the sign-up form
    private void openSignUpForm(Stage primaryStage) {
        // Sign-up form setup
        VBox signUpPane = new VBox(15);
        signUpPane.setPadding(new Insets(30));
        signUpPane.setAlignment(Pos.CENTER);
        signUpPane.setStyle("-fx-background-color: #FFFFFF; -fx-border-radius: 10px;");

        Label signUpLabel = new Label("Sign Up");
        signUpLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #B22222;");

        TextField nameField = new TextField();
        nameField.setPromptText("Full Name");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        ComboBox<String> roleComboBox = new ComboBox<>();
        roleComboBox.getItems().addAll("student", "lecturer");
        roleComboBox.setPromptText("Select Role");

     // Define sign-up button behavior
        Button signUpButton = new Button("Sign Up");
        signUpButton.setStyle("-fx-background-color: #003366; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
        signUpButton.setOnAction(e -> {
            // Collect the username, password, role, and name input by the user
            String username = usernameField.getText();
            String password = passwordField.getText();
            String role = roleComboBox.getValue(); // Get the selected role from the ComboBox
            String name = nameField.getText(); // Assuming you have a TextField for the name

            // Connect to the database
            Connection conn = connectToDatabase();
            if (conn != null) {
                // Call the createUser method to insert the new user into the database
                createUser(conn, username, password, role, name);
            }
        });
        

        signUpPane.getChildren().addAll(signUpLabel, nameField, usernameField, passwordField, roleComboBox, signUpButton);

        Scene signUpScene = new Scene(signUpPane, 400, 300);
        primaryStage.setTitle("Sign Up");
        primaryStage.setScene(signUpScene);
        primaryStage.show();
    }

    private Scene createLoginScene(Stage primaryStage) {
		// TODO Auto-generated method stub
		return null;
	}
 // Method to create a new user in the database
    private void createUser(Connection conn, String username, String password, String role, String name) {
        try {
            String sql = "INSERT INTO users (username, password, role, name) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, role);
            stmt.setString(4, name); // Set the name entered by the user during sign-up
            stmt.executeUpdate();
            showAlert(Alert.AlertType.INFORMATION, "Sign Up Successful", "Your account has been created.");
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error", "An error occurred while creating the user.");
        }
    }
 // Start method to display the login interface
    @Override
    public void start(Stage primaryStage) {
        // Splash Screen Images
        StackPane splashPane = new StackPane();
        splashPane.setStyle("-fx-background-color: #FFA500;");
        splashPane.setAlignment(Pos.CENTER);
        

        List<ImageView> splashImages = new ArrayList<>();
        splashImages.add(new ImageView(new Image("file:C:/Users/User/OneDrive - Universiti Putra Malaysia/Pictures/academictrack.jpg/")));
        splashImages.add(new ImageView(new Image("file:C:/Users/User/OneDrive - Universiti Putra Malaysia/Pictures/UPMOFFICIAL.png/")));
        splashImages.add(new ImageView(new Image("file:C:/Users/User/OneDrive - Universiti Putra Malaysia/Pictures/fsktm.jpg/")));
        splashImages.add(new ImageView(new Image("file:C:/Users/User/OneDrive - Universiti Putra Malaysia/Pictures/upm grad.jpg/")));
        
        
        for (ImageView image : splashImages) {
            image.setFitWidth(600);
            image.setPreserveRatio(true);
            image.setOpacity(0);
            splashPane.getChildren().add(image);
        }

        SequentialTransition splashTransition = new SequentialTransition();
        for (ImageView image : splashImages) {
            FadeTransition fadeIn = new FadeTransition(Duration.seconds(2), image);
            fadeIn.setFromValue(0);
            fadeIn.setToValue(1);

            FadeTransition fadeOut = new FadeTransition(Duration.seconds(2), image);
            fadeOut.setFromValue(1);
            fadeOut.setToValue(0);

            splashTransition.getChildren().addAll(fadeIn, fadeOut);
        }
        splashTransition.setCycleCount(SequentialTransition.INDEFINITE);
        splashTransition.play();

        
        // Login Form
        VBox loginPane = new VBox(15);
        loginPane.setPadding(new Insets(30));
        loginPane.setAlignment(Pos.CENTER);
        loginPane.setStyle("-fx-background-color: #FFFFFF; -fx-border-radius: 10px;");

     // Logo and sign-in text
        HBox logoPane = new HBox();
        logoPane.setAlignment(Pos.CENTER);
        ImageView upmLogo = new ImageView(new Image("file:C:/Users/User/OneDrive - Universiti Putra Malaysia/Pictures/upmgui.png/"));
        upmLogo.setFitHeight(50);
        upmLogo.setPreserveRatio(true);
        logoPane.getChildren().add(upmLogo);

        Label signInLabel = new Label("Sign in UPM-ID");
        signInLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #B22222;");

        TextField usernameField = new TextField();
        usernameField.setPromptText("UPM-ID Username");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        loginButton = new Button("LOGIN");  // Initialize loginButton here
        loginButton.setStyle("-fx-background-color: #003366; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
        loginButton.setOnAction(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();

            if (username.isEmpty() || password.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Invalid Input", "Please fill in all fields.");
                return;
            }

            try (Connection conn = connectToDatabase()) {
                if (conn != null) {
                    String role = validateCredentials(conn, username, password);
                    if (role != null) {
                        if ("student".equalsIgnoreCase(role)) {
                            openAcademicTrackerGUI();
                        } else if ("lecturer".equalsIgnoreCase(role)) {
                            openStudentData();
                        }
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                showAlert(Alert.AlertType.ERROR, "Unexpected Error", "An error occurred during login.");
            }
        });


     // Sign-up button behavior
        Button signUpButton = new Button("Sign Up");
        signUpButton.setStyle("-fx-background-color: #003366; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
        signUpButton.setOnAction(e -> openSignUpForm(primaryStage));
        
     // Add elements to the login pane
        loginPane.getChildren().addAll(logoPane, signInLabel, usernameField, passwordField, loginButton, signUpButton);

     // Main layout combining splash and login panes
        HBox mainLayout = new HBox(splashPane, loginPane);
        HBox.setHgrow(splashPane, Priority.ALWAYS);
        HBox.setHgrow(loginPane, Priority.ALWAYS);

        Scene scene = new Scene(mainLayout, 1000, 600);
        primaryStage.setTitle("UPM Login Interface");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}