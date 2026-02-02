/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import utils.Validation;

/**
 *
 * @author Phan Đức Hậu
 */
/**
 * Menu view class for displaying menu and getting user choice
 */
public class Menu {

    public static void displayMainMenu() {
        System.out.println("\n" + repeat("=", 70));
        System.out.println(centerText("SOFTWARE DEVELOPER MANAGEMENT SYSTEM", 70));
        System.out.println(centerText("DevCorp", 70));
        System.out.println(repeat("=", 70));

        System.out.println("  1.  List all Developers");
        System.out.println("  2.  Add a new Developer");
        System.out.println("  3.  Search for a Developer by ID");
        System.out.println("  4.  Update a Developer's salary by ID");
        System.out.println("  5.  List all Developers by Language");
        System.out.println("  6.  Add a new Project");
        System.out.println("  7.  List all Projects by Developer (Grouped)");
        System.out.println("  8.  Calculate Total Experience by Dev ID");
        System.out.println("  9.  Remove a Developer by ID");
        System.out.println("  10. Sort Developers by Salary");
        System.out.println("  11. Save data to files");
        System.out.println("  12. Quit program");

        System.out.println(repeat("=", 70));
    }

    /**
     * Center text within a given width
     */
    private static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        return repeat(" ", padding) + text;
    }

    /**
     * Repeat a string n times
     */
    private static String repeat(String str, int count) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < count; i++) {
            result.append(str);
        }
        return result.toString();
    }

    public static int getUserChoice() {
        return Validation.readChoice("Enter your choice (1-12): ", 1, 12);
    }

    public static void displayHeader(String title) {
        System.out.println("\n" + repeat("=", 80));
        System.out.println(title.toUpperCase());
        System.out.println(repeat("=", 80));
    }

    public static void displaySuccess(String message) {
        System.out.println("SUCCESS: " + message);
    }

    public static void displayError(String message) {
        System.out.println("ERROR: " + message);
    }

    public static void displayInfo(String message) {
        System.out.println("INFO: " + message);
    }

    public static void pressEnterToContinue() {
        System.out.print("\nPress Enter to continue...");
        try {
            System.in.read();
            // Clear buffer
            while (System.in.available() > 0) {
                System.in.read();
            }
        } catch (Exception e) {
            // Ignore
        }
    }

    /**
     * Helper method to create a line of repeated characters (Java 8 compatible)
     */
    private static String createLine(String character, int length) {
        return repeat(character, length);
    }
}
