package com.joysistvi.s14;

public class BankAccount {

    private String ownerName;
    private  double balance;

    public BankAccount(String ownerName, double initialBalance){
            this.ownerName = ownerName;
            this.balance = initialBalance;
            initialBalance = 0;
    }

    public String getOwnerName(){
        return ownerName;
    }

    public double getBalance(){
        return balance;
    }

    protected void setBalance(double balance){
        this.balance = balance;
    }

    public void deposit (double amount){
        if(amount > 0 ){
            balance += amount;
        }
    }

    public void withdraw(double amount){
        if(amount > 0 && amount <= balance){
            balance -= amount;
        }
    }



}
