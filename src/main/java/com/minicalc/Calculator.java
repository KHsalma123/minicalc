package com.minicalc;

/**
 * Calculatrice simple : addition, soustraction, multiplication et division.
 */
public class Calculator {

    /** Retourne la somme de a et b. */
    public double add(double a, double b) {
        return a + b;
    }

    /** Retourne la différence a - b. */
    public double subtract(double a, double b) {
        return a - b;
    }

    /** Retourne le produit de a et b. */
    public double multiply(double a, double b) {
        return a * b;
    }

    /**
     * Retourne le quotient a / b.
     *
     * @throws ArithmeticException si b vaut zéro
     */
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division par zéro impossible");
        }
        return a / b;
    }
}
