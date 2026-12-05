package com.joysistvi.s06.discussion;

import java.util.Scanner;

public class AtmMenu {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("*** ATM MENU ***");
        System.out.println("1. Check Balanace");
        System.out.println("2. Check Widthraw");
        System.out.println("3. Check Deposit");
        System.out.println("0. Check Exit");

        System.out.println("Enter your choices: ");

        int choice = scanner.nextInt();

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

        System.out.println((message));
        scanner.close();

    }
}
