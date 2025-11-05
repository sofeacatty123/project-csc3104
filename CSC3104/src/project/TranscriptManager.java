package project;


import java.util.Map;

public class TranscriptManager {

    public String generateTranscript(String id, String name, String subjectName, 
                                     Map<String, Double> components, 
                                     Map<String, Double> marksObtained, 
                                     double carryMark, double predictedFinalExamScore, 
                                     double totalScore, double targetGrade, 
                                     String grade, String suggestions) {
        
        StringBuilder transcript = new StringBuilder();
        
        // Transcript Header with ID and Name
        transcript.append(String.format("ID: %s\nName: %s\n\n", id, name));
        transcript.append("Subject: ").append(subjectName).append("\n");
        transcript.append(String.format("%-20s %10s\n", "Component", "Marks (%)"));
        transcript.append("-----------------------------------\n");

        // Add entered marks to transcript
        for (String component : components.keySet()) {
            double obtainedMark = marksObtained.getOrDefault(component, 0.0);
            transcript.append(String.format("%-20s %10.2f\n", component, obtainedMark));
        }

        transcript.append("\n");
        transcript.append(String.format("Carry Mark: %.2f/70\n", carryMark));
        transcript.append(String.format("Final Exam: %.2f/30\n", predictedFinalExamScore));
        transcript.append(String.format("Total: %.2f/100\n", totalScore));

        // Append result status
        if (totalScore >= targetGrade) {
            transcript.append(String.format("Result: Congratulations! You achieved grade %s.\n", grade));
        } else {
            transcript.append(String.format("Result: You need %.2f more marks to achieve grade %s.\n", 
                                              targetGrade - totalScore, grade));
            transcript.append(suggestions);
        }

        return transcript.toString();
    }
}
