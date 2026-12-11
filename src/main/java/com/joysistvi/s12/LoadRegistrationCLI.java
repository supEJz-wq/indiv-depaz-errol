package com.joysistvi.s12;
import java.util.Scanner;

public class LoadRegistrationCLI {
    static Scanner scanner = new Scanner(System.in);

//clearscreen

    static void clearScreen() {
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
    }

    static void dialUssdCode() {
        // 1. Dial the USSD Code
        System.out.println("Dial *143# to access Globe Services");
        System.out.print("Enter USSD Code: ");
        String ussdCode = scanner.nextLine().trim();

        if (!ussdCode.equals("*143#")) {
            System.out.println("Invalid USSD code.");
            return;
        }

        promptMainMenu();
    }

    static void promptMainMenu() {

        while (true) {
            clearScreen();
            // 2. Main Menu: Load Registration
            System.out.println("\n- Load Registration *");
            System.out.println("    [1] Go+");
            System.out.println("    [2] Go");
            System.out.println("    [3] GoEXTRA");
            System.out.println("    [4] UNLI 5G");
            System.out.println("    [5] ALLNET");
            System.out.println("    [0] Exit");

            int mainChoice = getInput("Enter a choice: ");

            // 3. Promo Menus (Sub-menus)
            switch (mainChoice) {
                case 1 -> goPlusPromo();
                case 2 -> goPromo();
                case 3 -> goExtraPromo();
                case 4 -> unliFg();
                case 5 -> allNetPromos();
                case 0 -> {
                    System.out.println("Exiting Program...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid Input. Please try again.");
            }
        }

    }

    static void goPlusPromo() {
        clearScreen();
        System.out.println("\n        *** Go+ Promos ***");
        System.out.println("    [1] Go+99");
        System.out.println("    [2] Go+129");
        System.out.println("    [3] Go+149");
        System.out.println("    [4] Back");
        System.out.println("    [0] Exit");

        int goPlusSubChoice = getInput("Enter a choice: ");

        switch (goPlusSubChoice) {
            case 1 -> promoDetailsMenu("Go+99", 8, 8);
            case 2 -> promoDetailsMenu("Go+129", 16, 16);
            case 3 -> promoDetailsMenu("Go+149", 32, 32);
            case 4 -> {
                return;
            }
            case 0 -> {
                System.out.println("Exiting Program...");
                System.exit(0);
            }
        }
    }

    static void goPromo() {
        clearScreen();
        System.out.println("\n        *** Go Promos ***");
        System.out.println("    [1] Go50");
        System.out.println("    [2] Go90");
        System.out.println("    [3] Go120");
        System.out.println("    [4] Back");
        System.out.println("    [0] Exit");
        int goSubChoice = getInput("Enter a choice: ");

        switch (goSubChoice) {
            case 1 -> promoDetailsMenu("Go50", 5, 3);
            case 2 -> promoDetailsMenu("Go90", 8, 5);
            case 3 -> promoDetailsMenu("Go120", 12, 8);
            case 4 -> {
                return;
            }
            case 0 -> {
                System.out.println("Exiting program... ");
                System.exit(0);
            }
            default -> System.out.println("Invalid Input. Please try again. ");

        }
    }

    static void promoDetailsMenu(String selectedPromo, int gb, int freeGb) {
        clearScreen();
        System.out.println("\n        *** " + selectedPromo + " Promo ***");
        System.out.println("-> Get " + gb + " GB for all sites + " + freeGb + " GB.");
        System.out.println("    [1] Subscribe");
        System.out.println("    [2] Exit");

        int actionChoice = getInput("Enter a choice: ");

        if (actionChoice == 1) {
            System.out.println("\nYou are now subscribed to " + selectedPromo);
            System.exit(0);
        } else if (actionChoice == 2) {
            System.exit(0);
        } else {
            System.out.println("Invalid choice.");
        }
    }

    static int getInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim(); // 12x

            try {
                return Integer.parseInt(input); // NumberFormatException
            } catch (Exception e) {
                System.out.println("Invalid Input. Please enter a number.");
            }
        }
    }

    static void goExtraPromo (){
        clearScreen();
        System.out.println("\n      *** GoEXTRA Promos ***");
        System.out.println("         [1] GoEXTRA99 ");
        System.out.println("         [2] GoEXTRA129");
        System.out.println("         [3] GoEXTRA149");
        System.out.println("         [4] Back");
        System.out.println("         [0] Exit");

        int choice = getInput("Enter a choice: ");

        switch(choice){
            case 1 -> promoDetailsMenu("GoEXTRA99",5,3);
            case 2 -> promoDetailsMenu("GoEXTRA129", 10,6);
            case 3 -> promoDetailsMenu("GoEXTRA149" , 15,9);
            case 4 -> {
                return;
            }
            case 0 -> {
                System.out.println("Exiting program... ");
                System.exit(0);
            }
            default -> System.out.println("Invalid Input. Please try again. ");
        }
    }

    static void unliFg (){
        clearScreen();
        System.out.println("\n      *** UNLI 5G Promos ***");
        System.out.println("         [1] UNLI 5G 99 ");
        System.out.println("         [2] UNLI 5G 149");
        System.out.println("         [3] UNLI 5G 199");
        System.out.println("         [4] Back");
        System.out.println("         [0] Exit");

        int choice = getInput("Enter a choice");

        switch (choice){
            case 1 -> promoDetailsMenu("UNLI 5G 99" , 20, 10);
            case 2 -> promoDetailsMenu("UNLI 5G 149" ,40,20 );
            case 3 -> promoDetailsMenu("UNLI 5G 199" , 60,20);
            case 4 -> {
                return;
            }
            case 0 -> {
                System.out.println("Exiting Program... ");
                System.exit(0);
            }
            default -> System.out.println("Invalid Input. Please try again. ");
        }
    }

    static void allNetPromos(){
        clearScreen();
        System.out.println("\n      *** UNLI 5G Promos ***");
        System.out.println("         [1] ALLNET99 ");
        System.out.println("         [2] ALLNET149");
        System.out.println("         [3] ALLNET199");
        System.out.println("         [4] Back");
        System.out.println("         [0] Exit");

        int choice = getInput("Enter a choice");

        switch (choice){
            case 1 -> promoDetailsMenu("ALLNET99" , 30,20);
            case 2 -> promoDetailsMenu("ALLNET149", 40,30);
            case 3 -> promoDetailsMenu("ALLNET199", 50, 40);
            case 4 -> {
                return;
            }
            case 0 -> {
                System.out.println("Exiting Program... ");
                System.exit(0);
            }
            default -> System.out.println("Invalid Input. Please try again. ");
        }
    }






    public static void main(String[] args) {
        dialUssdCode();

    }
}