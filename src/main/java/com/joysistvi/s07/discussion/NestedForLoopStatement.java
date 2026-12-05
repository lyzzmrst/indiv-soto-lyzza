package com.joysistvi.s07.discussion;

public class NestedForLoopStatement {

    public static void main(String[] args) {
        // Syntax of nested for loop
        /*
            for () {
                for () {

                }
            }
         */

        for  (int i = 1; i <= 5; i++) { // outer loop
            System.out.println(i);
            for (int j = 1; j <= 5; j++) { // inner loop
                System.out.println("\t" + j);
            }
        }


        // Program that displays a rectangle of star (3 rows, 5 columns)
        for (int row = 1; row <= 3; row++) {
            for (int column = 1; column <= 5; column++) {
                System.out.print("* "); // This is PRINT not Println
            }

            System.out.println(); //New line
        }


        // Half Pyramid
        System.out.println(); //New line
        for (int row = 1; row <= 5; row++) {
            for (int column = 1; column <= row; column++) { // The key here is the inner line depends on outer line.
                System.out.print("* "); // This is PRINT not Println
            }

            System.out.println(); //New line
        }

    }
}
