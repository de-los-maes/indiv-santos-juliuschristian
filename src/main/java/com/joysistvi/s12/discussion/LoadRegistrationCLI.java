package com.joysistvi.s12.discussion;

import java.util.Scanner;

public class LoadRegistrationCLI {
    static Scanner scanner = new Scanner(System.in);
    static boolean shouldExit = false;

    public static void main(String[] args) {
        dialUssdCode();
    }

    public static void dialUssdCode() {
        clearScreen();
        System.out.println("Dial *143# to access Globe Services");
        System.out.print("Enter USSD Code: ");
        String code = scanner.nextLine().trim();

        if (!code.equals("*143#")) {
            System.out.println("Invalid USSD code.");
            return;
        }

        promptMainMenu();
    }

    public static void promptMainMenu() {
        while (!shouldExit) {
            clearScreen();
            System.out.println("\t* Load Registration *");
            System.out.println("    [1] Go+");
            System.out.println("    [2] Go");
            System.out.println("    [3] GoEXTRA");
            System.out.println("    [4] UNLI 5G");
            System.out.println("    [5] ALLNET");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1 -> goPlusPromo();
                case 2 -> goPromo();
                case 3 -> goExtraPromo();
                case 4 -> unli5GPromo();
                case 5 -> allNetPromo();
                case 0 -> shouldExit = true;
                default -> {
                    System.out.println("Invalid choice. Please try again.");
                    System.out.print("Press Enter to continue...");
                    scanner.nextLine();
                }
            }
        }
    }

    public static void goPlusPromo() {
        boolean backToMain = false;
        while (!backToMain && !shouldExit) {
            clearScreen();
            System.out.println("*** Go+ Promos ***");
            System.out.println("[1] Go+99");
            System.out.println("[2] Go+129");
            System.out.println("[3] Go+149");
            System.out.println("[4] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Enter a choice: ");
            switch (choice) {
                case 1 -> promoDetailsMenu("Go+99", "8GB all-access data + 8GB for choice apps + unli all-net texts, valid for 7 days.");
                case 2 -> promoDetailsMenu("Go+129", "10GB all-access data + 8GB for choice apps + unli all-net calls & texts, valid for 7 days.");
                case 3 -> promoDetailsMenu("Go+149", "15GB all-access data + 8GB for choice apps + unli all-net calls & texts, valid for 7 days.");
                case 4 -> backToMain = true;
                case 0 -> shouldExit = true;
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void goPromo() {
        boolean backToMain = false;
        while (!backToMain && !shouldExit) {
            clearScreen();
            System.out.println("*** Go Promos ***");
            System.out.println("[1] Go59");
            System.out.println("[2] Go90");
            System.out.println("[3] Go140");
            System.out.println("[4] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Enter a choice: ");
            switch (choice) {
                case 1 -> promoDetailsMenu("Go59", "5GB all-access data + unli all-net texts + 1GB GoWiFi, valid for 3 days.");
                case 2 -> promoDetailsMenu("Go90", "8GB all-access data + unli all-net texts + 1GB GoWiFi, valid for 7 days.");
                case 3 -> promoDetailsMenu("Go140", "11GB all-access data + unli all-net texts + 2GB GoWiFi, valid for 7 days.");
                case 4 -> backToMain = true;
                case 0 -> shouldExit = true;
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void goExtraPromo() {
        boolean backToMain = false;
        while (!backToMain && !shouldExit) {
            clearScreen();
            System.out.println("*** GoEXTRA Promos ***");
            System.out.println("[1] GoEXTRA99");
            System.out.println("[2] GoEXTRA129");
            System.out.println("[3] GoEXTRA149");
            System.out.println("[4] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Enter a choice: ");
            switch (choice) {
                case 1 -> promoDetailsMenu("GoEXTRA99", "8GB all-access data + unli all-net calls & texts, valid for 7 days.");
                case 2 -> promoDetailsMenu("GoEXTRA129", "10GB all-access data + unli all-net calls & texts, valid for 7 days.");
                case 3 -> promoDetailsMenu("GoEXTRA149", "15GB all-access data + unli all-net calls & texts, valid for 7 days.");
                case 4 -> backToMain = true;
                case 0 -> shouldExit = true;
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void unli5GPromo() {
        boolean backToMain = false;
        while (!backToMain && !shouldExit) {
            clearScreen();
            System.out.println("*** UNLI 5G Promos ***");
            System.out.println("[1] UNLI 5G 149");
            System.out.println("[2] UNLI 5G 299");
            System.out.println("[3] UNLI 5G 599");
            System.out.println("[4] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Enter a choice: ");
            switch (choice) {
                case 1 -> promoDetailsMenu("UNLI 5G 149", "Unli 5G data + 2GB non-5G data, valid for 3 days.");
                case 2 -> promoDetailsMenu("UNLI 5G 299", "Unli 5G data + 5GB non-5G data, valid for 7 days.");
                case 3 -> promoDetailsMenu("UNLI 5G 599", "Unli 5G data + 12GB non-5G data, valid for 15 days.");
                case 4 -> backToMain = true;
                case 0 -> shouldExit = true;
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void allNetPromo() {
        boolean backToMain = false;
        while (!backToMain && !shouldExit) {
            clearScreen();
            System.out.println("*** ALLNET Promos ***");
            System.out.println("[1] ALLNET20");
            System.out.println("[2] ALLNET50");
            System.out.println("[3] ALLNET99");
            System.out.println("[4] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Enter a choice: ");
            switch (choice) {
                case 1 -> promoDetailsMenu("ALLNET20", "Unli all-net calls & texts + 100MB data, valid for 1 day.");
                case 2 -> promoDetailsMenu("ALLNET50", "Unli all-net calls & texts + 500MB data, valid for 3 days.");
                case 3 -> promoDetailsMenu("ALLNET99", "Unli all-net calls & texts + 1GB data, valid for 7 days.");
                case 4 -> backToMain = true;
                case 0 -> shouldExit = true;
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void promoDetailsMenu(String promoName, String description) {
        while (!shouldExit) {
            clearScreen();
            System.out.println("\t*** " + promoName + " Promo ***");
            System.out.println("-> " + description);
            System.out.println("    [1] Subscribe");
            System.out.println("    [2] Exit");

            int choice = getInput("Enter a choice: ");
            switch (choice) {
                case 1 -> {
                    System.out.println("You are now subscribed to " + promoName);
                    shouldExit = true;
                }
                case 2 -> shouldExit = true;
                default -> {
                    System.out.println("Invalid choice. Please try again.");
                    System.out.print("Press Enter to continue...");
                    scanner.nextLine();
                }
            }
        }
    }

    public static int getInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}