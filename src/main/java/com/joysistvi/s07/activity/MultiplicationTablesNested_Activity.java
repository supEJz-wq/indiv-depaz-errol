package com.joysistvi.s07.activity;

import java.util.Scanner;

public class MultiplicationTablesNested_Activity {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter which multiplication table to display: " );
        int tableNumber = scanner.nextInt();

       for( int table = tableNumber; table <= tableNumber; table++) {
           System.out.println("Multiplication Table of " + table);

           for (int multiplier = 1 ; multiplier <= 10; multiplier++){
               System.out.println(table + " x " + multiplier + " = " + (table * multiplier));
           }

       }

        scanner.close();

    }
}
