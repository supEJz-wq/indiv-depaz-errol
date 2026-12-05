package com.joysistvi.s07.activity;
import  java.util.Scanner;
public class MultiplicationTableScanner_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter ka ng gusto mong multiplication table ya: ");
        int tableNumber = scanner.nextInt();

        System.out.println("Multiplication Table of " + tableNumber);

        int multiplier = 1;
        do{
            System.out.println(tableNumber + " x " + multiplier + " = " + (tableNumber * multiplier) );
            multiplier++;
        }while (multiplier <= 10);

        scanner.close();

    }
}
