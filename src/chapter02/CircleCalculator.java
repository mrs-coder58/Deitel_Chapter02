package chapter02;

import java.util.Scanner;

public class CircleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = scanner.nextInt();

        System.out.println("Diameter: " + (2 * radius));
        System.out.println("Circumference: " + (2 * Math.PI * radius));
        System.out.println("Area: " + (Math.PI * radius * radius));

    }
}
