package com.joysistvi.s12.discussion;

public class Main {

    public static void main(String[] args) {
        Laptop laptop = new Laptop(); //Instantiating an object of laptop class
        laptop.brand = "Toshiba";
        laptop.color = "Candy Red";
        laptop.cpu = "i7-4510u";
        laptop.ramInGb = 16;
        laptop.weightInKg = 1.8f;

        laptop.browse();
        laptop.editVideos();
        laptop.watchMovie();
        laptop.playGames();
        laptop.storeFiles();

        Laptop laptop2 = new Laptop();
        laptop2.brand = "Lenovo";
        laptop2.color = "Black";
        laptop2.weightInKg = 1.5F;
        laptop2.ramInGb = 16;
        laptop2.cpu = "Ryzen 7";

        laptop2.editVideos();
        laptop2.playGames();
        laptop2.storeFiles();

        Laptop laptop3 = new Laptop();
        laptop3.brand = "Fugitsu";
        laptop3.color = "Black";
        laptop3.weightInKg = 1.4F;
        laptop3.ramInGb = 32;
        laptop3.cpu = "i9";

        laptop3.browse();
        laptop3.editVideos();
        laptop3.watchMovie();
        laptop3.playGames();
        laptop3.storeFiles();
    }
}
