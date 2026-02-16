package org.example.controller;


import org.example.exceptions.CriticalStatusException;
import org.example.model.GameLog;
import org.example.model.Ship;
import org.example.util.InputHandler;

/**
 * Håndterer Event 3 - Defekt Motor
 */
public class EngineEvent {

    /**
     * Kører motor eventet
     */
    public static void run(Ship ship, GameLog log, InputHandler input) throws CriticalStatusException {
        System.out.println("\nEVENT 3 – DEFEKT MOTOR");
        System.out.println("Motoren fejler pludseligt!");
        System.out.println();

        // Tilbyd repair kit
        offerRepairKit(ship, log, input);

        // Motor genstart forsøg
        attemptEngineRestarts(ship, log);

        ship.printStatus();
        ship.checkCriticalStatus();
    }

    /**
     * Tilbyder spilleren at bruge repair kit
     */
    private static void offerRepairKit(Ship ship, GameLog log, InputHandler input) {
        if (!ship.isRepairKitUsed()) {
            System.out.println("Vil du bruge repair kit nu? (kan kun bruges én gang)");
            System.out.println("1) Ja");
            System.out.println("2) Nej");

            int choice = input.readInt("> ");

            if (choice == 1) {
                useRepairKit(ship, log);
            }
        }
    }

    /**
     * Bruger repair kit
     */
    private static void useRepairKit(Ship ship, GameLog log) {
        if (ship.isRepairKitUsed()) {
            System.out.println("\nRepair kit er allerede brugt!");
            return;
        }

        ship.setRepairKitUsed(true);
        ship.addIntegrity(20);

        System.out.println("\nRepair kit brugt!");
        System.out.println("Integritet +20");

        log.addEntry("Event 3: Repair kit brugt");
    }

    /**
     * Forsøger at genstarte motoren
     */
    private static void attemptEngineRestarts(Ship ship, GameLog log) throws CriticalStatusException {
        boolean engineRestarted = false;
        int engineFailCount = 0;

        while (!engineRestarted && engineFailCount < 2) {
            try {
                System.out.println();
                attemptEngineRestart();
                engineRestarted = true;
                System.out.println("Motoren kører igen!");
                log.addEntry("Event 3: Motor genstart lykkedes");

            } catch (Exception e) {
                engineFailCount++;
                ship.removeIntegrity(15);
                System.out.println("Genstart mislykkedes!");
                System.out.println("Integritet -15");
                log.addEntry("Event 3: Motorfejl, genstart fejlede (forsøg " + engineFailCount + ")");

                if (engineFailCount >= 2) {
                    throw new CriticalStatusException("Motoren er permanent ødelagt efter " + engineFailCount + " fejlede forsøg!");
                }
            } finally {
                System.out.println("Forsøger at genstarte...");
            }
        }
    }

    /**
     * Forsøger enkelt motor genstart med 40% success rate
     */
    private static void attemptEngineRestart() throws Exception {
        // 40% chance for succes
        double random = Math.random();
        if (random > 0.4) {
            throw new Exception("Engine restart failed");
        }
    }
}