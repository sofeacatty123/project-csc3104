//224704 NUR SOFEA BINTI MUHALIS
package LAB6;

//BMIClient.java
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.*;
import java.net.Socket;

public class BMIClient extends Application {

    @Override
    public void start(Stage primaryStage) {
        // UI components
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your name");

        TextField weightField = new TextField();
        weightField.setPromptText("Enter your weight (kg)");

        TextField heightField = new TextField();
        heightField.setPromptText("Enter your height (m)");

        TextField ageField = new TextField();
        ageField.setPromptText("Enter your age");

        Button calculateButton = new Button("Calculate BMI");
        TextArea resultArea = new TextArea();
        resultArea.setEditable(false);

        // Layout setup
        VBox layout = new VBox(10, nameField, ageField, weightField, heightField, calculateButton, resultArea);
        Scene scene = new Scene(layout, 400, 300);

        primaryStage.setTitle("BMI Client");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Button action
        calculateButton.setOnAction(e -> {
            String name = nameField.getText();
            String ageText = ageField.getText();
            String weightText = weightField.getText();
            String heightText = heightField.getText();

            if (name.isEmpty() || ageText.isEmpty() || weightText.isEmpty() || heightText.isEmpty()) {
                resultArea.appendText("Please fill in all fields.\n");
                return;
            }

            try {
                int age = Integer.parseInt(ageText);
                double weight = Double.parseDouble(weightText);
                double height = Double.parseDouble(heightText);

                if (height <= 0) {
                    resultArea.appendText("Height must be greater than zero.\n");
                    return;
                }

                sendToServer(name, age, weight, height, resultArea);
            } catch (NumberFormatException ex) {
                resultArea.appendText("Invalid input for age, weight, or height.\n");
            }
        });
    }

    private void sendToServer(String name, int age, double weight, double height, TextArea resultArea) {
        new Thread(() -> {
            try (Socket socket = new Socket("localhost", 8056);
                 DataOutputStream outputToServer = new DataOutputStream(socket.getOutputStream());
                 DataInputStream inputFromServer = new DataInputStream(socket.getInputStream())) {

                // Send data to server
                outputToServer.writeUTF(name);
                outputToServer.writeInt(age);
                outputToServer.writeDouble(weight);
                outputToServer.writeDouble(height);

                // Receive response from server
                double bmi = inputFromServer.readDouble();
                String status = inputFromServer.readUTF();

                Platform.runLater(() -> {
                    resultArea.appendText("Name: " + name + "\n");
                    resultArea.appendText("Age: " + age + "\n");
                    resultArea.appendText("Weight: " + weight + " kg\n");
                    resultArea.appendText("Height: " + height + " m\n");
                    resultArea.appendText("BMI: " + String.format("%.2f", bmi) + "\n");
                    resultArea.appendText("Status: " + status + "\n\n");
                });

            } catch (IOException e) {
                Platform.runLater(() -> resultArea.appendText("Error connecting to server: " + e.getMessage() + "\n"));
            }
        }).start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
