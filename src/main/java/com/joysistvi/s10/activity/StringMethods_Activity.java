package com.joysistvi.s10.activity;

import java.util.Arrays;
import java.util.Scanner;


public class StringMethods_Activity {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        // toLowerCase() - Converts all characters in a string or a single character to lowercase.
        String lowerCasing = "JAVA";
        System.out.println(lowerCasing.toLowerCase());
        // OUTPUT ---> toUpperCase(): java

        // toUpperCase() -  Converts all characters in a string or a single character to uppercase.
        String upperCasing = "hello, java class";
        System.out.println(upperCasing.toUpperCase());
        // OUTPUT ---> toUpperCase(): HELLO, JAVA CLASS

        // equalsIgnoreCase() - Compares two strings for equality while ignoring uppercase and lowercase differences.
        System.out.print("Do you want to continue? (Yes/No): ");
        String equalsIgnorCasing = scanner.nextLine();
        // Matches "yes", "YES", "Yes", "yEs", etc.
        if (equalsIgnorCasing.equalsIgnoreCase("yes")) {
            System.out.println("Continuing...");
        } else {
            System.out.println("Exiting...");
        }

        // String.valueOf() - Converts a number into a string.
        int number = 500;
        String result = String.valueOf(number);
        System.out.println("valueOf(): " + result);
        // OUTPUT ---> valueOf(): 500

        // contains() - Checks if the string contains a specific word.
        String text = "I am learning Java";
        System.out.println("contains(): " + text.contains("Java"));
        // OUTPUT ---> contains(): true

        // toCharArray() - Converts a string into an array of characters.
        String word = "JAVA";
        char[] characters = word.toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(characters));
        // OUTPUT ---> toCharArray(): [J, A, V, A]


        // endsWith() - Checks if the string ends with the specified text.
        String filename = "activity.java";
        System.out.println("endsWith(): " + filename.endsWith(".java"));
        // OUTPUT ---> endsWith(): true


        // startsWith() - Checks if the string starts with the specified text.
        String name = "Hello World";
        System.out.println("startsWith(): " + name.startsWith("Hello"));
        // OUTPUT ---> startsWith(): true


        // indexOf() - Gets the index of the first occurrence of a character.
        String language = "Programming";
        System.out.println("indexOf(): " + language.indexOf("g"));
        // OUTPUT ---> indexOf(): 3


        // trim() - Removes whitespace from the beginning and end.
        String message = "   Hello Java!   ";
        System.out.println("trim(): " + message.trim());
        // OUTPUT ---> trim(): Hello Java!


        // replace() - Replaces a specific character or text.
        String greeting = "Hello World";
        System.out.println("replace(): " + greeting.replace("World", "Java"));
        // OUTPUT ---> replace(): Hello Java


    }
}
