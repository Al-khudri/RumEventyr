package org.example.controller;


import org.example.exceptions.CriticalStatusException;
import org.example.model.GameLog;
import org.example.model.Ship;
import org.example.util.InputHandler;

/**
 * Håndterer Event 1 - Rumstorm
 */
public class StormEvent {

    /**
     * Kører rumstorm eventet
     */
    public static void run(Ship ship, GameLog log, InputHandler input) throws CriticalStatusException {
        System.out.println("\nEVENT 1 – RUMSTORM");
        System.out.println("En voldsom rumstorm nærmer sig");
        System.out.println();
        System.out.println("Vælg handling:");
        System.out.println("1) Flyv igennem stormen (høj risiko)");
        System.out.println("2) Tag en omvej (-10 brændstof, lavere skade)");
        System.out.println();

        int choice = input.readInt("> ");

        if (choice == 1) {
            handleStormChoice(ship, log);
        } else if (choice == 2) {
            handleDetourChoice(ship, log);
        } else {
            handleDefaultChoice(ship, log);
        }

        ship.printStatus();
        ship.checkCriticalStatus();
    }

    /**
     * Håndterer valg at flyve gennem stormen
     */
    private static void handleStormChoice(Ship ship, GameLog log) {
        System.out.println("\nFlyver ind i stormen...");
        System.out.println("Stormskade beregnes...");
        System.out.println();

        // Tilfældig skade mellem 20-40
        int stormDamage = 20 + (int)(Math.random() * 21);
        System.out.println("Stormskade: " + stormDamage);

        // Shield reducerer skade
        int shieldReduction = ship.getShieldLevel() * 10;
        System.out.println("Shield level " + ship.getShieldLevel() + " reducerer skade med " + shieldReduction);

        int actualDamage = Math.max(0, stormDamage - shieldReduction);
        ship.removeIntegrity(actualDamage);
        ship.removeFuel(5);

        System.out.println("Integritet -" + actualDamage);
        System.out.println("Brændstof -5");

        log.addEntry("Event 1: Storm valgt, skade " + actualDamage);
    }

    /**
     * Håndterer valg at tage omvej
     */
    private static void handleDetourChoice(Ship ship, GameLog log) {
        System.out.println("\nTager omvej omkring stormen...");

        ship.removeFuel(10);

        // Lavere skade 5-15
        int detourDamage = 5 + (int)(Math.random() * 11);
        ship.removeIntegrity(detourDamage);

        System.out.println("Integritet -" + detourDamage);
        System.out.println("Brændstof -10");

        log.addEntry("Event 1: Omvej valgt, skade " + detourDamage);
    }

    /**
     * Håndterer ugyldigt valg (default omvej)
     */
    private static void handleDefaultChoice(Ship ship, GameLog log) {
        System.out.println("Ugyldigt valg, tager automatisk omvej...");
        ship.removeFuel(10);
        ship.removeIntegrity(10);
        log.addEntry("Event 1: Omvej (automatisk), skade 10");
    }
}