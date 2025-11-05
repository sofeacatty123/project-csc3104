package LAB5;

import java.rmi.Remote;
import java.rmi.RemoteException;


//define a server object interface
//serves as the contact between the server and its clients
public interface BMICalculatorInterface extends Remote {
	//return the result with bmi
    double calculateBMI(double weight, double height) throws RemoteException;
    String getStatus(double bmi) throws RemoteException;
}