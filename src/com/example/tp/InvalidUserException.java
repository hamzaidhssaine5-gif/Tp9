package com.example.tp;

public class InvalidUserException extends Exception {

    private static final long serialVersionUID = 1L; // <-- ajoute ceci

    public InvalidUserException(String message) {
        super(message);
    }
}
