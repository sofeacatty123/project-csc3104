//224704 NUR SOFEA BINTI MUHALIS
package LAB6;
import java.rmi.*;

public interface StudentServerInterface extends Remote {
    /** Remote method to find a student's score */
  
	 /**
     * Finds the score of a student based on their name.
     *
     * @param name the name of the student
     * @return the score of the student as a double
     * @throws RemoteException if a remote communication error occurs
     */
	double findScore(String name) throws RemoteException;


    /**
     * Retrieves a formatted statement about a student's score.
     *
     * @param studentName the name of the student
     * @return a string containing the formatted score statement
     * @throws RemoteException if a remote communication error occurs
     */
	String getScoreStatement(String studentName)throws RemoteException;
	//**
	 
    
}
