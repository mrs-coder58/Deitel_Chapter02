package chapter02;

import java.util.Scanner;

public class PositiveNegativeZeroCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int positive = 0;
        int negative = 0;
        int zero = 0;

        System.out.print("Enter an integer: ");
        int n1 = scanner.nextInt();
        System.out.print("\nEnter an integer: ");
        int n2 = scanner.nextInt();
        System.out.print("\nEnter an integer: ");
        int n3 = scanner.nextInt();
        System.out.print("\nEnter an integer: ");
        int n4 = scanner.nextInt();
        System.out.print("\nEnter an integer: ");
        int n5 = scanner.nextInt();

        if(n1 > 0){
            positive++;
        }
        else if(n1 < 0){
            negative++;
        }
        else {
            zero++;
        }

        if(n2 > 0){
            positive++;
        }
        else if(n2 < 0){
            negative++;
        }
        else {
            zero++;
        }

        if(n3 > 0){
            positive++;
        }
        else if(n3 < 0){
            negative++;
        }
        else {
            zero++;
        }

        if(n4 >0){
            positive++;
        }
        else if(n4 < 0){
            negative++;
        }
        else {
            zero++;
        }

        if(n5 > 0){
            positive++;
        }
        else if(n5 < 0){
            negative++;
        }
        else {
            zero++;
        }

        System.out.println("Number of positives: " + positive);
        System.out.println("Number of negatives: " + negative);
        System.out.println("Number of zeros: " + zero);
    }
}
