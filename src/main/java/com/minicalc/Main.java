package com.minicalc;

import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        try (Scanner sc = new Scanner(System.in)) {
            sc.useLocale(Locale.US); // décimaux avec un point : 2.5

            System.out.print("Premier nombre : ");
            double a = sc.nextDouble();
            System.out.print("Opérateur (+, -, *, /) : ");
            String op = sc.next();
            System.out.print("Deuxième nombre : ");
            double b = sc.nextDouble();

            try {
                double result = switch (op) {
                    case "+" -> calc.add(a, b);
                    case "-" -> calc.subtract(a, b);
                    case "*" -> calc.multiply(a, b);
                    case "/" -> calc.divide(a, b);
                    default -> throw new IllegalArgumentException("Opérateur inconnu : " + op);
                };
                System.out.println("Résultat de MiniCalc v2 : " + result);
            } catch (ArithmeticException | IllegalArgumentException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
    }
}