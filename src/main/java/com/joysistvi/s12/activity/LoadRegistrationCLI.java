package com.joysistvi.s12.activity;
import java.util.Scanner;
public class LoadRegistrationCLI {

    static Scanner scanner = new Scanner(System.in);

    static boolean running = true;


    public static void main(String[] args) {
        // Start the program here.
        dialUssdCode();
    }

    static void dialUssdCode() {
        System.out.println("Dial *123# to access SMART Services");
        System.out.print("Enter USSD Code: ");
        String ussdCode = scanner.nextLine();

        if (!ussdCode.equals("*123#")) {
            System.out.println("Invalid USSD Code!");
            return;
        }

        promptMainMenu();

    }

    static void promptMainMenu() {
        clearScreen();
        System.out.println("\n* Load Registration *");
        System.out.println("[1] MAGIC");
        System.out.println("[2] ALL DATA");
        System.out.println("[3] POWER ALL");
        System.out.println("[4] UNLI 5G Promos");
        System.out.println("[5] ALLNET");
        System.out.println("[0] Exit");
        int mainChoice = getInput("Enter a choice: ");

        switch (mainChoice) {
            case 1 -> magicData();
            case 2 -> allDATA();
            case 3 -> powerAll();
            case 4 -> allNet();
            case 5 -> unli5GPromos();
            case 0 -> running = false;
            default -> {
                return;
            }
        }
    }

    static void magicData() {
        clearScreen();
        System.out.println("\n*** MAGIC Promos ***");
        System.out.println("[1] MAGIC99");
        System.out.println("[2] MAGIC149");
        System.out.println("[3] MAGIC249");
        System.out.println("[4] Back");
        System.out.println("[0] Exit");
        int promoChoice = getInput("Enter a choice: ");
        String promoType1 = "MAGIC99";
        String promoDesc1 = "-> Get 2 GB of no-expiry data for all sites and apps for 99 php";
        String promoType2 = "MAGIC149";
        String promoDesc2 = "-> Get 3 GB of no-expiry data for all sites and apps for 149 php";
        String promoType3 = "MAGIC249";
        String promoDesc3 = "-> Get 8 GB of no-expiry data for all sites and apps for 249 php";
        switch (promoChoice) {
            case 1 -> promoDetailsMenu(promoDesc1, promoType1);
            case 2 -> promoDetailsMenu(promoDesc2, promoType2);
            case 3 -> promoDetailsMenu(promoDesc3, promoType3);
            case 4 -> promptMainMenu();
            case 5 -> {
                System.out.println("Session ended.");
                running = false;}
            default -> {return;}
        }
    }

    static void allDATA() {
        clearScreen();
        System.out.println("\n*** ALL DATA Promos ***");
        System.out.println("[1] ALLDATA50");
        System.out.println("[2] ALLDATA99");
        System.out.println("[3] ALLDATA299");
        System.out.println("[4] Back");
        System.out.println("[0] Exit");
        int promoChoice = getInput("Enter a choice: ");
        String promoType1 = "ALLDATA50";
        String promoDesc1 = "-> Get 2 GB of open-access/shareable data for 3 days at 50 php";
        String promoType2 = "ALLDATA99";
        String promoDesc2 = "-> Get up to 20 GB total data (such as 6 GB + 14 GB 5G data for 7 days)";
        String promoType3 = "ALLDATA299";
        String promoDesc3 = "-> Get 24 GB of open-access data for 30 days at ₱299, available for Smart Prepaid, TNT, and Smart Bro.";
        switch (promoChoice) {
            case 1 -> promoDetailsMenu(promoDesc1, promoType1);
            case 2 -> promoDetailsMenu(promoDesc2, promoType2);
            case 3 -> promoDetailsMenu(promoDesc3, promoType3);
            case 4 -> promptMainMenu();
            case 5 -> {
                System.out.println("Session ended.");
                running = false;}
            default -> {return;}
        }
    }

