package com.joysistvi.s09.discussion;

import java.util.Scanner;

public class MultiDimensionalArray {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[][] numbers = {{1, 2, 3, 4, 5}, {6, 7, 8, 9, 10}, {2, 4, 6, 8, 10}};

        String[][] planets = {
                //    0         1       2       3
                {"Mercury", "Earth", "Venus", "Mars"},      // 0
                {"Jupiter", "Saturn", "Uranus", "Neptune"}  // 1
        };

//        System.out.println(numbers[][]);
//        System.out.println(planets[0][1]); // get the Earth
//        System.out.println(planets[1][2]); // get the Uranus
//        System.out.println(numbers[0][4]); // get the #5 in row 1 and column 1
//        System.out.println("planents: " +planets.length);
//        System.out.println("numbers: " + numbers.length); // get the total of arrays or rows
//        System.out.println("numbers: " + numbers[1].length); // get the length of 1 array or columns
//
//        for (int rows = 0; rows < planets.length; rows++) { // Prints each index of arrays.
//            System.out.println(rows);
//        }

        // Traversing a multi-dimensional array using nested for loop
//        for (int rows = 0; rows < planets.length; rows++) {          // Outer loop (i) → Iterates through the rows.
//             for (int columns = 0; columns < planets[rows].length; columns++) {  // Inner loop (j) → Iterates through the columns.
//                System.out.println(planets[rows][columns] + " ");
//            }
//            System.out.println();
//        }

//        System.out.println("\nTraversing a multi-dimensional array using for-each or enhanced for loop");
//       for (String[] row : planets) {
//           for (String column : row) {
//               System.out.println(column);
//           }
//           System.out.println();
//       }

        for (int rows = 0; rows < planets.length; rows++) {          // Outer loop (i) → Iterates through the rows.
            for (int columns = 0; columns < planets[rows].length; columns++) {  // Inner loop (j) → Iterates through the columns.
                System.out.println("Enter planet[" + rows + "][" + columns + "]: ");
                planets[rows][columns] = scanner.nextLine();
            }
            System.out.println();
        }

        for (String[] row : planets) {
            for (String column : row) {
                System.out.println(column);
            }
            System.out.println();
        }

    }
}
