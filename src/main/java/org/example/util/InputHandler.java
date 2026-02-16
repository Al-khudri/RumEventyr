package org.example.util;

import java.util.Scanner;

/**
 * Håndterer bruger input med validering
 */
public class InputHandler {
    private Scanner scanner;

    public InputHandler() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Læser en tekstlinje fra brugeren
     */
    public String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    /**
     * Læser et heltal fra brugeren og bliver ved til input er gyldigt
     */
    public int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("FEJL: Indtast venligst et gyldigt tal");
            }
        }
    }

    /**
     * Lukker scanneren
     */
    public void close() {
        scanner.close();
    }
}