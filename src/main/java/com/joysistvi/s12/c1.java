package com.joysistvi.s12;

public class c1 {
    public static void main(String[] args) {

        double avg = calculateAverage(70,70,80);
        boolean passed = isPassing(avg);

        System.out.println("Average: " + avg);
        if(passed){
            System.out.println("Passed");
        }else {
            System.out.println("Failed");
        }


    }

    static double calculateAverage(int a , int b, int c){
        return (a + b + c) /3.0;
    }

    static boolean isPassing(double average){
        return average >= 75.0;
    }
}
