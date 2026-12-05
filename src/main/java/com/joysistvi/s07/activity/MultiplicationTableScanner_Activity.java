package com.joysistvi.s07.activity;

import java.util.Scanner;

public class MultiplicationTableScanner_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Select a Multiplication Table: ");
        int userInput = scanner.nextInt();

        for (int numbers = userInput; numbers <= userInput; numbers++) {
            //Users input will be used as numbers for equation
            System.out.println("Multiplication Table of " + userInput);

            for (int multiplier = 1; multiplier <= 10; multiplier++) {
                //Then it will be multiplied to the range of the multiplier

                int product = (numbers * multiplier);
                // multiplication equation

                System.out.println(numbers + " x " + multiplier + " = " + product);
                //Prints the multiplication table
            }
        }
    }
}