package org.example.controller;


import org.example.exceptions.InvalidTradeException;
import org.example.exceptions.CriticalStatusException;
import org.example.model.GameLog;
import org.example.model.Ship;
import org.example.util.InputHandler;

/**
 * Håndterer Event 2 - Handel og Shield
 */
public class TradeEvent {

    /**
     * Kører handel eventet
     */
    public static void run(Ship ship, GameLog log, InputHandler input) throws CriticalStatusException {
        System.out.println("\nEVENT 2 – MYSTISK RUMVÆSEN");
        System.out.println("Et rumvæsen tilbyder handel og opgraderinger");
        System.out.println();
        System.out.println("Vælg handling:");
        System.out.println("1) Byt reservedele for brændstof");
        System.out.println("2) Køb shield level 1 (koster 4 reservedele)");
        System.out.println("3) Spring over");
        System.out.println();

        int choice = input.readInt("> ");

        if (choice == 1) {
            handleTrade(ship, log, input);
        } else if (choice == 2) {
            handleShieldPurchase(ship, log);
        } else if (choice == 3) {
            System.out.println("\nSpringer handlen over...");
            log.addEntry("Event 2: Sprang over");
        }

        ship.printStatus();
        ship.checkCriticalStatus();
    }

    /**
     * Håndterer handel af reservedele for brændstof
     */
    private static void handleTrade(Ship ship, GameLog log, InputHandler input) {
        boolean tradeSuccessful = false;

        while (!tradeSuccessful) {
            try {
                System.out.print("\nIndtast antal reservedele du vil handle:\n> ");
                int amount = input.readInt("");

                // Check for negativ eller 0
                if (amount <= 0) {
                    throw new IllegalArgumentException("Antal reservedele skal være et positivt tal");
                }

                // Check om spilleren har nok reservedele
                if (amount > ship.getSpareParts()) {
                    throw new InvalidTradeException("Du har ikke nok reservedele (har: " + ship.getSpareParts() + ")");
                }

                // Gennemfør handel
                ship.removeSpareParts(amount);
                int fuelGain = amount * 5;
                ship.addFuel(fuelGain);

                System.out.println("\nHandel gennemført!");
                System.out.println(amount + " reservedele -> +" + fuelGain + " brændstof");

                log.addEntry("Event 2: Handel " + amount + " reservedele -> +" + fuelGain + " brændstof");
                tradeSuccessful = true;

            } catch (IllegalArgumentException e) {
                System.out.println("\nFEJL: " + e.getMessage());
                log.addEntry("Event 2: Ugyldig handel - " + e.getMessage());
            } catch (InvalidTradeException e) {
                System.out.println("\nFEJL: " + e.getMessage());
                log.addEntry("Event 2: Ugyldig handel - " + e.getMessage());
            }
        }
    }

    /**
     * Håndterer køb af shield
     */
    private static void handleShieldPurchase(Ship ship, GameLog log) {
        try {
            buyShield(ship, log);
        } catch (InvalidTradeException e) {
            System.out.println("\nFEJL: " + e.getMessage());
            log.addEntry("Event 2: Shield køb fejlede - " + e.getMessage());
        }
    }

    /**
     * Køber shield til skibet
     */
    private static void buyShield(Ship ship, GameLog log) throws InvalidTradeException {
        int shieldCost = 4;

        if (ship.getSpareParts() < shieldCost) {
            throw new InvalidTradeException("Ikke nok reservedele til shield (kræver: " + shieldCost + ", har: " + ship.getSpareParts() + ")");
        }

        ship.removeSpareParts(shieldCost);
        ship.setShieldLevel(1);

        System.out.println("\nShield level 1 aktiveret!");
        log.addEntry("Event 2: Shield level 1 købt");
    }
}