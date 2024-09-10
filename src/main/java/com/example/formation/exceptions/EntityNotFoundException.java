package com.example.formation.exceptions;



public class EntityNotFoundException extends RuntimeException {
    // Constructeur par défaut sans paramètre
    public EntityNotFoundException() {
        super(); // Appelle le constructeur par défaut de RuntimeException
    }

    // Constructeur qui prend un message en paramètre
    public EntityNotFoundException(String message) {
        super(message); // Appelle le constructeur de RuntimeException avec un message
    }

    // Constructeur qui prend un message et une cause en paramètre
    public EntityNotFoundException(String message, Throwable cause) {
        super(message, cause); // Appelle le constructeur de RuntimeException avec un message et une cause
    }
}
