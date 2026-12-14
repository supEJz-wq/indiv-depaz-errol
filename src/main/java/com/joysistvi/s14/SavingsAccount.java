package com.joysistvi.s14;

public class SavingsAccount extends BankAccount {

    private double interestRate;
    private double withdrawLimit = 500.0;

    public SavingsAccount(String ownerName ,double balance , double interestRate){
        super(ownerName, balance);
        this.interestRate = interestRate;
    }

    public void applyInterest(){
        double interest  = getBalance() * interestRate;
        setBalance(getBalance() + interest);
    }

    @Override
    public void withdraw(double amount){
        if(amount > withdrawLimit){
            System.out.println("Withdrawal failed: exceeds limit of " + withdrawLimit);
            return;
        }
        super.withdraw(amount);
    }

}
