
class Main {

	public static void main(String[] args) {
    	(new Main()).init();
	}

	void init(){
  
   

  }

 

public static double gpa(double gpa){
    if (gpa > 90){
      return gpa * 1.1;
    } else{
      return gpa;
    }
	}
 
// chlge 2

public static boolean isGraduating(String gradeLevel, int credits) {
    if (gradeLevel.equals("Senior") && credits >= 44) {
        return true;
    } else {
        return false;
    }
}

// chlge 3

public static String BMI(double weight, double height) {
    double bmi = (weight * 703) / (height * height);

    if (bmi <= 18.4) {
        return "Underweight";
    } else if (bmi <= 24.9) {
        return "Normal";
    } else if (bmi <= 39.9) {
        return "Overweight";
    } else {
        return "Obese";
    }
}
 
// chlge 4

public static double shippingCost(double weight) {
    if (weight <= 10) {
        return 0.00;
    } else if (weight <= 15) {
        return 5.00;
    } else if (weight <= 25) {
        return 10.00;
    } else {
        return 10.00 + ((weight - 25) * 0.02);
    }
}

// chlge 5

public static boolean blueOrViolet(double frequency) {
    if ((frequency >= 600 && frequency <= 670) ||
        (frequency >= 700 && frequency <= 750)) {
        return true;
    } else {
        return false;
    }
}

}