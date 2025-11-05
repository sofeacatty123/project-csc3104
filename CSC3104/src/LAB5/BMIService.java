package LAB5;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface BMIService extends Remote {
    double calculateBMI(double weight, double height) throws RemoteException;
    String getStatus(double bmi) throws RemoteException;
}
