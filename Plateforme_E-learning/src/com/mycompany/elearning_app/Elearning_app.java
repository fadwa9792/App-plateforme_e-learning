package com.mycompany.elearning_app;

import test.GlobalTest;

public class Elearning_app {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("      E-LEARNING APPLICATION      ");
        System.out.println("==================================\n");

        try {
            GlobalTest.runAll();
        } catch (Exception e) {
            System.out.println("❌ Erreur pendant les tests:");
            e.printStackTrace();
        }

        System.out.println("\n=== FIN PROGRAMME ===");
    }
}