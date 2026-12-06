package com.joysistvi.s08.activity;

import java.util.Scanner;

public class SingleDimensionalArray_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        // Declare an array with specified size only
        int[] numbers = new int[5];


        // Accept values for an array using Scanner
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number #" + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }
        
        int highestNumber = numbers[0];
        int lowestNumber = numbers[0];

        System.out.print("\nNumbers entered: ");
        for (int number : numbers) {
            if (highestNumber < number) {
                highestNumber = number;
            }

            if (lowestNumber > number) {
                lowestNumber = number;
            }
            System.out.print(number + " ");
        }
        scanner.close();

        int sumNumber = 0;
        for (int number : numbers) {
            sumNumber = sumNumber + number;
        }

        float averageNum = sumNumber / 5.0f;



        System.out.println("\nSum: " + sumNumber);
        System.out.println("Average: " + averageNum);
        System.out.println("Highest number: " + highestNumber);
        System.out.println("Lowest number: " + lowestNumber);



    }
}
