package chapter02;

import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your weight in kilograms: ");
        double weight = scanner.nextDouble();

        System.out.print("\nEnter your height in centimeters: ");
        double height = scanner.nextDouble();
        height = (height / Math.pow(10,2));

        double bmi = weight / (Math.pow(height,2));

        System.out.println("Your BMI: " + bmi);

        if(bmi < 18.5){
            System.out.println("Underweight");
        }
        else if(bmi >= 18.5 && bmi < 25){
            System.out.println("Normal");
        }
        else if(bmi >= 25 && bmi < 30){
            System.out.println("Overweight");
        }
        else{
            System.out.println("Obese");
        }
    }
}
