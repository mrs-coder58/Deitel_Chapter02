package chapter02;

import java.util.Scanner;

public class SumTwoIntegers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;

        System.out.print("Enter first integer: ");
        int num1 = scanner.nextInt();

        System.out.print("\n" + "Enter second integer: ");
        int num2 = scanner.nextInt();

        sum = num1 + num2;

        System.out.print("\n" + "Sum: " + sum);
    }
}
