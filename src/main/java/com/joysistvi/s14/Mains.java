package com.joysistvi.s14;

public class Mains {
    public static void main(String[] args) {
        SavingsAccount saveAccount = new SavingsAccount("errol" , 1000, 0.5);

        saveAccount.withdraw(400.0);
        System.out.println("After withdraw: " + saveAccount.getBalance());

        saveAccount.applyInterest();
        System.out.println("After interest: " + saveAccount.getBalance());

        System.out.println("Current balance after interest: " + saveAccount.getBalance());


    }
}
