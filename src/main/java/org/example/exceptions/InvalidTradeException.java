package org.example.exceptions;

/**
 * Exception der kastes ved ugyldige handelsoperationer
 * - Ikke nok reservedele til handel
 * - Ikke nok reservedele til shield køb
 */
public class InvalidTradeException extends Exception {
    public InvalidTradeException(String message) {
        super(message);
    }
}