package com.joysistvi.s09.activity;

import java.util.Arrays;
import java.util.Scanner;

public class GradesAverageReport_Activity {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter number of students: ");
        int totalSizeOfStudents = scanner.nextInt();

        System.out.print("Enter number of subjects: ");
        int totalSizeOfSubjects = scanner.nextInt();

        scanner.nextLine(); // consume buffer


        String[] nameOfSubjects = new String[totalSizeOfSubjects];
        String[] nameOfStudents = new String[totalSizeOfStudents];
        int[][] studentData = new int[totalSizeOfStudents][totalSizeOfSubjects];
        double[] average = new double[totalSizeOfStudents];




        System.out.println("\nEnter subject names:");

        for (int i = 0; i < nameOfSubjects.length; i++) {

            System.out.print("Subject " + (i + 1) + ": ");
            nameOfSubjects[i] = scanner.nextLine();
        }





        for (int rows = 0; rows < nameOfStudents.length; rows++) {

            System.out.print("\nName of Student " + (rows + 1) + ": ");
            nameOfStudents[rows] = scanner.nextLine();

            int totalGrade = 0;

            System.out.println("Enter grades for each subject:");

            for (int column = 0; column < nameOfSubjects.length; column++) {

                System.out.print(nameOfSubjects[column] + ": ");
                studentData[rows][column] = scanner.nextInt();

                totalGrade += studentData[rows][column];
            }

            scanner.nextLine();


            average[rows] = totalGrade * 1.0 / totalSizeOfSubjects;
        }


        System.out.println("\n========== Grades Report ==========");


        System.out.printf("%-15s", "Student");

        for (int i = 0; i < nameOfSubjects.length; i++) {
            System.out.printf("%-15s", nameOfSubjects[i]);
        }

        System.out.printf("%-10s%n", "Average");

        for (int rows = 0; rows < nameOfStudents.length; rows++) {
            System.out.printf("%-15s", nameOfStudents[rows]);
            for (int column = 0; column < nameOfSubjects.length; column++) {
                System.out.printf("%-15d", studentData[rows][column]);
            }
            System.out.printf("%-10.2f%n", average[rows]);
        }

        scanner.close();
    }
}
