package com.joysistvi.s07.discussion;

import java.util.Scanner;

public class WhileLoopStatement {

    public static void main(String[] args) {

        //Syntax
        /*
            while (condition) {
                statement / body of the loop
            }
         */


        Scanner scanner = new Scanner(System.in);

        int secret = 10;

        int tries = 0;

        //FLAG Variable:
        boolean isCorrect = false;

        while (!isCorrect) {

            System.out.println("Guess the number: ");

            int guess = scanner.nextInt();
            tries++;

            if (guess == secret) {
                isCorrect = true;
            } else if (guess < secret && guess >= 8) {
                System.out.println("Getting warmer! Try again.");
            } else if (guess > secret && guess <= 12) {
                System.out.println("Getting warmer! Try again.");
            } else if (guess <= secret) {
                System.out.println("Too low! Try again.");
            } else {
                System.out.println("Too high! Try again.");
            }
        }

        System.out.println("Correct! You guessed it in " + tries + " tries.");
        scanner.close();



        /*

        // Print numbers from 1 to 10
        int i = 1;

        while (i <= 10) {
            System.out.println("i: " + i);
            i++;
        }
        System.out.println("While loop ends");

        //////////////////////////////////////////

        int count = 1;
        while (true) {
            System.out.println( count + ": Lyzza");
            count++;
            if (count > 1000) {
                break; //break/stop the loop immediately
            }
        }

         */
    }
}
