package com.joysistvi.s15.activity;

import com.joysistvi.s15.activity.Ballpen;
import com.joysistvi.s15.activity.Marker;
import com.joysistvi.s15.activity.Pencil;

public class Main {

    public static void testPen(Pen pen){
        System.out.println(pen);
        pen.write();
        pen.refill();
        pen.prepareToWrite();
    }
    public static void main(String[] args) {

        Pen pen = new Pen("Generic", "Blue" , 18.0);
        Ballpen ballpen = new Ballpen("Pilot", "Black", 20.0, 1.0 );
        Marker marker = new Marker("Pentel" , "Red" , 35.0,true);
        Pencil pencil = new Pencil("Monggo", "Black", 10.0,"2b");
        Pen writingDemo = new Ballpen("Pilot" , "Black", 20.0,1.0);


        System.out.println("=== Pen ===");
        testPen(pen);

        System.out.println("");

        System.out.println("=== Ballpen ===");
        testPen(ballpen);

        System.out.println("");

        System.out.println("=== Marker ===");
        testPen(marker);

        System.out.println("");

        System.out.println("=== Pencil ===");
        testPen(pencil);

        System.out.println("");

        System.out.println("=== Overloading ===");
        writingDemo.write("Hello");
        writingDemo.write("Hello" , "Blue");

    }
}
