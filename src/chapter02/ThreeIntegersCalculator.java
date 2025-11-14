package chapter02;

import java.util.Scanner;

public class ThreeIntegersCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        double avg = 1;
        int product = 1;
        int max;
        int min;

        System.out.print("Enter first integer: ");
        int num1 = scanner.nextInt();

        System.out.print("\n" + "Enter second integer: ");
        int num2 = scanner.nextInt();

        System.out.print("\n" + "Enter third integer: ");
        int num3 = scanner.nextInt();

        System.out.println();

        sum = num1 + num2 + num3;
        avg = (sum) / 3;
        product = num1 * num2 * num3;

        System.out.print("Sum: " + sum);
        System.out.print("\n" + "Average: " + avg);
        System.out.print("\n" + "Product: " + product + "\n");

        if(num1 > num2 && num1 > num3){
            max = num1;
        } else if(num2 > num1 && num2 > num3) {
            max = num2;
        }
        else{
            max = num3;
        }
        System.out.print("Max: " + max);

        if(num1 < num2 && num1 < num3){
            min = num1;
        }
        else if(num2 < num1 && num2 < num3){
            min = num2;
        }
        else {
            min = num3;
        }
        System.out.print("\n" + "Min: " + min);
    }
}
