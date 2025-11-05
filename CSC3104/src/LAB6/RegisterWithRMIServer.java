//224704 NUR SOFEA BINTI MUHALIS
package LAB6;

import java.rmi.registry.*;

public class RegisterWithRMIServer {
    public static void main(String[] args) {
        try {
            // Create an instance of the RMI server
            StudentServerInterface obj = new StudentServerInterfaceImpl();

            // Register the server object with the RMI registry
            Registry registry = LocateRegistry.createRegistry(1021); // Use default RMI port
            registry.rebind("StudentServerInterfaceImpl", obj);

            System.out.println("Student server registered.");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}