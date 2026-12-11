package com.joysistvi.s12;
import java.util.Scanner;
public class atmMenuMethod {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // displayMenu();
        //displayReceipt("pogi" , 500);
        //displayAccess();
        System.out.print("put grades: ");
        int grade  = scanner.nextInt();

        String remark = getRemark(grade);
        System.out.println("Grades: " + grade);
        System.out.println("Remark: " + remark);
    }

    static void displayMenu(){
        System.out.println("*** ATM MENU ***");
        System.out.println("1. Check Balance");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.println("0. Exit");
    }

    static void displayReceipt(String buyer, double amount){
        System.out.println("Receipt");
        System.out.println("buyer: " + buyer);
        System.out.println("Amount: " + amount);
    }

    static void displayAccess(){
        String role = "";
        if (role.equalsIgnoreCase("ADMIN")){
            System.out.println("Full access: manage users and activities");
        } else {
            System.out.println("Limited access only.");
        }
    }

    static String getAccess() {
        String role = "";
        if (role.equalsIgnoreCase("ADMIN")){
            return "Full access: manage users and activities";
        } else {
            return "Limited access only.";
        }
    }

    static String getRemark(int grade){
        String remark = "";

        if (grade >= 90) { // 90 - 100
            remark = "A";
        } else if (grade > 80){ // 80 - 89
            remark = "B";
        } else if (grade >= 75) { // 75 - 79
            remark = "C";
        } else {
            remark = "F"; // 74 below
        }
        return remark;

    }

}
