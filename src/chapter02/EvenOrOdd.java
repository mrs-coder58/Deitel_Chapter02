package chapter02;

import java.util.Scanner;

public class EvenOrOdd {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter integer: ");
        int number = scanner.nextInt();

        if(number % 2 == 0){
            System.out.println(number + " is an even.");
        }
        else if(number % 2 != 0){
            System.out.println(number + " is an odd.");
        }

    }
}
