package com.joysistvi.s12;

public class BankAccount {
    private String accountHolder;
    private double balance;


    public static void main(String[] args) {

        BankAccount account = new BankAccount("Errol", 100.0);

        account.withdraw(150.0);
        account.printSummary();
    }


    public BankAccount(String accountHolder, double initialBalance){
        this.accountHolder =accountHolder;
        if(initialBalance < 0 ){
            this.balance = 0.0;
            System.out.println("low");
        }else {
            this.balance = initialBalance;
        }
    }

    public void deposit(double amount){

        if(amount > 0 ){
            balance += amount;
            System.out.println("Deposit: " + amount);
        }else{
            System.out.println("Invalid Deposit");
        }
    }

    public void withdraw(double amount){

        if(amount > 0  && amount <= balance){
            balance -= amount;
            System.out.println("Success! " + "Withdraw: " + amount);
        }else {
            System.out.println("insufficient funds");
        }
    }

    public void printSummary(){

        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: " + balance );
    }


}
