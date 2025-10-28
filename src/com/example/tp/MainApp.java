package com.example.tp;

import java.util.List;
import java.util.Scanner;

public class MainApp {

    private static Scanner sc = new Scanner(System.in);

    // ===== Calculatrice =====
    public static void testCalculator() {
        Calculator calc = new Calculator();
        System.out.println("\n=== Calculatrice ===");
        try {
            System.out.print("Entrez le premier nombre : ");
            double a = Double.parseDouble(sc.nextLine());
            System.out.print("Entrez le second nombre : ");
            double b = Double.parseDouble(sc.nextLine());

            System.out.println("Addition : " + calc.add(a, b));
            System.out.println("Soustraction : " + calc.sub(a, b));
            System.out.println("Multiplication : " + calc.mul(a, b));
            System.out.println("Division : " + calc.div(a, b));

        } catch (ArithmeticException | NumberFormatException e) {
            LoggerUtil.logError(e);
            System.err.println("Erreur calcul : " + e.getMessage());
        }
    }

    // ===== Lecture fichier =====
    public static void testFileReading() {
        System.out.println("\n=== Lecture fichier de nombres ===");
        System.out.print("Entrez le chemin du fichier : ");
        String path = sc.nextLine();
        List<Integer> numbers = FileUtil.readNumbers(path);
        System.out.println("Nombres lus : " + numbers);
    }

    // ===== Validation utilisateurs =====
    public static void testUserValidation() {
        System.out.println("\n=== Validation utilisateurs ===");
        System.out.print("Combien d'utilisateurs à saisir ? ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("Utilisateur " + (i + 1));
            System.out.print("Nom : ");
            String nom = sc.nextLine();
            System.out.print("Âge : ");
            int age = Integer.parseInt(sc.nextLine());

            User u = new User(nom, age);
            try {
                u.validate();
                System.out.println("Utilisateur validé : " + u);
            } catch (InvalidUserException e) {
                LoggerUtil.logError(e);
                System.err.println("Validation échouée : " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        testCalculator();
        testFileReading();
        testUserValidation();
        System.out.println("\nTP terminé. Vérifiez 'error.log' pour les erreurs.");
    }
}
