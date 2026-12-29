package com.joysistvi.recordingapp.cliview;

import com.joysistvi.recordingapp.config.ConsoleUtil;
import com.joysistvi.recordingapp.model.User;
import com.joysistvi.recordingapp.service.UserService;
import java.util.Scanner;

public class AuthView {

    private final UserService userService;
    private final Scanner scanner;

    public AuthView(UserService userService, Scanner scanner) {
        this.userService = userService;
        this.scanner = scanner;
    }

    // Returns the logged-in user, or null only when Exit is selected.
    public User handleAuthMenu() {
        while (true) {
            ConsoleUtil.clearScreen();
            System.out.println("\n=== RECORDING STUDIO ===");
            System.out.println("--- Authentication ---");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("0. Exit");

            int choice = promptForInt("Choose an option: ");
            switch (choice) {
                case 1:
                    User user = promptLogin();
                    if (user != null) {
                        return user;
                    }
                    pressEnterToContinue();
                    break;
                case 2:
                    promptRegister();
                    pressEnterToContinue();
                    break;
                case 0:
                    return null;
                default:
                    System.out.println("Invalid option. Please try again.");
                    pressEnterToContinue();
                    break;
            }
        }
    }

    public User promptLogin() {
        System.out.println("\n=== LOGIN ===");
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        User user = userService.login(username, password);
        if (user != null) {
            System.out.println("Welcome, " + user.getUsername() + " (" + user.getRole() + ")!");
        }
        return user;
    }

    public void promptRegister() {
        System.out.println("\n=== REGISTER ===");
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter password (at least 8 characters): ");
        String password = scanner.nextLine();

        boolean registered = userService.registerUser(username, password, email);
        if (registered) {
            System.out.println("Registration successful! Please log in.");
        } else {
            System.out.println("Registration failed. Please check your input.");
        }
    }

    private void pressEnterToContinue() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }

    private int promptForInt(String promptMessage) {
        while (true) {
            System.out.print(promptMessage);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}
