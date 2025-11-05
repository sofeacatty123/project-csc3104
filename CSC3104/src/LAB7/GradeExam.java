//224704 nur sofea
package LAB7;

import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

public class GradeExam {
    /** Main method */
    public static void main(String[] args) {
        // Check for locale argument
        Locale locale = args.length > 0 ? new Locale(args[0]) : Locale.getDefault();
        ResourceBundle messages;

        try {
        	//change the messages based on desired language
            messages = ResourceBundle.getBundle("resources.Messages", locale);
        } catch (MissingResourceException e) {
            System.out.println("Locale not supported. Defaulting to English.");
            messages = ResourceBundle.getBundle("Messages", Locale.ENGLISH);
        }

        if (args.length == 0) {
            System.out.println(messages.getString("error_message"));
        }

        // Students' answers to the questions
        char[][] answers = {
            {'A', 'B', 'A', 'C', 'C', 'D', 'E', 'E', 'A', 'D'},
            {'D', 'B', 'A', 'B', 'C', 'A', 'E', 'E', 'A', 'D'},
            {'E', 'D', 'D', 'A', 'C', 'B', 'E', 'E', 'A', 'D'},
            {'C', 'B', 'A', 'E', 'D', 'C', 'E', 'E', 'A', 'D'},
            {'A', 'B', 'D', 'C', 'C', 'D', 'E', 'E', 'A', 'D'},
            {'B', 'B', 'E', 'C', 'C', 'D', 'E', 'E', 'A', 'D'},
            {'B', 'B', 'A', 'C', 'C', 'D', 'E', 'E', 'A', 'D'},
            {'E', 'B', 'E', 'C', 'C', 'D', 'E', 'E', 'A', 'D'}
        };

        // Key to the questions
        char[] keys = {'D', 'B', 'D', 'C', 'C', 'D', 'A', 'E', 'A', 'D'};

        // Grade all answers
        for (int i = 0; i < answers.length; i++) {
            // Grade one student
            int correctCount = 0;
            for (int j = 0; j < answers[i].length; j++) {
                if (answers[i][j] == keys[j])
                    correctCount++;
            }

            System.out.println(messages.getString("student") + " " + i + 
                messages.getString("correct_count") + " " + correctCount);
        }
    }
}
