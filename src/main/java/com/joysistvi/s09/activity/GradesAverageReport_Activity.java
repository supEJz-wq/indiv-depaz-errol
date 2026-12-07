package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numStud = scanner.nextInt();

        System.out.print("Enter number of subjects: ");
        int numSub = scanner.nextInt();
        scanner.nextLine();

        String[] students = new String[numStud];
        String[] subjects = new String[numSub];
        double[][] grades = new double[numStud][numSub];

        System.out.println("\nEnter subject names:");
        for (int j = 0; j < numSub; j++) {
            System.out.print("Subject " + (j + 1) + ": ");
            subjects[j] = scanner.nextLine();
        }

        for (int i = 0; i < numStud; i++) {
            System.out.println("\nName of Student " + (i + 1) + ": ");
            System.out.println("");
            students[i] = scanner.nextLine();

            System.out.println("Enter grades for each subjects: ");
            for (int g = 0; g < numSub; g++) {
                System.out.println(subjects[g] + ": ");
                grades[i][g] = scanner.nextDouble();
            }
            scanner.nextLine();
        }

        double[] averages = new double[numStud];
        for (int i = 0; i < numStud; i++) {
            double sum = 0.0;
            for (int j = 0; j < numSub; j++) {
                sum += grades[i][j];
            }
            averages[i] = sum / numSub;
        }

        System.out.println("\nGrades Report");

        int studentColWidth = 9;
        int avgColWidth = 9;
        int[] subjectColWidths = new int[numSub];

        for (int j = 0; j < numSub; j++) {
            subjectColWidths[j] = Math.max(subjects[j].length() + 2, 11);
        }


        printBorder(studentColWidth, subjectColWidths, avgColWidth);


        System.out.printf("| %-" + (studentColWidth - 2) + "s ", "Student");
        for (int j = 0; j < numSub; j++) {
            System.out.printf("| %-" + (subjectColWidths[j] - 2) + "s ", subjects[j]);
        }
        System.out.printf("| %-" + (avgColWidth - 2) + "s |%n", "Average");


        printBorder(studentColWidth, subjectColWidths, avgColWidth);


        for (int i = 0; i < numStud; i++) {
            System.out.printf("| %-" + (studentColWidth - 2) + "s ", students[i]);
            for (int j = 0; j < numSub; j++) {
                double val = grades[i][j];
                if (val == Math.floor(val)) {
                    System.out.printf("| %-" + (subjectColWidths[j] - 2) + "d ", (int) val);
                } else {
                    System.out.printf("| %-" + (subjectColWidths[j] - 2) + ".2f ", val);
                }
            }
            System.out.printf("| %-" + (avgColWidth - 2) + ".2f |%n", averages[i]);
        }


        printBorder(studentColWidth, subjectColWidths, avgColWidth);

        scanner.close();
    }

    private static void printBorder(int studentColWidth, int[] subjectColWidths, int avgColWidth) {
        System.out.print("+");
        System.out.print("-".repeat(studentColWidth));
        for (int width : subjectColWidths) {
            System.out.print("+");
            System.out.print("-".repeat(width));
        }
        System.out.print("+");
        System.out.print("-".repeat(avgColWidth));
        System.out.println("+");
    }
}