package com.joysistvi.s16.activity;

import com.joysistvi.s16.activity.Pen;

public class Marker extends Pen implements Refillable,Clickable  {

    private  boolean permanent;

    public Marker(String brand, String color, double weightInGrams , boolean permanent){
            super(brand, color,weightInGrams);
            setPermanent(permanent);
    }

    public boolean Ispermanent(){
        return permanent;
    }

    public void setPermanent(boolean permanent){
            this.permanent = permanent;
    }

    @Override
    public void write(){
        System.out.println("Writing boldly with a marker. ");
    }

    @Override
    public String toString(){
        String isPermanent = permanent ? "Yes" : "No";
        return "Type: Marker\n"
                + super.toString() + "\n"
                + "Permanent: " + (permanent ? "Yes" : "No");
    }


    @Override
    public void refill() {
        System.out.println("Refilling the marker ink.");
    }

    @Override
    public void click() {
        System.out.println("Removing the marker cap.");
    }

    @Override
    public void prepareToWrite() {
        System.out.println("Sharpening the pencil.");
    }



}
