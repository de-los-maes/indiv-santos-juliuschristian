package com.joysistvi.s05.discussion;

public class IfStatement {

    public static void main(String[] args) {
        /* long cut
        int grade = 75;

        if (grade >= 90 && grade <= 100) {
            System.out.println("A");
        } else if (grade >= 80 && grade <= 89) {
            System.out.println("B");
        } else if (grade >= 75 && grade <= 79) {
            System.out.println("C");
        } else {
            System.out.println("F");
        }
        */

        int grade = 70;
        //short cut / code minimization/ efficient
        String remark = "";

        if (grade >= 90) {
            remark = ("A");
        } else if (grade >= 80) {
            remark = ("B");
        } else if (grade >= 75) {
            remark = ("C");
        } else {
            remark = ("F");
        }

        System.out.println("Remark: " + remark);









        /*
        int num = 12, num2 = 24;

        int max = (num > num2) ? num : num2;
        System.out.println(max);

        int x = 0;

//        String result = (x > 0) ? "Positive" : "Negative";
//
//        System.out.println(result + " Number");

        String result = "";
        if (x > 0) {
            result = ("Positive");
        } else {
            result = ("Negative");
        }
        System.out.println(result + " Number");

        /* simple if
        int num = 50, num2 = 51;
        int x;
        if (num > num2) {
            x = num;
        } else {
            x = num2;
        }


        System.out.println(x);

         */
    }
}
