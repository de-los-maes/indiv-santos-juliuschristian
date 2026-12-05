package com.joysistvi.s07.activity;

public class MultiplicationTablesNested_Activity {

    public static void main(String[] args) {
        for (int numbers = 1; numbers <= 10; numbers++) {
            //Numbers will be used as numbers for equation
            System.out.println(""); //Provide space between each table
            System.out.println("Multiplication Table of " + numbers);
            //Label each table accordingly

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