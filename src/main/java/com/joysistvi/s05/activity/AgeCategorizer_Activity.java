package com.joysistvi.s05.activity;

import java.sql.SQLOutput;

public class AgeCategorizer_Activity {

    public static void main(String[] args) {

        int age = 23;
        String cat = "";

        if (age < 0 || age > 100){
            System.out.println("Invalid Age");
            return;
        }

        if (age >= 60){
            cat = ("Senior");
        } else if (age >= 30) {
            cat = ("Adult");
        } else if (age >= 20) {
            cat = ("Young Adult");
        } else if (age >= 13) {
            cat = ("Teenager");
        } else if (age >= 3) {
            cat = ("Child");
        } else {
            cat = ("Baby");
        }

        boolean hasSeniorId = true;

        if (hasSeniorId){

        }

        System.out.println("=========================================");
        System.out.println("\t\tAGE CATEGORIZER ACTIVITY\t");
        System.out.println("=========================================");
        System.out.println("Age      : " + age);
        System.out.println("Category : " + cat);
        System.out.println("=========================================");

    }
}
