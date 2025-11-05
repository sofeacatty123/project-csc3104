
package LAB5;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class BMIClient extends Application{
	// IO streams
	DataOutputStream toServer = null;
	DataInputStream fromServer = null;
	  
	//Override the start method in the Application class
	@Override
	public void start(Stage primaryStage) {
		//Create Label and TextField for user input
		Label nameLabel = new Label("Name:");
		TextField nameField = new TextField();
		
		Label weightLabel = new Label("Weight (kg):");
		TextField weightField = new TextField();
		
		Label heightLabel = new Label("Height (m):");
		TextField heightField = new TextField();
		
		//TextArea for BMI result
		TextArea ta = new TextArea();
		
		//Create a button to calculate BMI
		Button calculateBt = new Button("Calculate");
		
		//Create a pane and set its properties
				GridPane pane = new GridPane();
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
			
		
		//Set button action
		calculateBt.setOnAction(e -> {
			try {
				// Clear the text area before displaying new results
		        ta.clear();
		        
		        // Get the name, weight, height from the text field
				String name = nameField.getText();
		        double weight = Double.parseDouble(weightField.getText().trim());
		        double height = Double.parseDouble(heightField.getText().trim());
		        
		        //Handle negative value of weight / height
				if(weight < 0 || height < 0) {
					throw new NumberFormatException("INVALID NEGATIVE VALUE (WEIGHT/HEIGHT)!!");
				}
				
		        // Send the name, weight, height to the server
		        toServer.writeUTF(name);
		        toServer.writeDouble(weight);
		        toServer.writeDouble(height);
		        toServer.flush();
		  
		        // Get area and status from the server
		        double bmi = fromServer.readDouble();
		        String status = fromServer.readUTF();
		        
		        // Display to the text area
		        ta.appendText("Name: " + name + "\n");
		        ta.appendText("Weight: " + weight + "\n");
		        ta.appendText("Height: " + height + "\n");
		        ta.appendText("BMI received from the server is "
		          + String.format("%.2f", bmi) + '\n');
		        ta.appendText("Status received from the server is "
				          + status + '\n');
		      }
		      catch (IOException ex) {
		        System.err.println(ex);
		      }
			  catch(NumberFormatException ex) {  
				// Clear the text area for errors
			    ta.clear();
				//Determine the output for Exception Handling
				if(ex.getMessage().contains("For input string")) {
					ta.appendText("ENTER NUMERIC VALUES (WEIGHT/HEIGHT)!!");
				}
				else {
					//display "INVALID NEGATIVE VALUE!"
		            ta.appendText(ex.getMessage());
				}
			  }
		    });
		
		try {
		      // Create a socket to connect to the server
		      Socket socket = new Socket("localhost", 8000);
		      // Socket socket = new Socket("130.254.204.36", 8000);
		      // Socket socket = new Socket("drake.Armstrong.edu", 8000);

		      // Create an input stream to receive data from the server
		      fromServer = new DataInputStream(socket.getInputStream());

		      // Create an output stream to send data to the server
		      toServer = new DataOutputStream(socket.getOutputStream());
		    }
		    catch (IOException ex) {
		      ta.appendText(ex.toString() + '\n');
		    }
	}
	
	//The main method is only needed for the IDE with limited JavaFX support. Not needed for running from the command line.
	public static void main(String[] args) {
		launch(args);

	}

}