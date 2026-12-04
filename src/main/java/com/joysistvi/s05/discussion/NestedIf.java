package com.joysistvi.s05.discussion;

public class NestedIf {

    public static void main(String[] args) {
        // Program that identifies the equivalent remarks of a grade
        int grade = -75;

        String remark = "";

        if (grade < 0 || grade > 100){
            System.out.println("Invalid Grade");
            return;
        }

        if (grade >= 90) { // 90 - 100
            remark = "A";
        } else if (grade > 80) { // 80 - 89
            remark = "B";
        } else if (grade >= 75) { // 75 - 79
            remark = "C";
        } else {
            remark = "F"; // 74 below
        }
        System.out.println("Remark: " + remark);


        /*
        //Guard Clause / Early Exit
        int grade = -75;

        String remark = "";

        //Nested if statement

        if (grade >= 0 && grade <= 100) { //outer if

            //inner if
            if (grade >= 90) { // 90 - 100
                remark = "A";
            } else if (grade > 80) { // 80 - 89
                remark = "B";
            } else if (grade >= 75) { // 75 - 79
                remark = "C";
            } else {
                remark = "F"; // 74 below
            }
            System.out.println("Remark: " + remark);
        } else {
            System.out.println("Invalid Grade");
        }*/
    }
}
