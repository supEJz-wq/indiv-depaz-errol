package com.joysistvi.s14;

public class Animal {
    private String name;
    private int ageInMonths;

    public Animal(String name , int ageInMonths){
        this.name = name;
        this.ageInMonths = ageInMonths;
    }

    public String getName(){
        return name;
    }

    void eat(){
        System.out.println(name + " is eating");
    }

    void makeSound(){
        System.out.println(name + " make a sound");
    }

}

