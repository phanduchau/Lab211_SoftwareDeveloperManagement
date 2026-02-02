/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import model.Developer;

/**
 *
 * @author Phan Đức Hậu
 */
/**
 * Validator class specifically for Developer-related inputs
 */
public class DeveloperValidator {

    private static final Scanner scanner = Validation.getScanner();

    // Validation rules for Developer
    private static final String DEV_ID_PATTERN = "DEV\\d{3}";
    private static final int MIN_NAME_WORDS = 2;
    private static final double MIN_SALARY = 1000.0;

    /**
     * Validate Developer ID format (DEVxxx)
     */
    public static boolean isValidDevId(String devId) {
        return devId != null && devId.matches(DEV_ID_PATTERN);
    }

    /**
     * Validate Full Name (at least 2 words)
     */
    public static boolean isValidFullName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        String[] words = name.trim().split("\\s+");
        return words.length >= MIN_NAME_WORDS;
    }

    /**
     * Validate Salary (>= 1000)
     */
    public static boolean isValidSalary(double salary) {
        return salary >= MIN_SALARY;
    }

    /**
     * Validate programming languages list (not empty)
     */
    public static boolean isValidLanguages(List<String> languages) {
        return languages != null && !languages.isEmpty();
    }

    /**
     * Read Developer ID with validation
     */
    public static String readDevId(String message) {
        String devId;
        while (true) {
            System.out.print(message);
            devId = scanner.nextLine().trim().toUpperCase();
            if (isValidDevId(devId)) {
                return devId;
            }
            System.out.println("Invalid format! Developer ID must be DEVxxx (e.g., DEV001).");
        }
    }

    /**
     * Read Developer ID with uniqueness check
     */
    public static String readUniqueDevId(String message, List<Developer> existingDevelopers) {
        while (true) {
            String devId = readDevId(message);

            // Check uniqueness - use final variable for lambda
            final String finalDevId = devId;
            boolean exists = existingDevelopers.stream()
                    .anyMatch(dev -> dev.getDevId().equalsIgnoreCase(finalDevId));

            if (!exists) {
                return devId;
            }
            System.out.println("Developer ID already exists! Please use a different ID.");
        }
    }

    /**
     * Read Full Name with validation
     */
    public static String readFullName(String message) {
        String name;
        while (true) {
            System.out.print(message);
            name = scanner.nextLine().trim();
            if (isValidFullName(name)) {
                return name;
            }
            System.out.println("Invalid name! Name must contain at least " + MIN_NAME_WORDS + " words.");
        }
    }

    /**
     * Read programming languages
     */
    public static List<String> readLanguages(String message) {
        List<String> languages = new ArrayList<>();
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                String[] langs = input.split(",");
                for (String lang : langs) {
                    String trimmed = lang.trim();
                    if (!trimmed.isEmpty()) {
                        languages.add(trimmed);
                    }
                }

                if (!languages.isEmpty()) {
                    return languages;
                }
            }
            System.out.println("Programming languages cannot be empty!");
            languages.clear();
        }
    }

    /**
     * Read salary with validation
     */
    public static double readSalary(String message) {
        double salary;
        while (true) {
            try {
                System.out.print(message);
                salary = Double.parseDouble(scanner.nextLine().trim());
                if (isValidSalary(salary)) {
                    return salary;
                }
                System.out.println("Salary must be at least $" + MIN_SALARY + "!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format! Please enter a valid salary.");
            }
        }
    }

    /**
     * Read and update salary (allows current value display)
     */
    public static double readUpdatedSalary(String message, double currentSalary) {
        System.out.println("Current Salary: $" + currentSalary);
        return readSalary(message);
    }

    /**
     * Validate a Developer object completely
     */
    public static boolean validateDeveloper(Developer developer, StringBuilder errorMessages) {
        boolean isValid = true;
        errorMessages.setLength(0); // Clear previous messages

        if (!isValidDevId(developer.getDevId())) {
            errorMessages.append("- Invalid Developer ID format\n");
            isValid = false;
        }

        if (!isValidFullName(developer.getFullName())) {
            errorMessages.append("- Full name must contain at least ").append(MIN_NAME_WORDS).append(" words\n");
            isValid = false;
        }

        if (!isValidLanguages(developer.getProgrammingLanguages())) {
            errorMessages.append("- Programming languages cannot be empty\n");
            isValid = false;
        }

        if (!isValidSalary(developer.getSalary())) {
            errorMessages.append("- Salary must be at least $").append(MIN_SALARY).append("\n");
            isValid = false;
        }

        return isValid;
    }

    /**
     * Get minimum salary constant
     */
    public static double getMinSalary() {
        return MIN_SALARY;
    }
}
