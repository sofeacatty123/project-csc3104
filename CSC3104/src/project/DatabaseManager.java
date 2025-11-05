package project;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class DatabaseManager {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/tracker";
    private static final String DB_USERNAME = "sofea123";
    private static final String DB_PASSWORD = "KemasKot321*";

    // Method to establish a database connection
    public Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
    }
 // Method to insert student data into the database
    public void insertStudentData(
    	    String id, String name, String subjectName, String componentMarks, double carryMark,
    	    double predictedFinalExamScore, double totalScore, String predictedGrade, String result, String suggestions
    	) {
    	 String sql = "INSERT INTO academic_records (id, name, subject_name, component_marks, carry_mark, "
                 + "predicted_final_exam_score, total_score, predicted_grade, result, suggestions) "
                 + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) "
                 + "ON DUPLICATE KEY UPDATE name = VALUES(name), component_marks = VALUES(component_marks), "
                 + "carry_mark = VALUES(carry_mark), predicted_final_exam_score = VALUES(predicted_final_exam_score), "
                 + "total_score = VALUES(total_score), predicted_grade = VALUES(predicted_grade), "
                 + "result = VALUES(result), suggestions = VALUES(suggestions)";
    	    
    	    try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
    	        pstmt.setString(1, id);
    	        pstmt.setString(2, name);
    	        pstmt.setString(3, subjectName);
    	        pstmt.setString(4, componentMarks); // Convert marks to JSON or another format if necessary
    	        pstmt.setDouble(5, carryMark);
    	        pstmt.setDouble(6, predictedFinalExamScore);
    	        pstmt.setDouble(7, totalScore);
    	        pstmt.setString(8, predictedGrade); // Predicted grade
    	        pstmt.setString(9, result); // Achieved/Not Achieved
    	        pstmt.setString(10, suggestions);
    	        pstmt.executeUpdate();
    	    } catch (SQLException e) {
    	        e.printStackTrace();
    	    }
    	}

 // Method to insert student data into a specific table
   /** public void insertStudentData(String tableName, String id, String name, String componentMarks, double carryMark,
                                  double predictedFinalExamScore, double totalScore, String grade, String suggestions) {
        String sql = "INSERT INTO " + tableName + " (id, name, component_marks, carry_mark, " +
                     "predicted_final_exam_score, total_score, grade, suggestions) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            pstmt.setString(2, name);
            pstmt.setString(3, componentMarks);
            pstmt.setDouble(4, carryMark);
            pstmt.setDouble(5, predictedFinalExamScore);
            pstmt.setDouble(6, totalScore);
            pstmt.setString(7, grade);
            pstmt.setString(8, suggestions);
            pstmt.executeUpdate();
            System.out.println("Data inserted successfully into table: " + tableName);
        } catch (SQLException e) {
            System.err.println("Error inserting data into table: " + tableName);
            e.printStackTrace();
        }
    }**/
/**
    // Method to update student data in the database
    public void updateStudentData(String id, String name, String subjectName, String componentMarks, double carryMark,
                                  double predictedFinalExamScore, double totalScore, String grade,String result, String suggestions) {
        String sql = "UPDATE academic_records SET name = ?, subject_name = ?, component_marks = ?, carry_mark = ?, "
                + "predicted_final_exam_score = ?, total_score = ?, grade = ?, suggestions = ? WHERE id = ?";

        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, subjectName);
            pstmt.setString(3, componentMarks);
            pstmt.setDouble(4, carryMark);
            pstmt.setDouble(5, predictedFinalExamScore);
            pstmt.setDouble(6, totalScore);
            pstmt.setString(7, grade);
            pstmt.setString(8, suggestions);
            pstmt.setString(9, id); // Use ID to update the specific record
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

/**
    // Method to retrieve all records from a specific table
    public void getAllRecords(String tableName) {
    	String sql = "SELECT * FROM academic_records WHERE subject_name = ?";

        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql); ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                System.out.println("ID: " + rs.getString("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Component Marks: " + rs.getString("component_marks"));
                System.out.println("Carry Mark: " + rs.getDouble("carry_mark"));
                System.out.println("Predicted Final Exam Score: " + rs.getDouble("predicted_final_exam_score"));
                System.out.println("Total Score: " + rs.getDouble("total_score"));
                System.out.println("Grade: " + rs.getString("grade"));
                System.out.println("Suggestions: " + rs.getString("suggestions"));
                System.out.println("-------------------");
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving data from table: " + tableName);
            e.printStackTrace();
        }
    }

    /**
     * // Method to retrieve a specific record by ID from a specific table
    public void getRecordById(String tableName, String id) {
    	String sql = "SELECT * FROM academic_records WHERE subject_name = ?";

        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println("ID: " + rs.getString("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Component Marks: " + rs.getString("component_marks"));
                System.out.println("Carry Mark: " + rs.getDouble("carry_mark"));
                System.out.println("Predicted Final Exam Score: " + rs.getDouble("predicted_final_exam_score"));
                System.out.println("Total Score: " + rs.getDouble("total_score"));
                System.out.println("Grade: " + rs.getString("grade"));
                System.out.println("Suggestions: " + rs.getString("suggestions"));
            } else {
                System.out.println("No record found with ID: " + id + " in table: " + tableName);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving record from table: " + tableName);
            e.printStackTrace();
        }
    }
	**/
    

}

