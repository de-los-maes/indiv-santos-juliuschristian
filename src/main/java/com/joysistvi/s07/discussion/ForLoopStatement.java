package com.joysistvi.s07.discussion;

public class ForLoopStatement {

    public static void main(String[] args) {

        // Program that computes the sum of the two numbers from 1 to 10

        int sum = 0; // variable that will store the sum
        // It starts at 0 and is declared OUTSIDE teh loop so it keeps its value
        for (int i = 10; i >= 1; i--) {
            System.out.println(i + ". Hindi na po ako uulit");
            // Add the current value of i to the sum
            // sum = sum + 1;
            sum += i;
            // i = i -> sum = 1
            // i = 2 -> sum = 3
            // i = 3 -> sum = 6 ..... and so on

        }

        // This line is OUTSIDE the loop, so it runs only once, after the loop ends
//        System.out.println("Sum: " + sum);
    }
}
