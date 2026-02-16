package org.example.controller;


import org.example.exceptions.CriticalStatusException;
import org.example.model.GameLog;
import org.example.model.Ship;
import org.example.util.InputHandler;

/**
 * Hovedcontroller der styrer spillet
 */
public class GameController {
    private InputHandler input;
    private GameLog log;
    private Ship ship;

    public GameController() {
        this.input = new InputHandler();
        this.log = new GameLog();
    }

    /**
     * Starter spillet
     */
    public void startGame() {
        try {
            // Initialisering
            initializeGame();

            // Gennemfør de tre events
            StormEvent.run(ship, log, input);
            TradeEvent.run(ship, log, input);
            EngineEvent.run(ship, log, input);

            // Hvis vi kommer hertil uden exception = sejr
            printVictory();

        } catch (CriticalStatusException e) {
            // Game over ved kritisk status
            printGameOver(e);
        } finally {
            // Log udskrives ALTID til sidst
            log.printLog();
            input.close();
        }
    }

    /**
     * Initialiserer spillet med spillerens navn og skibsnavn
     */
    private void initializeGame() {
        System.out.println("========================================");
        System.out.println("   RUMEVENTYR – EXCEPTION RESCUE MISSION");
        System.out.println("========================================");
        System.out.println();

        System.out.println("Velkommen kaptajn!");
        String captainName = input.readLine("Indtast dit navn:\n> ");

        String shipName = input.readLine("\nIndtast navnet på dit rumskib:\n> ");

        // Opret skib
        ship = new Ship(captainName, shipName);

        // Log start
        log.addEntry("Start: Kaptajn " + captainName + " på " + shipName);

        // Vis start status
        System.out.println();
        ship.printStatus();
    }

    /**
     * Udskriver sejr besked
     */
    private void printVictory() {
        System.out.println("\n========================================");
        System.out.println("MISSION FULDFØRT!");
        System.out.println("Du overlevede rejsen gennem galaksen");
        System.out.println("========================================");
    }

    /**
     * Udskriver game over besked
     */
    private void printGameOver(CriticalStatusException e) {
        System.out.println("\n========================================");
        System.out.println("GAME OVER!");
        System.out.println(e.getMessage());
        System.out.println("========================================");
    }
}
