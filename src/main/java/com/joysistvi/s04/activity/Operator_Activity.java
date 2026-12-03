package com.joysistvi.s04.activity;

public class Operator_Activity {

    public static void main(String[] args) {
        int age = 23;
        boolean hasValidID = true;
        boolean canEnterEvent = (age >+18) && hasValidID;

        boolean isWeekend = false;
        boolean isHoliday = true;
        boolean isNoCT = isWeekend || isHoliday;

        int score = 82;
        String examResult = (score >= 75) ? "Passed" : "Failed";

        int num = 45;
        int num2 = 78;
        int lNum = (num > num2) ? num : num2;

        String accessStatus = canEnterEvent ? "Allowed to enter event" : "Not allowed to enter event";
        String classStatus = isNoCT ? "No classes today" : "Classes are regular today";

        System.out.println("==================================================");
        System.out.println("        JAVA OPERATORS ACTIVITY DASHBOARD         ");
        System.out.println("==================================================");
        System.out.println();
        System.out.println("[1] EVENT ACCESS CHECK (Logical AND &&)");
        System.out.println("    Age              : " + age);
        System.out.println("    Has Valid ID     : " + hasValidID);
        System.out.println("    Access Status    : " + accessStatus);
        System.out.println();
        System.out.println("[2] CLASS SCHEDULE CHECK (Logical OR ||)");
        System.out.println("    Is Weekend       : " + isWeekend);
        System.out.println("    Is Holiday       : " + isHoliday);
        System.out.println("    Class Status     : " + classStatus);
        System.out.println();
        System.out.println("[3] EXAM EVALUATION (Ternary Operator ? :)");
        System.out.println("    Student Score    : " + score);
        System.out.println("    Final Remark     : " + examResult);
        System.out.println();
        System.out.println("[4] NUMBER COMPARISON (Ternary Operator ? :)");
        System.out.println("    First Number     : " + num);
        System.out.println("    Second Number    : " + num2);
        System.out.println("    Larger Number    : " + lNum);
        System.out.println();
        System.out.println("==================================================");


    }
}
