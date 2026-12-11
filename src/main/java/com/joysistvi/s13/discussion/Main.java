package com.joysistvi.s13.discussion;

public class Main {

    public static void main(String[] args) {
        Ballpen ballpen = new Ballpen("Pilot", "Black", 0.5, 15);
        System.out.println(ballpen);

        /*
        ballpen.setBrand("Pilot");
        ballpen.setColor("Black");
        ballpen.setPointSize(0.5);
        ballpen.setWeightInGrams(15);

        System.out.println("Brand: " + ballpen.getBrand());
        System.out.println("Color:" + ballpen.getColor());
        System.out.println("Point: " + ballpen.getPointSize() + " mm");
        System.out.println("Weight: " + ballpen.getWeightInGrams() + " grams");
         */
    }
}
