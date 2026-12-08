package com.joysistvi.s10.discussion;

import java.util.Scanner;

public class LoginProgram {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String registeredEmail = "jcns@gmail.com";
        String registeredPassword = "Araymo000!";
        String email;
        String password;
        int maxAttempts = 5;
        int attempts = 0;
        boolean isLoggedIn = false;

        do {
            attempts++;
            System.out.println("=== LOGIN ===");

            System.out.print("Enter Email: ");
            email = scanner.nextLine();
            System.out.print("Enter Password: ");
            password = scanner.nextLine();

            if (email.equals(registeredEmail) && password.equals(registeredPassword)) {
                isLoggedIn = true;
                System.out.println("Login successfully. Welcome to CodeGO");
            } else {
                int remaining = maxAttempts - attempts;
                if (remaining > 0) {
                    System.out.println("Invalid Email or Password. " + remaining + " attempt(s) left.\n");
                } else {
                    System.out.println("Account locked / Maximum attempts reached. Please try again later.");
                }
            }
        } while (!isLoggedIn && attempts < maxAttempts);

        scanner.close();
    }
}
