package com.joysistvi.s14.activity;

public class Ballpen extends Pen{

    private double pointSize;

    public Ballpen(String brand , String color , double weightInGrams , double pointSize){
        super(brand, color, weightInGrams);
        this.pointSize = pointSize;
    }

    public double getPointSize(){
        return pointSize;
    }

    public void setPointSize(double pointSize){
        if(pointSize > 0 ){
            this.pointSize = pointSize;
        }
    }

    @Override
        public void write(){
        System.out.println("Writing smoothly with a ballpen.");
    }

    @Override
    public String toString() {
        return super.toString() + ", Type: Ballpen, Point Size: " +pointSize + "mm";
    }

}
