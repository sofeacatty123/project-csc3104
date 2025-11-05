package project;
//package ProjectCsc3104;

//package projectCSC3104;


import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.HashMap;
import java.util.Map;
import javafx.scene.image.Image;

public class AcademicTrackerGUI extends Application {

    private TextField idInput = new TextField();
    private TextField nameInput = new TextField();
    private final Map<String, Map<String, Double>> subjectWeightings = new HashMap<>();
    private final Map<String, Double> marksObtained = new HashMap<>();
    private final String[] GradeScore = {"A", "A-", "B+", "B", "B-", "C+"};
    private final double[] GradeThresholds = {80, 75, 65, 60, 55, 55};
    private ComboBox<String> cbo = new ComboBox<>();
    private TextField finalExamInput = new TextField();
    private BorderPane pane = new BorderPane();

    private void clearInputs() {
        idInput.clear();
        nameInput.clear();
        cbo.setValue(GradeScore[0]);
        finalExamInput.clear();
        marksObtained.clear();
        VBox contentArea = (VBox) pane.getCenter();
        if (contentArea != null) {
            contentArea.getChildren().clear();
        }
    }

    @Override
    public void start(Stage primaryStage) {
        initializeSubjectWeightings();

        
        Image backgroundImage = new Image("file:C:/Users/User/OneDrive - Universiti Putra Malaysia/Pictures/academicgui.jpg/");
        BackgroundImage background = new BackgroundImage(
            backgroundImage, 
            BackgroundRepeat.NO_REPEAT, 
            BackgroundRepeat.NO_REPEAT,
            BackgroundPosition.DEFAULT, 
            new BackgroundSize(900, 670, false, false, true, true)
        );
        pane.setBackground(new Background(background));


        // ComboBox Setup
        cbo.setPrefWidth(200);
        ObservableList<String> items = FXCollections.observableArrayList(GradeScore);
        cbo.getItems().addAll(items);
        cbo.setValue(GradeScore[0]);

        // Create Main Layout
        VBox mainLayout = new VBox(20);
        mainLayout.setPadding(new Insets(20));
        mainLayout.setAlignment(Pos.TOP_CENTER);

     // Title Label
        Label titleLabel = new Label("Academic Tracker");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #333; -fx-alignment: center; -fx-background-color: #FFB6C1;  -fx-padding: 5px 10px; -fx-border-radius: 5px;");
        titleLabel.setMaxWidth(Double.MAX_VALUE);
        //titleLabel.setAlignment(Pos.CENTER);
        mainLayout.getChildren().add(titleLabel);

      
        GridPane inputGrid = new GridPane();
        inputGrid.setHgap(10);
        inputGrid.setVgap(15);
        inputGrid.setPadding(new Insets(10));

        // Apply green background style to labels for ID, Name, Grade, and Final Exam
        Label idLabel = new Label("ID:");
        idLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-background-color: #4CAF50; -fx-text-fill: white; -fx-padding: 5px 10px; -fx-border-radius: 5px;");
        inputGrid.add(idLabel, 0, 0);
        inputGrid.add(idInput, 1, 0);

        Label nameLabel = new Label("Name:");
        nameLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-background-color: #4CAF50; -fx-text-fill: white; -fx-padding: 5px 10px; -fx-border-radius: 5px;");
        inputGrid.add(nameLabel, 0, 1);
        inputGrid.add(nameInput, 1, 1);

        Label gradeLabel = new Label("Select a Grade:");
        gradeLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-background-color: #4CAF50; -fx-text-fill: white; -fx-padding: 5px 10px; -fx-border-radius: 5px;");
        inputGrid.add(gradeLabel, 0, 2);
        inputGrid.add(cbo, 1, 2);

        Label finalExamLabel = new Label("Final Exam (/30):");
        finalExamLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-background-color: #4CAF50; -fx-text-fill: white; -fx-padding: 5px 10px; -fx-border-radius: 5px;");
        inputGrid.add(finalExamLabel, 0, 3);
        inputGrid.add(finalExamInput, 1, 3);

        Button clearButton = createButton("Clear");
        clearButton.setOnAction(e -> clearInputs());
        inputGrid.add(clearButton, 1, 4);


        // Subject Buttons Section
        VBox subjectButtons = new VBox(15);
        subjectButtons.setPadding(new Insets(10));
        subjectButtons.setAlignment(Pos.CENTER);

        Button csc3300Button = createButton("CSC 3300");
        Button csc3400Button = createButton("CSC 3400");
        Button csc3202Button = createButton("CSC 3202");
        Button csc3104Button = createButton("CSC 3104");
        Button cnsxxxButton = createButton("CNS XXX");

        subjectButtons.getChildren().addAll(csc3300Button, csc3400Button, csc3202Button, csc3104Button, cnsxxxButton);

        // Content Area for Dynamic Inputs
        VBox contentArea = new VBox(10);
        contentArea.setPadding(new Insets(10));
        pane.setCenter(contentArea);

        // Action Listeners for Subject Buttons
        csc3300Button.setOnAction(e -> displaySubjectInput("CSC 3300", contentArea));
        csc3400Button.setOnAction(e -> displaySubjectInput("CSC 3400", contentArea));
        csc3202Button.setOnAction(e -> displaySubjectInput("CSC 3202", contentArea));
        csc3104Button.setOnAction(e -> displaySubjectInput("CSC 3104", contentArea));
        cnsxxxButton.setOnAction(e -> displaySubjectInput("CNS XXX", contentArea));

        // Add Sections to Main Layout
        mainLayout.getChildren().addAll(inputGrid, new Label("Subjects") {{
            setStyle("-fx-font-weight: bold; -fx-font-size: 16px; color: #FF6347; -fx-background-color: #FFB6C1; -fx-padding: 5px 10px;");
        }}, subjectButtons);

        pane.setLeft(mainLayout);

        Scene scene = new Scene(pane, 900, 670);
        primaryStage.setTitle("Academic Tracker");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void initializeSubjectWeightings() {
        subjectWeightings.put("CSC 3300", Map.of("Test1", 15.0, "Test2", 15.0, "Quizzes", 10.0, "Lab", 20.0, "Assignment", 10.0));
        subjectWeightings.put("CSC 3400", Map.of("Test1", 10.0, "Test2", 10.0, "Lab", 30.0, "Assignment", 20.0));
        subjectWeightings.put("CSC 3202", Map.of("Test1", 20.0, "Quizzes", 15.0, "Assignment", 25.0));
        subjectWeightings.put("CSC 3104", Map.of("Test", 20.0, "Project", 20.0, "Lab", 30.0));
        subjectWeightings.put("CNS XXX", Map.of("Test1", 20.0, "Lab", 30.0, "Project", 20.0));
    }
    
    

    private Button createButton(String text) {
        Button button = new Button(text);
        button.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px; -fx-border-radius: 5px; -fx-padding: 8px 16px;");  // Adjusted padding for smaller size
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: #45a049; -fx-text-fill: white; -fx-font-size: 14px; -fx-border-radius: 5px;"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px; -fx-border-radius: 5px;"));
        return button;
    }


    private void displaySubjectInput(String subjectName, VBox contentArea) {
        contentArea.getChildren().clear();
        Map<String, Double> components = subjectWeightings.get(subjectName);
        
       

            // Header label
            Label headerLabel = new Label("Enter marks for " + subjectName + ":");
            //headerLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 18px; color: #FF6347;");
            headerLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 16px; color: #FF6347; -fx-background-color: #FFB6C1; -fx-padding: 5px 10px;");
            contentArea.getChildren().add(headerLabel);

            // Loop through components (like Test1, Test2, etc.)
            for (String component : components.keySet()) {
                HBox inputRow = new HBox(10);

                // Create a label for each component (Test1, Test2, etc.) and make it bold
                Label componentLabel = new Label(component + " (" + components.get(component) + "%):");
                componentLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-background-color: #4CAF50; -fx-text-fill: white; -fx-padding: 5px 10px; -fx-border-radius: 5px;");


                // Create text field for entering marks
                TextField componentInput = new TextField();
                componentInput.setStyle("-fx-font-size: 14px; -fx-text-fill: #333; -fx-background-color: #f4f4f4; -fx-border-radius: 5px; -fx-padding: 10px;");

                // Add the label and text field to the row
                inputRow.getChildren().addAll(componentLabel, componentInput);

                // Add the row to the content area
                contentArea.getChildren().add(inputRow);

                // Listener for text input (marks entered by user)
                componentInput.textProperty().addListener((observable, oldValue, newValue) -> {
                    try {
                        double mark = Double.parseDouble(newValue);
                        marksObtained.put(component, mark);
                    } catch (NumberFormatException ex) {
                        marksObtained.remove(component);
                    }
                });
            }

            Button calculateButton = createButton("Calculate");
            calculateButton.setOnAction(e -> calculateResult(subjectName)); // On click, calculate the result
            contentArea.getChildren().add(calculateButton);
        }







    private void calculateResult(String subjectName) {
        Map<String, Double> components = subjectWeightings.get(subjectName);
        double carryMark = 0.0;
        StringBuilder suggestions = new StringBuilder("Suggestions:\n");

        for (String component : components.keySet()) {
            if (marksObtained.containsKey(component)) {
                carryMark += marksObtained.get(component);
            } else {
                double maxMark = components.get(component);
                suggestions.append(String.format("- You can still score up to %.2f marks in %s.\n", maxMark, component));
            }
        }

        int selectedIndex = cbo.getSelectionModel().getSelectedIndex();
        double targetGrade = GradeThresholds[selectedIndex];

        double predictedFinalExamScore;
        try {
            predictedFinalExamScore = Double.parseDouble(finalExamInput.getText());
        } catch (NumberFormatException e) {
            showResultInNewWindow("Error", "Please enter a valid final exam prediction (0-30).");
            return;
        }

        String id = idInput.getText().trim();
        String name = nameInput.getText().trim();
        if (id.isEmpty() || name.isEmpty()) {
            showResultInNewWindow("Error", "Please enter your ID number and name.");
            return;
        }

        double totalScore = carryMark + predictedFinalExamScore;
        String result = totalScore >= targetGrade ? "Achieved" : "Not Achieved";

        TranscriptManager transcriptManager = new TranscriptManager();
        String transcript = transcriptManager.generateTranscript(
            id, name, subjectName, components, marksObtained, carryMark, 
            predictedFinalExamScore, totalScore, targetGrade, cbo.getValue(), suggestions.toString()
        );

        DatabaseManager dbManager = new DatabaseManager();
        String componentMarks = marksObtained.toString();
        dbManager.insertStudentData(
            id, name, subjectName, componentMarks, carryMark, 
            predictedFinalExamScore, totalScore, cbo.getValue(), result, suggestions.toString()
        );

        showResultInNewWindow("Academic Tracker Result", transcript);
    }

    private void showResultInNewWindow(String title, String content) {
        Stage resultStage = new Stage();
        resultStage.setTitle(title);

        VBox resultLayout = new VBox(10);
        resultLayout.setPadding(new Insets(20));

        Label resultLabel = new Label("Result:");
        resultLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14;");
        TextArea resultTextArea = new TextArea(content);
        resultTextArea.setEditable(false);
        resultTextArea.setPrefWidth(400);
        resultTextArea.setPrefHeight(250);

        Button closeButton = new Button("Close");
        closeButton.setOnAction(e -> resultStage.close());

        resultLayout.getChildren().addAll(resultLabel, resultTextArea, closeButton);

        Scene resultScene = new Scene(resultLayout, 450, 300);
        resultStage.setScene(resultScene);
        resultStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}



