package LAB8;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class q1VERSION2 {

    @Test
    void testNormalWeight() {
        // Test for a person with normal weight
        double bmi = calculateBMI(55, 1.65);
        System.out.println("BMI calculated for Normal Weight: " + bmi); // Debug statement
        assertEquals(20.20, bmi, 0.01, "BMI should be 20.20 for normal weight");

        String classification = classifyBMI(bmi);
        System.out.println("Classification for Normal Weight: " + classification); // Debug statement
        assertEquals("Normal Weight", classification, "Classification should be 'Normal Weight'");
    }

    @Test
    void testOverweight() {
        // Test for a person who is overweight
        double bmi = calculateBMI(80, 1.75);
        System.out.println("BMI calculated for Overweight: " + bmi); // Debug statement
        assertEquals(26.12, bmi, 0.01, "BMI should be 26.12 for overweight");

        String classification = classifyBMI(bmi);
        System.out.println("Classification for Overweight: " + classification); // Debug statement
        assertEquals("Overweight", classification, "Classification should be 'Overweight'");
    }

    @Test
    void testUnderweight() {
        // Test for a person who is underweight
        double bmi = calculateBMI(45, 1.50);
        System.out.println("BMI calculated for Underweight: " + bmi); // Debug statement
        assertEquals(20.00, bmi, 0.01, "BMI should be 20.00 for underweight");

        String classification = classifyBMI(bmi);
        System.out.println("Classification for Underweight: " + classification); // Debug statement
        assertEquals("Normal Weight", classification, "Classification should be 'Normal Weight'");
    }

    @Test
    void testObeseClassII() {
        // Test for a person who is obese class II
        double bmi = calculateBMI(100, 1.60);
        System.out.println("BMI calculated for Obese Class II: " + bmi); // Debug statement
        assertEquals(39.06, bmi, 0.01, "BMI should be 39.06 for Obese class II");

        String classification = classifyBMI(bmi);
        System.out.println("Classification for Obese Class II: " + classification); // Debug statement
        assertEquals("Obese class II", classification, "Classification should be 'Obese class II'");
    }

    @Test
    void testObeseClassIII() {
        // Test for a person who is obese class III
        double bmi = calculateBMI(120, 1.50);
        System.out.println("BMI calculated for Obese Class III: " + bmi); // Debug statement
        assertEquals(53.33, bmi, 0.01, "BMI should be 53.33 for Obese class III");

        String classification = classifyBMI(bmi);
        System.out.println("Classification for Obese Class III: " + classification); // Debug statement
        assertEquals("Obese class III", classification, "Classification should be 'Obese class III'");
    }

    // Method to calculate BMI
    private double calculateBMI(double weight, double height) {
        return weight / (height * height);
    }

    // Method to classify BMI
    private String classifyBMI(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 24.9) {
            return "Normal Weight";
        } else if (bmi < 29.9) {
            return "Overweight";
        } else if (bmi < 34.9) {
            return "Obese class I";
        } else if (bmi < 39.9) {
            return "Obese class II";
        } else {
            return "Obese class III";
        }
    }
}
