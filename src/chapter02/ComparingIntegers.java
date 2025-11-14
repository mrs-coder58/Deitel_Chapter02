package chapter02;

import java.util.Scanner;

public class ComparingIntegers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();

        System.out.print("\n" + "Enter second number: ");
        int num2 = scanner.nextInt();

        System.out.println();

        if(num1 == num2){
            System.out.println(num1 + " = " + num2);
        }
        if(num1 != num2){
            System.out.println(num1 + " != " + num2);
        }
        if(num1 > num2){
            System.out.println(num1 + " > " + num2);
        }
        if(num1 < num2){
            System.out.println(num1 + " < " + num2);
        }
        if(num1 >= num2){
            System.out.println(num1 + " >= " + num2);
        }
        if(num1 <= num2){
            System.out.println(num1 + " <= " + num2);
        }
    }
}
