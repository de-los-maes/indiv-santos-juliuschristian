package com.joysistvi.s02.activity;

public class DataType_Activity {

    public static void main(String[] args) {
        boolean isPresent = true;
        char pesoSign = '₱'; //Philippine Peso Sign
        byte riceMeal = 65; //Usual cost of 1 rice meal in the Philippines
        short allowance = 200; //Developer's daily allowance
        int phPopulation = 118_100_000; //Population of the Philippines as of 2026
        long phDebt = 19_660_000_00000L; //Total Philippine Debt as of 2026
        float pesoDollar = 63.78F; //Dollar to Peso Exchange as of December 2026
        double h2oMolSz = 0.00000028; //The Size of Water molecule in millimeter
        String fullName = "Julius Christian N. Santos"; //Developers Full Name

        System.out.println("==============================================================");
        System.out.println("                    JAVA DATA TYPES ACTIVITY                  ");
        System.out.println("==============================================================");
        System.out.println("Full Name (String)             : " + fullName);
        System.out.println("Present Today (boolean)        : " + isPresent);
        System.out.println("Peso Sign (char)               : " + pesoSign);
        System.out.println("Allowance (short)              : " + pesoSign + allowance);
        System.out.println("Rice Meal (byte)               : " + pesoSign + riceMeal);
        System.out.println("Dollar to Peso Exchange (float): " + pesoSign + pesoDollar);
        System.out.println("Philippine's Debt (long)       : " + pesoSign + phDebt);
        System.out.println("Philippine Population (int)    : " + phPopulation);
        System.out.println("H20 Molecule Size (double)     : " + h2oMolSz + "mm");

    }
}
