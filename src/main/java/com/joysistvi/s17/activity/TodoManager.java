package com.joysistvi.s17.activity;

import java.util.Scanner;
import java.util.ArrayList;

public class TodoManager {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<String> tasks = new ArrayList<>();
    static boolean running = true;

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();

            int userInput = getInput("Enter your choice: ");

            switch (userInput) {
                case 1:
                    addTask();
                    break;
                case 2:
                    viewTasks();
                    break;
                case 3:
                    updateTask();
                    break;
                case 4:
                    removeTask();
                    break;
                case 5:
                    clearTasks();
                    break;
                case 0:
                    System.out.println("Exiting TodoManager. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.println();
        }
    }


    public static void showMenu() {
        System.out.println("--- Todo Manager Menu ---");
        System.out.println("1. Add a task");
        System.out.println("2. View all tasks");
        System.out.println("3. Update a task");
        System.out.println("4. Remove a task");
        System.out.println("5. Clear all tasks");
        System.out.println("0. Exit");
    }


    public static void addTask() {
        System.out.print("Enter task: ");
        String newlyAddedTask = scanner.nextLine();

        tasks.add(newlyAddedTask);

        System.out.println("Task added.");
    }

    public static void viewTasks() {
        int numbering = 0;

        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
        } else {
            for (String task : tasks) {
                numbering++;
                System.out.println(numbering + ". " + task);
            }
        }
    }

    public static void updateTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }

        int userInputInUpdate = getInput("Enter a task number: ");

        if (userInputInUpdate >= 1 && userInputInUpdate <= tasks.size()) {
            System.out.print("Enter new task: ");
            String userNewUpdate = scanner.nextLine();
            tasks.set(userInputInUpdate - 1, userNewUpdate);
            System.out.println("Task updated.");

        } else {
            System.out.println("Invalid task number.");
        }
    }

    public static void removeTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }

        int userInputInRemove = getInput("Enter a task number: ");

        if (userInputInRemove >= 1 && userInputInRemove <= tasks.size()) {
            tasks.remove(userInputInRemove - 1);
            System.out.println("Task removed.");
        } else {
            System.out.println("Invalid task number.");
        }

    }

    public static void clearTasks() {
        tasks.clear();
        System.out.println("Successfully removed all tasks from the list.");
    }


    public static int getInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid Input. Please enter a number.");
            }
        }
    }
}


