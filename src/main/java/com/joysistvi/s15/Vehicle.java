package com.joysistvi.s15;

public class Vehicle {

    private String brand;
    private String color;
    private double weightKg;

    public Vehicle(String brand, String color, double weightKg){
        setBrand(brand);
        setColor(color);
        setWeightKg(weightKg);
    }

    public String getBrand(){
        return brand;
    }

    public void setBrand(String brand){
        if(brand != null && !brand.isBlank()){
            this.brand = brand.trim();
        }
    }

    public String getColor(){
        return color;
    }

    public void setColor(String color){
        if(color != null && !color.isBlank()){
            this.color = color.trim();
        }
    }

    public double getWeightKg(){
        return weightKg;
    }

    public void setWeightKg(double weightKg){
        if(weightKg > 0 ){
            this.weightKg = weightKg;
        }
    }

    public void drive(){
        System.out.println("Driving a vehicle.");
    }

    public void drive(String destination){
        System.out.println("Driving to " + destination + "in a vehicle.");
    }






}
