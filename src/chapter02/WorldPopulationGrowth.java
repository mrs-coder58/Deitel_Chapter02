package chapter02;

import java.util.Scanner;

public class WorldPopulationGrowth {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Population: ");
        double population = scanner.nextDouble();
        if(population < 100){
            population *= 1_000_000_000;
        }

        System.out.print("\nAnnual growth rate: ");
        float rate = scanner.nextFloat();
        rate = rate / 100;

        System.out.print("\nHow much years do you want to calculate? ");
        int year = scanner.nextInt();

        double futurePopulation = (population) * (Math.pow((1+rate),year));

        System.out.println("Population of " + year + " later: " + futurePopulation);
    }
}
