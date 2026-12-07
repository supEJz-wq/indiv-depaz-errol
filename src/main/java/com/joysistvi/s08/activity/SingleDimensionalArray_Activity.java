package com.joysistvi.s08.activity;
import java.util.Scanner;
public class SingleDimensionalArray_Activity {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numbers = new int[5];

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        System.out.print("\nNumbers entered:");
        for (int num : numbers) {
            System.out.print(" " + num);
        }
        System.out.println();

        int sum = 0;
        int highest = numbers[0];
        int lowest = numbers[0];

        for (int num : numbers) {
            sum += num;

            if (num > highest) {
                highest = num;
            }
            if (num < lowest) {
                lowest = num;
            }
        }

        double average = (double) sum / numbers.length;

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Highest number: " + highest);
        System.out.println("Lowest number: " + lowest);

        scanner.close();
    }

}
