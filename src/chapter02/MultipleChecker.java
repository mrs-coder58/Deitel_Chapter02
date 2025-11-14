package chapter02;

import java.util.Scanner;

public class MultipleChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num1 = scanner.nextInt();
        System.out.print("\nEnter an integer: ");
        int num2 = scanner.nextInt();

        if(num1 % num2 == 0){
            System.out.println(num2 + " is a multiple of " + num1);
        }
        if(num2 % num1 == 0){
            System.out.println(num1 + " is a multiple of " + num2);
        }
    }
}
