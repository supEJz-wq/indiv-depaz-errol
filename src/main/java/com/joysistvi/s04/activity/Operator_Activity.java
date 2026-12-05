package com.joysistvi.s04.activity;

public class Operator_Activity {

    public static void main(String[] args) {


        int age = 18;
        boolean hasValidID = true;
        //AND
        boolean allowedToEnterEvent = (age >= 18) && hasValidID;

        //OR
        boolean isWeekend = false;
        boolean isHoliday = true;
        boolean noClassesToday = isWeekend || isHoliday;

        //Ternary Operator
        int score = 75;
        String examResult = (score >= 75) ? "Passed" : "Failed";

        int num1 = 45;
        int num2 = 20;

        int largeNumber = (num1 > num2) ? num1 : num2;

        System.out.println("===========================================");
        System.out.println("  LOGICAL & TERNARY OPERATORS ACTIVITY");
        System.out.println("===========================================");
        System.out.println("Allowed to enter event : " + allowedToEnterEvent);
        System.out.println("No classes today       : " + noClassesToday);
        System.out.println("Exam Result            : " + examResult);
        System.out.println("Larger Number          : " + largeNumber);
        System.out.println("===========================================");



    }
}
