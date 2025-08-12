package com.example.app.service;

public class ValidationService {

    public static boolean isValidEmail(String email) {
        // Exemplo simples de validação de e-mail
        return email != null && email.contains("@") && email.contains(".");
    }

    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    public static boolean isValidMessage(String message) {
        return message != null && !message.trim().isEmpty();
    }
}
