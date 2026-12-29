package com.joysistvi.recordingapp.cliview;

import com.joysistvi.recordingapp.config.ConsoleUtil;
import com.joysistvi.recordingapp.model.User;
import com.joysistvi.recordingapp.service.UserService;
import java.util.List;
import java.util.Scanner;

public class UserView {

    private final UserService userService;
    private final Scanner scanner;

    public UserView(UserService userService, Scanner scanner) {
        this.userService = userService;
        this.scanner = scanner;
    }

    public void handleMenu() {
        while (true) {
            ConsoleUtil.clearScreen();
            System.out.println("\n=== USERS MANAGEMENT (ADMIN) ===");
            System.out.println("1. View All Users");
            System.out.println("2. Create User");
            System.out.println("3. Update User");
            System.out.println("4. Delete User");
            System.out.println("0. Back");

            int choice = promptForInt("Choose an option: ");
            switch (choice) {
                case 1:
                    displayAllUsers();
                    pressEnterToContinue();
                    break;
                case 2:
                    promptCreateUser();
                    pressEnterToContinue();
                    break;
                case 3:
                    promptUpdateUser();
                    pressEnterToContinue();
                    break;
                case 4:
                    promptDeleteUser();
                    pressEnterToContinue();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
                    pressEnterToContinue();
                    break;
            }
        }
    }

    public void displayAllUsers() {
        printUserTable("\n----- All Users -----", userService.getAllUsers(), "No users found.");
    }

    public void promptCreateUser() {
        System.out.println("\n=== CREATE User ===");
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter password (at least 8 characters): ");
        String password = scanner.nextLine();

        System.out.print("Enter role (ADMIN or USER, press Enter for USER): ");
        String role = scanner.nextLine().trim();
        if (role.isEmpty()) {
            role = "USER";
        }

        boolean created = userService.createUser(username, password, email, role);
        if (created) {
            System.out.println("User '" + username.trim() + "' created successfully!");
        } else {
            System.out.println("Failed to create user.");
        }
    }

    public void promptUpdateUser() {
        System.out.println("\n=== UPDATE User ===");
        displayAllUsers();
        int id = promptForInt("Enter user ID to update: ");

        User current = userService.getUserById(id);
        if (current == null) {
            System.out.println("User not found or invalid ID.");
            return;
        }

        System.out.print("Enter new username (press Enter to keep current [" + current.getUsername() + "]): ");
        String username = scanner.nextLine();
        if (username.trim().isEmpty()) {
            username = current.getUsername();
        }

        System.out.print("Enter new email (press Enter to keep current [" + current.getEmail() + "]): ");
        String email = scanner.nextLine();
        if (email.trim().isEmpty()) {
            email = current.getEmail();
        }

        System.out.print("Enter new role (press Enter to keep current [" + current.getRole() + "]): ");
        String role = scanner.nextLine();
        if (role.trim().isEmpty()) {
            role = current.getRole();
        }

        boolean updated = userService.updateUser(id, username, email, role);
        if (updated) {
            System.out.println("User updated successfully!");
        } else {
            System.out.println("No user updated (check ID or input).");
        }

        if (updated) {
            System.out.println();
            displayAllUsers();
        }
    }

    public void promptDeleteUser() {
        System.out.println("\n=== DELETE User ===");
        displayAllUsers();
        int id = promptForInt("Enter user ID to delete: ");

        boolean deleted = userService.deleteUser(id);
        if (deleted) {
            System.out.println("User ID " + id + " deleted successfully!");
        } else {
            System.out.println("No user deleted (check ID or input).");
        }
    }

    private void printUserTable(String header, List<User> users, String emptyMessage) {
        String border = "+------+----------------------+------------------------------+----------+";

        System.out.println("\n" + header);
        System.out.println(border);
        System.out.printf("| %-4s | %-20s | %-28s | %-8s |%n", "ID", "Username", "Email", "Role");
        System.out.println(border);

        if (users == null || users.isEmpty()) {
            String message = (emptyMessage != null && !emptyMessage.isEmpty())
                    ? emptyMessage
                    : "No users found.";
            System.out.printf("| %-69s |%n", truncate(message, 69));
            System.out.println(border);
            return;
        }

        for (User user : users) {
            String username = user.getUsername() != null ? user.getUsername() : "";
            String email = user.getEmail() != null ? user.getEmail() : "";
            String role = user.getRole() != null ? user.getRole() : "";
            System.out.printf("| %-4d | %-20s | %-28s | %-8s |%n",
                    user.getId(), truncate(username, 20), truncate(email, 28), truncate(role, 8));
        }

        System.out.println(border);
    }

    private String truncate(String text, int maxLength) {
        if (text == null) {
            return "";
        }
        if (text.length() <= maxLength) {
            return text;
        }
        if (maxLength <= 3) {
            return text.substring(0, maxLength);
        }
        return text.substring(0, maxLength - 3) + "...";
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
