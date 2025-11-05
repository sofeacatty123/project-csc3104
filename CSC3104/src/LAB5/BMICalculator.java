package LAB5;
//224704 	NUR SOFEA


//BMICalculator.java
public class BMICalculator {
	
	//bmi calculation
  public static double calculateBMI(double weight, double height) {
      return weight / (height * height);
  }

  //status detail
  public static String getStatus(double bmi) {
      if (bmi >= 40.0) {
          return "Obese class III";
      } else if (bmi >= 35.0) {
          return "Obese class II";
      } else if (bmi >= 30.0) {
          return "Obese class I";
      } else if (bmi >= 25.0) {
          return "Overweight";
      } else if (bmi >= 18.5) {
          return "Normal Weight";
      } else {
          return "Underweight";
      }
  }
}