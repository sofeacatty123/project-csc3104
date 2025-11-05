package project;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.chart.*;
import java.sql.*;
import javafx.scene.chart.PieChart;

public class StudentData extends Application {
	   private ObservableList<String> subjects = FXCollections.observableArrayList();
    private ObservableList<String> students = FXCollections.observableArrayList();
    private ObservableList<Double> scores = FXCollections.observableArrayList();
    private final double totalMarks = 100.0; // Assume total marks are 100

    @Override
    public void start(Stage primaryStage) {
        // Load data from database
        loadDataFromDatabase();

        // Root layout
        BorderPane root = new BorderPane();

        // Create ListView to display student names
        ListView<String> studentListView = new ListView<>(students);
        studentListView.setPrefWidth(200);

     // Create a Label for the course title as a header
        Label subjectCourse = new Label("Subject: Select a student");
        subjectCourse.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-alignment: center;");
        subjectCourse.setMaxWidth(Double.MAX_VALUE); // Center align in VBox
        Label studentNameLabel = new Label("Select a student");
        Label scoreLabel = new Label("Score prediction: ");
        Label gradeLabel = new Label("Grade: ");
        Label noteLabel = new Label("Note: ");

        // Create a Progress Bar to show performance
        ProgressBar scoreProgressBar = new ProgressBar(0);

        // Create a PieChart to show overall performance distribution
        PieChart gradePieChart = new PieChart();
        gradePieChart.setData(calculateGradeProbabilities(totalMarks));
        gradePieChart.setTitle("Student Performance Overview");

        // Refresh the PieChart when scores change
        scores.addListener((ListChangeListener<Double>) change -> {
            gradePieChart.setData(calculateGradeProbabilities(totalMarks));
        });

        studentListView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            int selectedIndex = studentListView.getSelectionModel().getSelectedIndex();
            if (selectedIndex >= 0) {
                // Extract student name and subject from the selected item
                String selectedItem = students.get(selectedIndex);
                String[] parts = selectedItem.split(" \\("); // Split by " (" to separate name and subject
                String name = parts[0];
                String subject = parts[1].replace(")", ""); // Remove the closing parenthesis

                double score = scores.get(selectedIndex);

                // Update the labels
                subjectCourse.setText("Subject: " + subject);
                studentNameLabel.setText("Student: " + name);
                scoreLabel.setText("Score: " + score);
                gradeLabel.setText("Grade: " + calculateGrade(score));
                noteLabel.setText("Note: " + generateNote(score));

                // Update the progress bar
                scoreProgressBar.setProgress(score / totalMarks);

                // Update the PieChart
                gradePieChart.setData(calculateGradeProbabilities(score));
            }
        });


        // Layout for the left section (List of students)
        VBox leftPane = new VBox(10, new Label("Select Student:"), studentListView);
        leftPane.setPrefWidth(220);

        // Layout for the center section (Student details and performance)
        VBox centerPane = new VBox(10, studentNameLabel, scoreLabel, gradeLabel, scoreProgressBar, noteLabel);

        // Layout for the right section (Charts and performance summary)
        VBox rightPane = new VBox( gradePieChart);
     // Create a VBox for the header
        VBox header = new VBox(subjectCourse);
        header.setStyle("-fx-alignment: center; -fx-padding: 10px;");

        // Add the header to the top of the BorderPane
        root.setTop(header);
        // Adding all sections to the root layout
        root.setLeft(leftPane);
        root.setCenter(centerPane);
        root.setRight(rightPane);

        // Setting up the main Scene and Stage
        Scene scene = new Scene(root, 800, 400);
        primaryStage.setTitle("Student Data Dashboard");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private String calculateGrade(double score) {
       // System.out.println("Calculating grade for score: " + score);
        if (score >= 80) {
            return "A";
        } else if (score >= 75) {
            return "A-";   
        } else if (score >= 70) {
            return "B+";
        } else if (score >= 65) {
            return "B";
        }else if (score >= 60) {
            return "B-";
        }else if (score >= 55) {
            return "C+";
        } else {
            return "below C+,not satisfied";
        }
    }
    //note for a reminder to lecturer about student status
    private String generateNote(double score) {
        if (score >= 80) {
            return "Student is excellent!";
        } else if (score >= 75) {
            return "Student is doing well.";
        } else if (score >= 65) {
            return "Student should work hard more .";
        } else if (score >= 55) {
            return "Student needs to improve.";
        } else {
            return "Student needs consultation.";
        }
    }

 // observe the probability of students data
    private ObservableList<PieChart.Data> calculateGradeProbabilities(double score) {
        double probA = 0, probAminus = 0, probBplus = 0, probB = 0, probBminus = 0, probCplus = 0;

        // Dynamically calculate probabilities based on the current score
        if (score >= 80) {
            probA = (score - 80) / 20.0; // e.g., score = 85 -> probA = 0.25
            probAminus = (100 - score) / 20.0; // e.g., score = 85 -> probAminus = 0.75
        } else if (score >= 75) {
            probAminus = (score - 75) / 10.0;
            probBplus = (85 - score) / 10.0;
        } else if (score >= 70) {
            probBplus = (score - 70) / 10.0;
            probB = (80 - score) / 10.0;
        } else if (score >= 65) {
            probB = (score - 65) / 10.0;
            probBminus = (75 - score) / 10.0;
        } else if (score >= 55) {
            probBminus = (score - 55) / 10.0;
            probCplus = (65 - score) / 10.0;
        } else {
            probCplus = 1.0; // Score below 55, full probability for C+
        }

        // Ensure no probability is zero (add a small placeholder value)
        final double MIN_PROB = 0.01; // Minimum value to ensure visibility
        return FXCollections.observableArrayList(
            new PieChart.Data("A", probA > 0 ? probA : MIN_PROB),
            new PieChart.Data("A-", probAminus > 0 ? probAminus : MIN_PROB),
            new PieChart.Data("B+", probBplus > 0 ? probBplus : MIN_PROB),
            new PieChart.Data("B", probB > 0 ? probB : MIN_PROB),
            new PieChart.Data("B-", probBminus > 0 ? probBminus : MIN_PROB),
            new PieChart.Data("C+", probCplus > 0 ? probCplus : MIN_PROB)
        );
    }


    // Load data from database
    private void loadDataFromDatabase() {
        String url = "jdbc:mysql://localhost:3306/tracker";
        String user = "sofea123";
        String password = "KemasKot321*";

        String query = "SELECT subject_name, name, total_score FROM academic_records";

        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {

            while (resultSet.next()) {
                String subject = resultSet.getString("subject_name");
                String name = resultSet.getString("name");
                double score = resultSet.getDouble("total_score");

                // Combine the student's name with the subject to make each entry unique
                students.add(name + " (" + subject + ")");
                subjects.add(subject);
                scores.add(score);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Database Error", "Unable to load data from the database.");
        }
    }
    // Show an alert in case of errors
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
