package com.joysistvi.s03.discussion;

public class ArithmeticOperator {
    public static void main(String[] args) {
        //+ - * / % modulu/modulus
        //concat

        int x = 20;
        int y = 45;
        int sum = x + y;

        System.out.println("Sum = " + (x + y));
        System.out.println("Sum = " + sum);

        System.out.println(x + y);
        System.out.println(x - y);
        System.out.println(x * y);
        System.out.println(y / x);
        System.out.println(y % x);

        //print formatted
        /*
            %s -> string
            %d > integer
            %f > floating-point
         */
        String name = "JC";
            int age = 23;
            float grade = 70.56565f;

        System.out.printf("Hi %s, age %d, grade: %.1f" , name, age, grade);

    }
}
