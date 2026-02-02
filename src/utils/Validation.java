/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package utils;

import java.util.Scanner;

/**
 *
 * @author Phan Đức Hậu
 */
/**
 * General utility class for common input validation
 */
public class Validation {

    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Get the scanner instance
     */
    public static Scanner getScanner() {
        return scanner;
    }

    /**
     * Read a non-empty string
     */
    public static String readNonEmptyString(String message) {
        String input;
        while (true) {
            System.out.print(message);
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    /**
     * Read Yes/No confirmation
     */
    public static boolean readYesNo(String message) {
        String input;
        while (true) {
            System.out.print(message);
            input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("Y") || input.equals("YES")) {
                return true;
            } else if (input.equals("N") || input.equals("NO")) {
                return false;
            }
            System.out.println("Please enter Y or N.");
        }
    }

    /**
     * Read integer choice
     */
    public static int readChoice(String message, int min, int max) {
        int choice;
        while (true) {
            try {
                System.out.print(message);
                choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice >= min && choice <= max) {
                    return choice;
                }
                System.out.println("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input!  Please enter a number.");
            }
        }
    }

    /**
     * Read a positive integer
     */
    public static int readPositiveInt(String message) {
        int value;
        while (true) {
            try {
                System.out.print(message);
                value = Integer.parseInt(scanner.nextLine().trim());
                if (value > 0) {
                    return value;
                }
                System.out.println("Value must be positive!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format! Please enter a valid integer.");
            }
        }
    }

    /**
     * Read a positive double
     */
    public static double readPositiveDouble(String message) {
        double value;
        while (true) {
            try {
                System.out.print(message);
                value = Double.parseDouble(scanner.nextLine().trim());
                if (value > 0) {
                    return value;
                }
                System.out.println("Value must be positive!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format! Please enter a valid number.");
            }
        }
    }
}
