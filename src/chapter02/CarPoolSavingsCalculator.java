package chapter02;

import java.util.Scanner;

public class CarPoolSavingsCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter total miles per day: ");
        double totalMilesPerDay = scanner.nextDouble();

        System.out.print("\nEnter cost of gasoline per gallon: ");
        double costPerGallon = scanner.nextDouble();

        System.out.print("\nFuel efficiency average per gallon: ");
        double milesPerGallon = scanner.nextDouble();

        System.out.print("\nParking fee per day: ");
        double parkingFeesPerDay = scanner.nextDouble();

        System.out.print("\nTools per day: ");
        double toolsPerDay = scanner.nextDouble();

        double fuelCosts = (totalMilesPerDay / milesPerGallon) * costPerGallon;

        double totalCostPerDay = fuelCosts + parkingFeesPerDay + toolsPerDay;

        System.out.printf("%nFuel Costs Per Day: %.2f", fuelCosts);
        System.out.printf("%nTotal Costs Per Day: %.2f%n", totalCostPerDay);
    }
}
