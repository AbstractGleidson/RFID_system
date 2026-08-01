package com.rfid.server.exceptions;

public class InvalidNumberTickets extends RuntimeException {
    public InvalidNumberTickets(String message) {
        super(message);
    }
}
