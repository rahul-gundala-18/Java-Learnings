package com.learning.exceptions;

public class ExceptionDemo {
    public static void main(String[] args) {
        try {
            registerUser(16);
        } catch (InvalidAgeException exception) {
            System.out.println("Registration failed: " + exception.getMessage());
        } finally {
            System.out.println("Registration check finished.");
        }
    }

    static void registerUser(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("User must be at least 18 years old.");
        }
        System.out.println("User registered successfully.");
    }
}
