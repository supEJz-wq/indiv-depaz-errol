package com.joysistvi.s14.activity;

public class Pen {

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

    public void write() {
        System.out.println("Writing with a pen.");
    }

    public String toString(){
        return "Brand: " + brand + " Color: " + color + " Grams: " + weightInGrams;
    }


}
