package com.joysistvi.s15.activity;

public class Marker extends Pen {

    private boolean permanent;

    public Marker(String brand, String color, double weightInGrams, boolean permanent) {
        super(brand, color, weightInGrams);
        this.permanent = permanent;
    }

    public boolean isPermanent() {
        return permanent;
    }

    public void setPermanent(boolean permanent) {
        this.permanent = permanent;
    }

    @Override
    public void write() {
        System.out.println("Writing boldly with a marker.");
    }

    public void refill() {
        System.out.println("Refilling the marker ink.");
    }

    public void prepareToWrite() {
        System.out.println("Removing the marker cap.");
    }

    public String toString() {
        String isPermanent = permanent ? "Yes" : "No";
        return "Type: Marker\n" + super.toString()
                + "\n" + "Permanent: " + isPermanent;
    }
}
