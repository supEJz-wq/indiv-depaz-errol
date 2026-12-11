package com.joysistvi.s12;
import java.util.Scanner;
public class c3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Username: ");
        String username = scanner.nextLine();

        System.out.println("Password: ");
        String password = scanner.nextLine();

        boolean isvalids = isValidLogin(username, password);
        System.out.println(getLoginMessage((isvalids)));

        }
    static boolean isValidLogin (String username, String password){
        String user = "Admin";
        String pass = "pass123";
        if(username.equals(user) && password.equals(pass)){
            return true;
        }else {
            return false;
        }
    }

    static String getLoginMessage(boolean isSuccess){
        if(isSuccess){
            return "Login successful! Welcome, Admin.";
        }else {
            return "Invalid username or password.";
        }
    }

}
