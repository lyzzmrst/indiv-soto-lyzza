package com.joysistvi.s08.activity;

import java.util.Scanner;

public class SingleDimensionalArray_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        // Declare an array with specified size only
        int[] numbers = new int[5];

        int highestNumber = 0;
        int lowestNumber = 0;
        // Accept values for an array using Scanner
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number #" + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        System.out.print("\nNumbers entered: ");
        for (int number : numbers) {
            if (highestNumber == 0 && lowestNumber == 0) {
                highestNumber = number;
                lowestNumber = number;
            } else {
                if ( highestNumber < number) {
                    highestNumber = number;
                }
                if ( lowestNumber > number) {
                    lowestNumber = number;
                }
            }

            System.out.print(number + " ");
        }
        scanner.close();

        int sumNumber = 0;
        for (int i = 0; i < numbers.length; i++) {
               if (sumNumber != 0) {
                   sumNumber = sumNumber + numbers[i];
               } else {
                   sumNumber = numbers[i];
               }
        }

        float averageNum = 0;
        if (sumNumber != 0) {
            averageNum = sumNumber / numbers.length;
        }



//        float averageNum = sumNumber / numbers.length;
        System.out.println("\nSum: " + sumNumber);
        System.out.println("Average: " + averageNum);
        System.out.println("Highest number: " + highestNumber);
        System.out.println("Lowest number: " + lowestNumber);



    }
}
