package com.joysistvi.s16.activity;

import com.joysistvi.s16.activity.Pen;

import java.sql.Ref;

public class Ballpen extends Pen implements Refillable,Clickable {

    double pointSize;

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
        return "Type: Ballpen\n"
                + super.toString() + "\n"
                + "Point Size: " + pointSize;
    }

    @Override
    public void refill() {
        System.out.println("Replacing the ballpen ink refill.");
    }

    @Override
    public void click() {
        System.out.println(CLICK_SOUND + " The ballpen tip comes out.");
    }

    @Override
    public void prepareToWrite() {
        System.out.println("Clicking the ballpen to extend the tip.");
    }
    









}



