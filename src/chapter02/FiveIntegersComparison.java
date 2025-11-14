package chapter02;

import java.util.Scanner;

public class FiveIntegersComparison {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter integer: ");
        int num1 = scanner.nextInt();

        System.out.print("\nEnter integer: ");
        int num2 = scanner.nextInt();

        System.out.print("\nEnter integer: ");
        int num3 = scanner.nextInt();

        System.out.print("\nEnter integer: ");
        int num4 = scanner.nextInt();

        System.out.print("\nEnter integer: ");
        int num5 = scanner.nextInt();

        int max = num1;

        if(num2 > max){
            max = num2;
        }
        if(num3 > max){
            max = num3;
        }
        if(num4 > max){
            max = num4;
        }
        if(num5 > max){
            max = num5;
        }
        System.out.println("Max: " + max);

        int min = num1;

        if(num2 < min){
            min = num2;
        }
        if(num3 < min){
            min = num3;
        }
        if(num4 < min){
            min = num4;
        }
        if(num5 < min){
            min = num5;
        }
        System.out.println("Min: " + min);
    }
}
