package com.joysistvi.s10.discussion;
import java.util.Scanner;
public class StringClass {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String registeredEmail = "erroldepaz@email.com";
        String registeredPassword = "errol123";

        int maxAttempts = 3;
        boolean loggedIn = false;

        System.out.println("=== LOGIN ===");

        for(int attempt = 1; attempt <= maxAttempts; attempt++){
            System.out.println("Enter Email: ");
            String email = scanner.nextLine();

            System.out.println("Enter Password: ");
            String password = scanner.nextLine();

            if(email.equals(registeredEmail) && password.equals(registeredPassword)){
                System.out.println("Login succesful ");
                loggedIn = true;
                break;
            }
            else{
                int remaining = maxAttempts - attempt;
                System.out.println("Invalid email or password.");
                if(remaining > 0 ){
                    System.out.println("Attempts Remaining: " + remaining);
                }
            }
        }

        if (!loggedIn){
            System.out.println("\nMaximum login attempts reached. Access denied.");
        }
    }
}
