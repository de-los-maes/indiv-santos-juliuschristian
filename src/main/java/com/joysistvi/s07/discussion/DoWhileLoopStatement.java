package com.joysistvi.s07.discussion;

import java.util.Scanner;

public class DoWhileLoopStatement {

    public static void main(String[] args) {

        int choice;
        do {
            Scanner scanner = new Scanner(System.in);

            System.out.println("*** ATM MENU ***");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("0. Exit");

            System.out.println("Enter your choice: ");
            choice = scanner.nextInt();

            //modern switch
            String message = switch (choice){
                case 1 -> "Check balance selected";
                case 2 -> "Withdraw selected";
                case 3 -> "Deposit selected";
                case 0 -> "Exiting.... Thank you.";
                default -> "Invalid Option";
            };

            System.out.println(message);
        } while (choice != 0);
    }
}
