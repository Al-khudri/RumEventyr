package org.example;

import org.example.controller.GameController;

/**
 * RUMEVENTYR - EXCEPTION RESCUE MISSION
 * Entry point for spillet
 */
public class Main {
    public static void main(String[] args) {
        GameController gameController = new GameController();
        gameController.startGame();
    }
}