package org.example.model;

import org.example.exceptions.CriticalStatusException;



/**
 * Repræsenterer spillerens rumskib med alle dets attributter
 */
public class Ship {
    private String captainName;
    private String shipName;
    private int fuel;
    private int integrity;
    private int spareParts;
    private int shieldLevel;
    private boolean repairKitUsed;

    public Ship(String captainName, String shipName) {
        this.captainName = captainName;
        this.shipName = shipName;
        this.fuel = 100;
        this.integrity = 100;
        this.spareParts = 10;
        this.shieldLevel = 0;
        this.repairKitUsed = false;
    }

    // Getters
    public String getCaptainName() {
        return captainName;
    }

    public String getShipName() {
        return shipName;
    }

    public int getFuel() {
        return fuel;
    }

    public int getIntegrity() {
        return integrity;
    }

    public int getSpareParts() {
        return spareParts;
    }

    public int getShieldLevel() {
        return shieldLevel;
    }

    public boolean isRepairKitUsed() {
        return repairKitUsed;
    }

    // Setters
    public void setFuel(int fuel) {
        this.fuel = fuel;
    }

    public void setIntegrity(int integrity) {
        this.integrity = integrity;
    }

    public void setSpareParts(int spareParts) {
        this.spareParts = spareParts;
    }

    public void setShieldLevel(int shieldLevel) {
        this.shieldLevel = shieldLevel;
    }

    public void setRepairKitUsed(boolean repairKitUsed) {
        this.repairKitUsed = repairKitUsed;
    }

    public void addFuel(int amount) {
        this.fuel += amount;
    }

    public void removeFuel(int amount) {
        this.fuel -= amount;
    }

    public void addIntegrity(int amount) {
        this.integrity += amount;
    }

    public void removeIntegrity(int amount) {
        this.integrity -= amount;
    }

    public void addSpareParts(int amount) {
        this.spareParts += amount;
    }

    public void removeSpareParts(int amount) {
        this.spareParts -= amount;
    }

    /**
     * Udskriver skibets aktuelle status
     */
    public void printStatus() {
        System.out.println("\n----------------------------------------");
        System.out.println("STATUS");
        System.out.println("Brændstof   : " + fuel);
        System.out.println("Integritet  : " + integrity);
        System.out.println("Reservedele : " + spareParts);
        System.out.println("Shield      : " + shieldLevel);
        System.out.println("Repair kit  : " + (repairKitUsed ? "brugt" : "ikke brugt"));
        System.out.println("----------------------------------------");
    }

    /**
     * Checker om skibets status er kritisk
     */
    public void checkCriticalStatus() throws CriticalStatusException {
        if (fuel < 10) {
            throw new CriticalStatusException("KRITISK: Brændstof for lavt! (under 10)");
        }

        if (integrity < 20) {
            throw new CriticalStatusException("KRITISK: Integritet for lav! (under 20)");
        }
    }
}