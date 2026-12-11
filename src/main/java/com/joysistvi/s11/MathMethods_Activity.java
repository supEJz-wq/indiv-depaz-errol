package com.joysistvi.s11;

public class MathMethods_Activity {
    public static void main(String[] args) {

        // 1. Math.abs() - Returns the positive value of a number
        int number1 = -15;
        System.out.println("1. Math.abs(): " + Math.abs(number1));

        // 2. Math.max() - Returns the bigger number
        int number2 = Math.max(25, 40);
        System.out.println("2. Math.max(): " + number2);

        // 3. Math.min() - Returns the smaller number
        int number3 = Math.min(25, 40);
        System.out.println("3. Math.min(): " + number3);

        // 4. Math.pow() - Raises a number to a power
        double number4 = Math.pow(3, 2);
        System.out.println("4. Math.pow(): " + number4);

        // 5. Math.sqrt() - Gets the square root
        double number5 = Math.sqrt(40);
        System.out.println("5. Math.sqrt(): " + number5);

        // 6. Math.round() - Rounds to the nearest whole number
        long number6 = Math.round(8.5);
        System.out.println("6. Math.round(): " + number6);

        // 7. Math.ceil() - Rounds up to the next whole number
        double number7 = Math.ceil(2.01);
        System.out.println("7. Math.ceil(): " + number7);

        // 8. Math.floor() - Rounds down to the previous whole number
        double number8 = Math.floor(52.0);
        System.out.println("8. Math.floor(): " + number8);

        // 9. Math.random() - Generates a random number from 1 to 10
        int number9 = (int)(Math.random() * 10) + 1;
        System.out.println("9. Math.random(): " + number9);

        // 10. Math.exp() - Calculates e raised to a given power
        double number10 = Math.exp(2);
        System.out.println("10. Math.exp(): " + number10);
    }
}
