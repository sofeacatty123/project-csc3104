package LAB5;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class BMIClientRMI extends Application {

    private BMICalculatorInterface bmiService;
    private TextArea ta;
    private GridPane pane; // Make pane an instance variable
    private Button calculateBt; // Make calculateBt an instance variable
    private TextField nameField;
    private TextField weightField;
    private TextField heightField;


    @Override
    public void start(Stage primaryStage) {
        //Create Label and TextField for user input
        Label nameLabel = new Label("Name:");
        nameField = new TextField();

        Label weightLabel = new Label("Weight (kg):");
        weightField = new TextField();

        Label heightLabel = new Label("Height (m):");
        heightField = new TextField();

        //TextArea for BMI result
        ta = new TextArea();

        //Create a button to calculate BMI
        calculateBt = new Button("Calculate");

        //Create a pane and set its properties
        pane = new GridPane(); // Initialize pane here
        pane.setAlignment(Pos.CENTER);
        pane.setPadding(new Insets(11.5, 12.5, 13.5, 14.5));
        pane.setHgap(5.5);
        pane.setVgap(5.5);

        pane.add(nameLabel, 0, 0);
        pane.add(nameField, 1, 0);
        pane.add(weightLabel, 0, 1);
        pane.add(weightField, 1, 1);
        pane.add(heightLabel, 0, 2);
        pane.add(heightField, 1, 2);
        pane.add(calculateBt, 1, 3);
        GridPane.setHalignment(calculateBt, HPos.RIGHT);
        pane.add(ta, 1, 4);
        //Create scene and place in stage
        Scene scene = new Scene(pane);
        //Set the stage title
        primaryStage.setTitle("Client: BMI Calculator");
        //Place the scene in the stage
        primaryStage.setScene(scene);
        //Display the stage
        primaryStage.show();

        calculateBt.setOnAction(e -> { // Now calculateBt and pane are accessible
            try {
                ta.clear();
                String name = nameField.getText();
                double weight = Double.parseDouble(weightField.getText().trim());
                double height = Double.parseDouble(heightField.getText().trim());

                if (weight < 0 || height < 0) {
                    throw new NumberFormatException("INVALID NEGATIVE VALUE (WEIGHT/HEIGHT)!!");
                }

                double bmi = bmiService.calculateBMI(weight, height);
                String status = bmiService.getStatus(bmi);

                ta.appendText("Name: " + name + "\n");
                ta.appendText("Weight: " + weight + "\n");
                ta.appendText("Height: " + height + "\n");
                ta.appendText("BMI received from the server is " + String.format("%.2f", bmi) + '\n');
                ta.appendText("Status received from the server is " + status + '\n');

            } catch (Exception ex) {
                ta.clear();
                if (ex.getMessage().contains("For input string")) {
                    ta.appendText("ENTER NUMERIC VALUES (WEIGHT/HEIGHT)!!");
                } else if (ex instanceof NumberFormatException) {
                    ta.appendText(ex.getMessage());
                } else {
                    ta.appendText("Error: " + ex.toString());
                    ex.printStackTrace();
                }
            }
        });

        try {
        	//to develop a client that locate a remote object and invokes its methods
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            bmiService = (BMICalculatorInterface) registry.lookup("BMICalculatorService");
        } catch (Exception e) {
            ta.appendText("Error connecting to server: " + e.toString());
            e.printStackTrace();
        }

        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}