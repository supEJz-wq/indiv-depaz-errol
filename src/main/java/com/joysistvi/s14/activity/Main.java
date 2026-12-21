package com.joysistvi.s14.activity;

public class Main {

    public static void main(String[] args) {

        Ballpen ballpen = new Ballpen("Pilot", "Black", 20.0, 1.0 );
        Marker marker = new Marker("HmB" , "Red" , 35.0,true);
        Pencil pencil = new Pencil("Monggo", "Black", 10.0,"2b");


        System.out.println("=== Ballpen ===");
        System.out.println(ballpen);
        ballpen.write();

        System.out.println("");

        System.out.println("=== Marker ===");
        System.out.println("Type: " + "Marker ");
        System.out.println("Brand: " + marker.getBrand());
        System.out.println("Color: " + marker.getColor());
        System.out.println("Weight in Grams: " + marker.getWeightInGrams());
        System.out.println("Permanent: " + (marker.isPermanent() ? "Yes" : "No"));
        marker.write();

        System.out.println("");

        System.out.println("=== Pencil ===");
        System.out.println("Type: " + "Pencil");
        System.out.println("Brand: " + pencil.getBrand());
        System.out.println("Color: " + pencil.getColor());
        System.out.println("Weight in Grams: " + pencil.getWeightInGrams());
        System.out.println("Hardness: " + pencil.getHardness());
        pencil.write();

    }
}
