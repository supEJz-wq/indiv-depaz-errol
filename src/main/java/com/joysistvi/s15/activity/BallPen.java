package com.joysistvi.s15.activity;

import com.joysistvi.s15.activity.Pen;

public class BallPen extends Pen {

    double pointSize;

    public BallPen(String brand , String color , double weightInGrams , double pointSize){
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
        public void refill(){
        System.out.println("Replacing the ballpen ink refill.");
    }

    @Override
    public void prepareToWrite(){
        System.out.println("Clicking the ballpen to extend the tip.");
    }
}
