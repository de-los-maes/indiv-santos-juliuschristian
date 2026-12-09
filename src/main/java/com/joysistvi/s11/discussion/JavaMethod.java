package com.joysistvi.s11.discussion;

public class JavaMethod {

    // syntax

    /*
        return
     */
    public static void main(String[] args) {
        greet("winter");
//        int result = sum(85,89,91);
//        System.out.println(result);
        System.out.println(sum(85,89,91));
    }
    static void greet(String name){
        System.out.println("Hello " + name);
    }
    static void print(String wordToPrint) {
        System.out.println(wordToPrint);
    }
    //does a task and return a value
    static int sum(int a, int b, int c) {
        return a + b + c;
    }
}
