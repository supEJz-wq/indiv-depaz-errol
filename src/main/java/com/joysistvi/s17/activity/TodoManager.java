package com.joysistvi.s17.activity;
import java.util.ArrayList;
import java.util.Scanner;

public class TodoManager {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<String> tasks = new ArrayList<>();

    public static int getInput(String prompt){
        while(true){
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try{
                return Integer.parseInt(input);
            } catch (NumberFormatException e){
                System.out.println("Invalid Input. Please enter a number.");
            }
        }
    }

    public static void showMenu(){
        System.out.println("\n--- Todo Manager Menu ---");
        System.out.println("1. Add a task");
        System.out.println("2. View all tasks");
        System.out.println("3. Update a task");
        System.out.println("4. Remove a task");
        System.out.println("5. Clear all tasks");
        System.out.println("0. Exit");
    }

    public static void addTask(){
        System.out.println("Enter a task: ");
        String task = scanner.nextLine().trim();
        if(!task.isEmpty()){
            tasks.add(task);
            System.out.println("Task added.");
        }else{
            System.out.println("Task cannot be empty.");
        }
    }

    public static void viewTasks(){
        if(tasks.isEmpty()){
            System.out.println("No tasks available. The task list is empty.");
            return;
        }
        for (int i = 0; i < tasks.size(); i++){
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    public static void viewTask(){
        viewTasks();
    }

    public static void updateTask(){
        if(tasks.isEmpty()){
            System.out.println("No tasks available. The task list is empty.");
            return;
        }

        int tasknumber = getInput("Enter task number to update:");
        int index = tasknumber - 1;

        if(index >= 0 && index < tasks.size()){
            System.out.println("Enter replacement task: ");
            String updatedTask = scanner.nextLine();
            if(!updatedTask.isEmpty()){
                tasks.set(index, updatedTask);
                System.out.println("Task updated.");
            }else{
                System.out.println("Task Cannot be empty.");
            }
        } else {
            System.out.println("Invalid task number. ");
        }
    }

    public static void removeTask(){
        if(tasks.isEmpty()){
            System.out.println("No tasks available. The task list is empty.");
            return;
        }
        int tasknumber = getInput("Enter task number to remove: ");
        int index = tasknumber - 1;

        if(index >= 0 && index < tasks.size()){
            String removed = tasks.remove(index);
            System.out.println("Removed: " + removed);
        } else{
            System.out.println("Invalid task number.");
        }
    }

    public static void clearTasks(){
        tasks.clear();
        System.out.println("All task cleared");
    }

    public static void clearTask(){
        clearTasks();
    }

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();
            choice = getInput("Enter your choice: ");

            switch (choice){
                case 1 -> addTask();
                case 2 -> viewTasks();
                case 3 -> updateTask();
                case 4 -> removeTask();
                case 5 -> clearTasks();
                case 0 -> System.out.println("Exiting Todo Manager. Goodbye!");
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
            scanner.close();
    }






    }


