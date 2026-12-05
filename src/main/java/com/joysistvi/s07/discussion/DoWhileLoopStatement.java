package com.joysistvi.s07.discussion;

import java.util.Scanner;
import java.util.Scanner;

public class DoWhileLoopStatement {

    public static void main(String[] args) {
        // We use "Do While Loop" if you do not know how many times the code will repeat.

        //Syntax
        /*

         */

        Scanner scanner = new Scanner(System.in);
        // Program that keeps showing the ATM menu until the user chooses to EXIT
        int choice;
        do { // do-while runs the block AT LEAST ONCE, then check the condition at the bottom
            // The menu is INSIDE the loop, so it is shown on every repitition

            System.out.println("");
            System.out.println("*** ATM MENU ***");
            System.out.println("1. Check Balanace");
            System.out.println("2. Check Widthraw");
            System.out.println("3. Check Deposit");
            System.out.println("0. Check Exit");

            System.out.println("Enter your choices: ");

            choice = scanner.nextInt();

            // Modern switch expression: If returns a value that we store in 'message'
            // means "if the choice matches, then give the value"
            // No "break" needed
            String message = switch (choice) {
                case 1 -> "Check the balance selected";
                case 2 -> "withdraw selected";
                case 3 -> "Deposit selected";
                case 0 -> "Exiting..... Thank you.";
                default -> "Invalid Option";
            };
            System.out.println(message);
            //CONDITION: repeat while the choice is NOT 0 (EXIT). When the user types 0, this becomes false and loop ends
        } while (choice != 0);
        scanner.close();


//        int i = 0;
//
//        do {
//            System.out.println(i);
//            i++;
//        } while (i <= 10);
//
//        System.out.println("Do While Loop ends");
    }
}