    static void unli5GPromos() {
        clearScreen();
        System.out.println("\n*** UNLI 5G Promos ***");
        System.out.println("[1] UNLI5G90");
        System.out.println("[2] UNLI5G195");
        System.out.println("[3] UNLI5G399");
        System.out.println("[4] Back");
        System.out.println("[0] Exit");
        int promoChoice = getInput("Enter a choice: ");
        String promoType1 = "UNLI5G90";
        String promoDesc1 = "-> Get unlimited 5G data plus non-stop 4G data when you're outside 5G coverage.";
        String promoType2 = "UNLI5G195";
        String promoDesc2 = "-> Get 7 days of unlimited 5G data plus non-stop 4G data in non-5G areas.)";
        String promoType3 = "UNLI5G399";
        String promoDesc3 = "-> Get unlimited 5G data in 5G-covered areas plus non-stop data fallback in non-5G areas for 15 days.";
        switch (promoChoice) {
            case 1 -> promoDetailsMenu(promoDesc1, promoType1);
            case 2 -> promoDetailsMenu(promoDesc2, promoType2);
            case 3 -> promoDetailsMenu(promoDesc3, promoType3);
            case 4 -> promptMainMenu();
            case 5 -> {
                System.out.println("Session ended.");
                running = false;}
            default -> {return;}
        }
    }

    static void powerAll() {
        clearScreen();
        System.out.println("\n*** POWER ALL Promos ***");
        System.out.println("[1] PowerAll99");
        System.out.println("[2] PowerAll109FB");
        System.out.println("[3] PowerAll149FB");
        System.out.println("[4] Back");
        System.out.println("[0] Exit");
        int promoChoice = getInput("Enter a choice: ");
        String promoType1 = "PowerAll99";
        String promoDesc1 = "-> Get 10 GB open-access data, 4 GB 5G data, unlimited calls and texts to all networks, plus a 7 GB app bundle of your choice.";
        String promoType2 = "PowerAll109FB";
        String promoDesc2 = "-> Get unlimited Facebook plus 19 GB of total data and unlimited calls and texts.)";
        String promoType3 = "PowerAll149FB";
        String promoDesc3 = "-> Get  16 GB open-access data, 5 GB 5G data, UNLI FB (Facebook), a 5 GB app bundle of choice, and unlimited calls and texts.";
        switch (promoChoice) {
            case 1 -> promoDetailsMenu(promoDesc1, promoType1);
            case 2 -> promoDetailsMenu(promoDesc2, promoType2);
            case 3 -> promoDetailsMenu(promoDesc3, promoType3);
            case 4 -> promptMainMenu();
            case 5 -> {
                System.out.println("Session ended.");
                running = false;}
            default -> {return;}
        }
    }

    static void allNet() {
        clearScreen();
        System.out.println("\n*** ALLNET Promos ***");
        System.out.println("[1] ALLNET99");
        System.out.println("[2] ALLNET299");
        System.out.println("[3] ALLNET599");
        System.out.println("[4] Back");
        System.out.println("[0] Exit");
        int promoChoice = getInput("Enter a choice: ");
        String promoType1 = "ALLNET99";
        String promoDesc1 = "-> Get unlimited all-network calls and texts, 1 GB of data, and 60 minutes of calls to landlines.";
        String promoType2 = "ALLNET299";
        String promoDesc2 = "-> Get unlimited all-net calls and texts plus 2 GB of open-access mobile data, and 120 minutes of calls to landlines.";
        String promoType3 = "ALLNET599";
        String promoDesc3 = "-> Get unlimited all-net calls and texts plus 4 GB of open-access mobile data, and 240 minutes of calls to landlines.";
        switch (promoChoice) {
            case 1 -> promoDetailsMenu(promoDesc1, promoType1);
            case 2 -> promoDetailsMenu(promoDesc2, promoType2);
            case 3 -> promoDetailsMenu(promoDesc3, promoType3);
            case 4 -> promptMainMenu();
            case 5 -> {
                System.out.println("Session ended.");
                running = false;}
            default -> {return;}
        }
    }

    static void promoDetailsMenu(String loadDescription, String promoName) {
        clearScreen();
        System.out.println("\n*** " + promoName + " Promo ***");
        System.out.println(loadDescription);
        System.out.println("[1] Subscribe");
        System.out.println("[2] Exit");
        int subscribeOrExit = getInput("Enter a choice: ");
        switch (subscribeOrExit) {
            case 1 -> {
                System.out.println("\nYou are now subscribed to " + promoName + ".");
                running = false;
            }
            case 2 -> {System.out.println("Thank you for using SMART Services!");
            running = false;}
            default -> {return;}
        }
    }


    static int getInput(String prompt) {
        while (running) {
            System.out.print(prompt);
            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
        scanner.close();
        return 0;
    }

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
