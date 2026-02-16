package org.example.exceptions;

/**
 * Checked exception der kastes når skibets status bliver kritisk
 * - Brændstof under 10
 * - Integritet under 20
 * - Motor fejler to gange i træk
 */
public class CriticalStatusException extends Exception {
    public CriticalStatusException(String message) {
        super(message);
    }
}