package com.joysistvi.s14.activity;

public class Marker extends  Pen{

    private  boolean permanent;

    public Marker (String brand, String color, double weightInGrams , boolean permanent){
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
        return super.toString() + ", Type: Marker, Permanent Status: " + isPermanent + "mm";
    }



}
