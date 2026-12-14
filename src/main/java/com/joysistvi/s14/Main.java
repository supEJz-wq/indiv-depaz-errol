package com.joysistvi.s14;

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog("Lajot" , 20);
        dog.eat();
        dog.makeSound();

        dog.breed = "badap";
        System.out.println("lala " + dog.getName() +dog.breed);
    }
}
