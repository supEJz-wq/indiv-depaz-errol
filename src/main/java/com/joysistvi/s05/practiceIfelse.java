package com.joysistvi.s05;

public class practiceIfelse {
    public static void main(String[] args) {

        int age = 65;
        boolean isMatine = false;

        double price = 12.0;

        if(age <= 12){
            price -= 4.0;

        } else if (age >= 32){

            price -= 3.0;
        } if(isMatine){
            price -= 2.0;

        }if(price < 0.0){
            price = 0.0;
        }

                System.out.println("Ticket price: $" + price);

    }
}
