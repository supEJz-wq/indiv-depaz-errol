package com.joysistvi.recordingapp.config;

public final class ConsoleUtil {

    private ConsoleUtil() {
    }

    public static void clearScreen() {
        try {
            if (System.getProperty("os.name", "").toLowerCase().contains("win")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            System.out.print("\033[H\033[2J\033[3J");
            System.out.flush();
        }
    }
}
