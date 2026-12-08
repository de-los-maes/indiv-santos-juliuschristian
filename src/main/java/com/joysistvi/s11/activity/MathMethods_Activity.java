package com.joysistvi.s11.activity;

public class MathMethods_Activity {
    public static void main(String[] args) {
        //Changes the given into absolute number
        int temperature = -15;
        System.out.println("Math.abs(): " + Math.abs(temperature));

        //Compares only two numbers and returns whichever is larger
        int scoreA = 88;
        int scoreB = 94;
        System.out.println("Math.max(): " + Math.max(scoreA, scoreB));

        //Compares only two numbers and returns whichever is smaller
        System.out.println("Math.min(): " + Math.min(scoreA, scoreB));

        //(base) raise to the power of the (exponent)
        double base = 2.0;
        double exponent = 3.0;
        System.out.println("Math.pow(): " + Math.pow(base, exponent));

        //Solve the square root of a positive number (N/A if negative)
        double area = 49.0;
        System.out.println("Math.sqrt(): " + Math.sqrt(area));

        //Rounds a decimal to the nearest whole number (0.5 and above rounds up)
        double grade = 89.6;
        System.out.println("Math.round(): " + Math.round(grade));

        //Always rounds UP regardless of decimal value
        double exactBoxes = 4.1456451;
        System.out.println("Math.ceil(): " + Math.ceil(exactBoxes));

        //Always rounds DOWN regardless of decimal value
        double exactHours = 3.14565442;
        System.out.println("Math.floor(): " + Math.floor(exactHours));

        //Generates a random decimal from 0.0 (inclusive) up to 1.0 (exclusive)
        double randomNum = Math.random();
        System.out.println("Math.random(): " + randomNum);

        //Computes Euler's number (e ≈ 2.718)(Irrational number) raised to the given power (e^2)
        //Interest, Population, Statistics
        double powerOfE = 3.0;
        System.out.println("Math.exp(): " + Math.exp(powerOfE));
    }
}