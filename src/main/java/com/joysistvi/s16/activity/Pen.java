package com.joysistvi.s16.activity;

public abstract class Pen {

    private String brand;
    private String color;
    private double weightInGrams;

    public Pen(String brand , String color, double weightInGrams){
        this.brand = brand;
        this.color = color;
        this.weightInGrams = weightInGrams;
    }

    public String getBrand(){
        return brand;
    }

    public void setBrand(String brand){
        if (brand != null && !brand.isBlank()){
            this.brand = brand;
        }
    }


    public String getcolor (){
        return color;
    }

    public void setColor (String color){
        if(color != null && !color.isBlank()){
            this.color = color;
        }
    }

    public double getWeightInGrams(){
        return weightInGrams;
    }

    public void setWeightInGrams(double weightInGrams){
        if(weightInGrams >= 0 ){
            this.weightInGrams = weightInGrams;
        }
    }

    public abstract void write();

    public String toString(){
        return "Brand: " + brand + "\n"
                + "Color: " + color + "\n"
                + "Weight in Grams: " + weightInGrams;
    }



    public void prepareToWrite() {
        System.out.println("Preparing the pen to write.");
    }

    public void write(String text){
        System.out.println("Writing \"" + text + "\" with a pen.");
    }

    public void write(String text, String inkColor) {
        System.out.println("Writing \"" + text + "\" in " + inkColor + " ink with a pen.");
    }

    public void store(){
        System.out.println("Storing the pen in the pencil case.");
    }


}
