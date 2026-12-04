package com.joysistvi.s04;

public class Operator_Activity {

    public static void main(String[] args) {

        int age = 20;
        boolean hasValidID = true;

        boolean allowedToEnter = (age >= 18) && hasValidID;

        boolean isWeekend = false;
        boolean isHoliday = true;
        boolean noClassesToday = isHoliday || isWeekend;

        int score = 85;
        String examResult = (score >= 85) ? "Passed" : "Failed";

        int num1 = 25;
        int num2 = 45;
        int largerNumber = (num1 > num2) ? num1 : num2;




        System.out.println("====================================================");
        System.out.println("          LOGICAL & TERNARY OPERATORS ACTIVITY");
        System.out.println("====================================================");
        System.out.println("Allowed to enter event : " + allowedToEnter);
        System.out.println("No classes today       : " + noClassesToday);
        System.out.println("Exam Result            : " + examResult);
        System.out.println("Larger Number          : " + largerNumber);
        System.out.println("====================================================");




    }
}
