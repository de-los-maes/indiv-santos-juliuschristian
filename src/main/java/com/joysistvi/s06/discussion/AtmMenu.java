package com.joysistvi.s06.discussion;

import java.sql.SQLOutput;
import java.util.Scanner;

public class AtmMenu {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("*** ATM MENU ***");
        System.out.println("1. Check Balance");
        System.out.println("2. withdraw");
        System.out.println("3. Deposit");
        System.out.println("0. Exit");

        System.out.println("Enter your choice: ");
        int choice = scanner.nextInt();

        //modern switch
        String message = switch (choice){
            case 1 -> "Check balance selected";
            case 2 -> "Withdraw selected";
            case 3 -> "Deposit selected";
            case 0 -> "Exiting.... Thank you.";
            default -> "Invalid Option";
        };

        System.out.println(message);
    }
}
