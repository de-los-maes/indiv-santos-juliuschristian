package com.joysistvi.s08.activity;

import java.util.Scanner;

public class SingleDimensionalArray_Activity {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numbers = new int[5];
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
            sum += numbers[i];
        }

        int highest = numbers[0];
        int lowest = numbers[0];

        System.out.print("\nNumbers entered: ");
        for (int number : numbers) {
            System.out.print(number + " ");
            if (number > highest) {
                highest = number;
            }
            if (number < lowest) {
                lowest = number;
            }
        }

        double average = (double) sum / numbers.length;

        System.out.println("\nSum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Highest number: " + highest);
        System.out.println("Lowest number: " + lowest);
    }
}