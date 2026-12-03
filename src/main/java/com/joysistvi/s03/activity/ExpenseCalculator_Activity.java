package com.joysistvi.s03.activity;

public class ExpenseCalculator_Activity {
    public static void main(String[] args) {

        double income = 50000;
        double foodAllowance = 15000;
        double transportation = 2500;
        double rent = 4500;
        double utilityBill = 3500;

          double totalExpenses = foodAllowance + transportation + rent + utilityBill;
          double remainingBalance =   income - totalExpenses;
          double foodPercent = (foodAllowance / income) *100.0;
          double transportationPercent = (transportation / income) *100.0;
          double rentPercent = (rent / income) *100.0;
          double utilityBillPercent = (utilityBill / income) *100.0;

                System.out.println("==========================================");
                System.out.println("          MONTHLY EXPENSE BREAKDOWN");
                System.out.println("==========================================");
                System.out.printf("Total Income     : %.2f%n", income);
                System.out.println("------------------------------------------");
                System.out.printf("Food Allowance: %.1f%%%n" ,foodPercent);
                System.out.printf("Transportation: %.1f%%%n" , transportationPercent);
                System.out.printf("Rent: %.1f%%%n" , rentPercent);
                System.out.printf("Utility Bill: %.1f%%%n" , utilityBillPercent);
                System.out.println("------------------------------------------");
                System.out.printf("Remaining Balance: %.2f%n" , remainingBalance);


    }
}
