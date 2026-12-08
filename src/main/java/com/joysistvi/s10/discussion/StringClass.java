package com.joysistvi.s10.discussion;
import java.util.Scanner;
public class StringClass {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String registeredPin = "1234";
        int maxAttempts = 3;
        boolean accessGranted = false;

        System.out.println("   B P I    P I N   ");

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {

            System.out.println("Enter PIN: ");
            String pin = scanner.nextLine();

            if (pin.equals(registeredPin)) {
                System.out.println("Access Granted!");
                accessGranted = true;
                break;
            } else {
                int remaining = maxAttempts - attempt;

                System.out.println("Incorrect PIN.");

                if (remaining > 0) {
                    System.out.println("Attempts Remaining: " + remaining);
                }
            }
        }

        if (!accessGranted) {
            System.out.println("Your account is temporarily locked. Please contact support.");
        }

        }

//        String word = "Java";
//
//        System.out.println(word.charAt(3));
    }

