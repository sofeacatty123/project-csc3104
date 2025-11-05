package LAB5;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.Date;
import java.util.HashMap;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextInputControl;
import javafx.stage.Stage;

public class BMIServerRMI extends Application implements BMICalculatorInterface {

//	private TextArea ta; // Declare TextArea as an instance variable

	//stores score in a map indexed by name
	//private HashMap<String,Double> scores =new HashMap<>();
	@Override
    public double calculateBMI(double weight, double height) throws RemoteException {
        return BMICalculator.calculateBMI(weight, height);
    }

    @Override
    public String getStatus(double bmi) throws RemoteException {
        return BMICalculator.getStatus(bmi);
    }
/**
    // Adds a BMI for a client
    public synchronized void addBMI(String name, double bmi) throws RemoteException {
        scores.put(name, bmi);
        updateScoresDisplay(); // Update the display after adding a BMI
    }

    // Retrieves a BMI for a client
    public synchronized Double getBMI(String name) throws RemoteException {
        return scores.get(name);
    }

    // Removes a BMI for a client (optional)
    public synchronized void removeBMI(String name) throws RemoteException {
        scores.remove(name);
        updateScoresDisplay(); // Update the display after removing a BMI
    }
    
 // Updates the TextArea with the stored scores
    private synchronized void updateScoresDisplay() {
        Platform.runLater(() -> {
            StringBuilder scoreText = new StringBuilder("Stored Client BMI:\n");
            for (String name : scores.keySet()) {
                scoreText.append(name).append(": ").append(scores.get(name)).append("\n");
            }
            ta.setText(scoreText.toString()); // Update the TextArea with the scores
        });
    } **/
    
    @Override
    public void start(Stage primaryStage) {
        TextArea ta = new TextArea();
        Scene scene = new Scene(new ScrollPane(ta), 450, 200);
        primaryStage.setTitle("Server");
        primaryStage.setScene(scene);
        primaryStage.show();

        new Thread(() -> {
            try {
            	//3 to create a server object from server implementation class
                // Create registry on port 1099
                Registry registry = LocateRegistry.createRegistry(1099);

                // Export this object
                //manually calling UnicastRemoteObject.exportObject which works same as extends UnicastRemoteObject
                BMICalculatorInterface stub = (BMICalculatorInterface) UnicastRemoteObject.exportObject(this, 0);

                // Bind the remote object's stub in the registry
                registry.bind("BMICalculatorService", stub);

                Platform.runLater(() -> ta.appendText("Server started at " + new Date() + '\n'));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}