package com.joysistvi.s07.activity;

import java.util.Scanner;

public class MultiplicationTableScanner_Activity {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int userInput = scanner.nextInt();

        System.out.println("Multiplication Table of " + userInput);
        for (int i = 1; i <= 10; i++) {
            System.out.println(userInput + " x " + i + " = " + (userInput * i));
        }
        scanner.close();
    }
}
