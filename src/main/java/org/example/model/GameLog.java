package org.example.model;


import java.util.ArrayList;

/**
 * Håndterer event loggen for spillet
 */
public class GameLog {
    private ArrayList<String> eventLog;

    public GameLog() {
        this.eventLog = new ArrayList<>();
    }

    /**
     * Tilføjer en entry til loggen
     */
    public void addEntry(String entry) {
        eventLog.add(entry);
    }

    /**
     * Udskriver hele loggen
     */
    public void printLog() {
        System.out.println("\n----------------------------------------");
        System.out.println("EVENT LOG");
        for (String logEntry : eventLog) {
            System.out.println("- " + logEntry);
        }
        System.out.println("----------------------------------------");
    }
}