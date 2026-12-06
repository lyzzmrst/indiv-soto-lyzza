package com.joysistvi.s06.discussion.activity;
import java.util.Scanner;

public class UssdLoaderRegistration {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String ussdCode;
        int mainChoice;
        int promoChoice =0;
        int actionChoice;
        String promoName = "";

        // 1. USSD CODE
        System.out.println("Dial *123# to access SMART Services");

        System.out.print("Enter USSD Code: ");
        ussdCode = scanner.nextLine();

        while (!ussdCode.equals("*123#")) {
            System.out.println("Invalid USSD Code!");
            System.out.print("Enter USSD Code: ");
            ussdCode = scanner.nextLine();
        }


        // 2. MAIN MENU
        System.out.println("\n* Load Registration *");
        System.out.println("[1] MAGIC");
        System.out.println("[2] ALL DATA");
        System.out.println("[3] POWER ALL");
        System.out.println("[4] UNLI 5G Promos");
        System.out.println("[5] ALLNET");

        System.out.print("Enter a choice: ");
        mainChoice = scanner.nextInt();


        // 3. PROMO MENUS
        switch (mainChoice) {

            case 1:
                System.out.println("\n*** MAGIC Promos ***");
                System.out.println("[1] MAGIC99");
                System.out.println("[2] MAGIC149");
                System.out.println("[3] MAGIC249");

                System.out.print("Enter a choice: ");
                promoChoice = scanner.nextInt();

                switch (promoChoice) {
                    case 1:
                        System.out.println("\n*** MAGIC99 ***");
                        System.out.println("-> Get 2 GB of no-expiry data for all sites and apps for 99 php");
                        promoName = "MAGIC99";
                        break;

                    case 2:
                        System.out.println("\n*** MAGIC149 ***");
                        System.out.println("-> Get 3 GB of no-expiry data for all sites and apps for 149 php");
                        promoName = "MAGIC149";
                        break;

                    case 3:
                        System.out.println("\n*** MAGIC249 ***");
                        System.out.println("-> Get 8 GB of no-expiry data for all sites and apps for 249 php");
                        promoName = "MAGIC249";
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
                break;


            case 2:
                System.out.println("\n*** ALL DATA Promos ***");
                System.out.println("[1] ALLDATA50");
                System.out.println("[2] ALLDATA99");
                System.out.println("[3] ALLDATA299");

                System.out.print("Enter a choice: ");
                promoChoice = scanner.nextInt();

                switch (promoChoice) {
                    case 1:
                        System.out.println("\n*** ALLDATA50 Promo ***");
                        System.out.println("-> Get 2 GB of open-access/shareable data for 3 days at 50 php");
                        promoName = "ALLDATA50";
                        break;

                    case 2:
                        System.out.println("\n*** ALLDATA99 Promo ***");
                        System.out.println("-> Get up to 20 GB total data (such as 6 GB + 14 GB 5G data for 7 days)");
                        promoName = "ALLDATA99";
                        break;

                    case 3:
                        System.out.println("\n*** ALLDATA299 Promo ***");
                        System.out.println("-> Get 24 GB of open-access data for 30 days at ₱299, available for Smart Prepaid, TNT, and Smart Bro.");
                        promoName = "ALLDATA299";
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
                break;


            case 3:
                System.out.println("\n*** POWER ALL Promos ***");
                System.out.println("[1] PowerAll99");
                System.out.println("[2] PowerAll109FB");
                System.out.println("[3] PowerAll149FB");

                System.out.print("Enter a choice: ");
                promoChoice = scanner.nextInt();

                switch (promoChoice) {
                    case 1:
                        System.out.println("\n*** PowerAll99 Promo ***");
                        System.out.println("-> Get 10 GB open-access data, 4 GB 5G data, unlimited calls and texts to all networks, plus a 7 GB app bundle of your choice.");
                        promoName = "PowerAll99";
                        break;

                    case 2:
                        System.out.println("\n*** PowerAll109FB Promo ***");
                        System.out.println("-> Get unlimited Facebook plus 19 GB of total data and unlimited calls and texts.");
                        promoName = "PowerAll109FB";
                        break;

                    case 3:
                        System.out.println("\n*** PowerAll149FB Promo ***");
                        System.out.println("-> Get  16 GB open-access data, 5 GB 5G data, UNLI FB (Facebook), a 5 GB app bundle of choice, and unlimited calls and texts.");
                        promoName = "PowerAll149FB";
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
                break;


            case 4:
                System.out.println("\n*** UNLI 5G Promos ***");
                System.out.println("[1] UNLI 5G 90");
                System.out.println("[2] UNLI 5G 195");
                System.out.println("[3] UNLI 5G 399");

                System.out.print("Enter a choice: ");
                promoChoice = scanner.nextInt();

                switch (promoChoice) {
                    case 1:
                        System.out.println("\n*** UNLI 5G 90 Promo ***");
                        System.out.println("-> Get unlimited 5G data plus non-stop 4G data when you're outside 5G coverage.");
                        promoName = "UNLI 5G 90";
                        break;

                    case 2:
                        System.out.println("\n*** UNLI 5G 195 Promo ***");
                        System.out.println("-> Get 7 days of unlimited 5G data plus non-stop 4G data in non-5G areas.");
                        promoName = "UNLI 5G 195";
                        break;

                    case 3:
                        System.out.println("\n*** UNLI 5G 399 Promo ***");
                        System.out.println("-> Get unlimited 5G data in 5G-covered areas plus non-stop data fallback in non-5G areas for 15 days.");
                        promoName = "UNLI 5G 399";
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
                break;


            case 5:
                System.out.println("\n*** ALLNET Promos ***");
                System.out.println("[1] ALLNET99");
                System.out.println("[2] ALLNET299");
                System.out.println("[3] ALLNET599");

                System.out.print("Enter a choice: ");
                promoChoice = scanner.nextInt();

                switch (promoChoice) {
                    case 1:
                        System.out.println("\n*** ALLNET99 Promo ***");
                        System.out.println("-> Get unlimited all-network calls and texts, 1 GB of data, and 60 minutes of calls to landlines.");
                        promoName = "ALLNET99";
                        break;

                    case 2:
                        System.out.println("\n*** ALLNET299 Promo ***");
                        System.out.println("-> Get unlimited all-net calls and texts plus 2 GB of open-access mobile data, and 120 minutes of calls to landlines.");
                        promoName = "ALLNET299";
                        break;

                    case 3:
                        System.out.println("\n*** ALLNET599 Promo ***");
                        System.out.println("-> Get unlimited all-net calls and texts plus 4 GB of open-access mobile data, and 240 minutes of calls to landlines.");
                        promoName = "ALLNET599";
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
                break;


            default:
                System.out.println("Invalid main menu choice!");
        }


        // 4. SUBSCRIBE OR EXIT
        if (mainChoice >= 1 && mainChoice <= 5 && promoChoice >= 1 && promoChoice <= 3) {

            System.out.println("[1] Subscribe");
            System.out.println("[2] Exit");

            System.out.print("Enter a choice: ");
            actionChoice = scanner.nextInt();

            if (actionChoice == 1) {
                System.out.println("\nYou are now subscribed to " + promoName + ".");
            } else if (actionChoice == 2) {
                System.out.println("Thank you for using SMART Services!");
            } else {
                System.out.println("Invalid choice!");
            }
        }

        scanner.close();
    }


}
