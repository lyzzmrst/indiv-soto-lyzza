package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {

        // 1. contains() - Checks if the string contains a specific word.
        String text = "I am learning Java";
        System.out.println("contains(): " + text.contains("Java"));
        // OUTPUT ---> contains(): true


        // 2. endsWith() - Checks if the string ends with the specified text.
        String filename = "activity.java";
        System.out.println("endsWith(): " + filename.endsWith(".java"));
        // OUTPUT ---> endsWith(): true


        // 3. startsWith() - Checks if the string starts with the specified text.
        String name = "Hello World";
        System.out.println("startsWith(): " + name.startsWith("Hello"));
        // OUTPUT ---> startsWith(): true


        // 4. indexOf() - Gets the index of the first occurrence of a character.
        String language = "Programming";
        System.out.println("indexOf(): " + language.indexOf("g"));
        // OUTPUT ---> indexOf(): 3


        // 5. trim() - Removes whitespace from the beginning and end.
        String message = "   Hello Java!   ";
        System.out.println("trim(): " + message.trim());
        // OUTPUT ---> trim(): Hello Java!


        // 6. replace() - Replaces a specific character or text.
        String greeting = "Hello World";
        System.out.println("replace(): " + greeting.replace("World", "Java"));
        // OUTPUT ---> replace(): Hello Java


        // 7. toCharArray() - Converts a string into an array of characters.
        String word = "JAVA";
        char[] characters = word.toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(characters));
        // OUTPUT ---> toCharArray(): [J, A, V, A]


        // 8. String.valueOf() - Converts a number into a string.
        int number = 100;
        String result = String.valueOf(number);
        System.out.println("valueOf(): " + result);
        // OUTPUT ---> valueOf(): 100
    }
}
