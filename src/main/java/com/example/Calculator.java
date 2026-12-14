package com.example;

public class Calculator {

    // Deliberate Security Hotspot / Vulnerability: Hardcoded credential
    private static final String DB_PASSWORD = "SuperSecretPassword123!";

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    // Deliberate Blocker/Major Bugs for SonarQube Quality Gate failure
    public int buggyMethod(int x) {
        String value = null;
        if (x > 0) {
            // Bug 1: Guaranteed NullPointerException dereference
            return value.length();
        }
        // Bug 2: Infinite recursion (StackOverflowError)
        return buggyMethod(x - 1);
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("Addition: " + calc.add(10, 5));
        System.out.println("Subtraction: " + calc.subtract(10, 5));
        System.out.println("Multiplication: " + calc.multiply(10, 5));
        System.out.println("Division: " + calc.divide(10, 5));
    }
}
