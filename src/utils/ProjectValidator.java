/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import model.Developer;
import model.Project;

/**
 *
 * @author Phan Đức Hậu
 */
/**
 * Validator class specifically for Project-related inputs
 */
public class ProjectValidator {

    private static final Scanner scanner = Validation.getScanner();
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy");

    // Validation rules for Project
    private static final int MIN_DURATION = 1;

    static {
        DATE_FORMAT.setLenient(false);
    }

    /**
     * Validate Duration (>= 1)
     */
    public static boolean isValidDuration(int duration) {
        return duration >= MIN_DURATION;
    }

    /**
     * Validate if date is in future
     */
    public static boolean isFutureDate(Date date) {
        Date today = new Date();
        // Remove time component for comparison (compare only dates)
        Date todayDateOnly = removeTime(today);
        Date checkDateOnly = removeTime(date);
        return checkDateOnly.after(todayDateOnly);
    }

    /**
     * Validate project ID is not empty
     */
    public static boolean isValidProjectId(String projectId) {
        return projectId != null && !projectId.trim().isEmpty();
    }

    /**
     * Validate project name is not empty
     */
    public static boolean isValidProjectName(String projectName) {
        return projectName != null && !projectName.trim().isEmpty();
    }

    /**
     * Remove time component from date
     */
    private static Date removeTime(Date date) {
        try {
            String dateStr = DATE_FORMAT.format(date);
            return DATE_FORMAT.parse(dateStr);
        } catch (ParseException e) {
            return date;
        }
    }

    /**
     * Read Project ID with validation
     */
    public static String readProjectId(String message) {
        String projectId;
        while (true) {
            System.out.print(message);
            projectId = scanner.nextLine().trim().toUpperCase();
            if (isValidProjectId(projectId)) {
                return projectId;
            }
            System.out.println("Project ID cannot be empty!");
        }
    }

    /**
     * Read Project ID with uniqueness check
     */
    public static String readUniqueProjectId(String message, List<Project> existingProjects) {
        while (true) {
            String projectId = readProjectId(message);

            // Check uniqueness - use final variable for lambda
            final String finalProjectId = projectId;
            boolean exists = existingProjects.stream()
                    .anyMatch(proj -> proj.getProjectId().equalsIgnoreCase(finalProjectId));

            if (!exists) {
                return projectId;
            }
            System.out.println("Project ID already exists! Please use a different ID.");
        }
    }

    /**
     * Read Project Name with validation
     */
    public static String readProjectName(String message) {
        String projectName;
        while (true) {
            System.out.print(message);
            projectName = scanner.nextLine().trim();
            if (isValidProjectName(projectName)) {
                return projectName;
            }
            System.out.println("Project name cannot be empty!");
        }
    }

    /**
     * Read duration with validation
     */
    public static int readDuration(String message) {
        int duration;
        while (true) {
            try {
                System.out.print(message);
                duration = Integer.parseInt(scanner.nextLine().trim());
                if (isValidDuration(duration)) {
                    return duration;
                }
                System.out.println("Duration must be at least " + MIN_DURATION + " month!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format! Please enter a valid duration.");
            }
        }
    }

    /**
     * Read date with validation (future date)
     */
    public static Date readFutureDate(String message) {
        Date date;
        while (true) {
            try {
                System.out.print(message);
                String input = scanner.nextLine().trim();
                date = DATE_FORMAT.parse(input);
                if (isFutureDate(date)) {
                    return date;
                }
                System.out.println("Start date must be in the future!");
            } catch (ParseException e) {
                System.out.println("Invalid date format!  Please use dd/MM/yyyy format.");
            }
        }
    }

    /**
     * Select a developer from list
     */
    public static String selectDeveloper(List<Developer> developers) {
        if (developers.isEmpty()) {
            return null;
        }

        System.out.println("\n" + repeat("-", 55));
        System.out.println("          Available Developers");
        System.out.println(repeat("-", 55));

        for (int i = 0; i < developers.size(); i++) {
            Developer dev = developers.get(i);
            System.out.printf(" %2d. %-10s - %s%n",
                    i + 1, dev.getDevId(), dev.getFullName());
        }

        System.out.println(repeat("-", 55));

        int choice = Validation.readChoice(
                "Select Developer (1-" + developers.size() + "): ",
                1,
                developers.size()
        );

        return developers.get(choice - 1).getDevId();
    }

    /**
     * Validate if Developer ID exists in the list
     */
    public static boolean isDeveloperExists(String devId, List<Developer> developers) {
        final String finalDevId = devId;
        return developers.stream()
                .anyMatch(dev -> dev.getDevId().equalsIgnoreCase(finalDevId));
    }

    /**
     * Validate a Project object completely
     */
    public static boolean validateProject(Project project, List<Developer> developers, StringBuilder errorMessages) {
        boolean isValid = true;
        errorMessages.setLength(0); // Clear previous messages

        if (!isValidProjectId(project.getProjectId())) {
            errorMessages.append("- Project ID cannot be empty\n");
            isValid = false;
        }

        if (!isDeveloperExists(project.getDevId(), developers)) {
            errorMessages.append("- Developer ID does not exist\n");
            isValid = false;
        }

        if (!isValidProjectName(project.getProjectName())) {
            errorMessages.append("- Project name cannot be empty\n");
            isValid = false;
        }

        if (!isValidDuration(project.getDuration())) {
            errorMessages.append("- Duration must be at least ").append(MIN_DURATION).append(" month\n");
            isValid = false;
        }

        if (!isFutureDate(project.getStartDate())) {
            errorMessages.append("- Start date must be in the future\n");
            isValid = false;
        }

        return isValid;
    }

    /**
     * Get minimum duration constant
     */
    public static int getMinDuration() {
        return MIN_DURATION;
    }

    /**
     * Get date format
     */
    public static SimpleDateFormat getDateFormat() {
        return DATE_FORMAT;
    }

    /**
     * Repeat a string n times (Java 8 compatible)
     */
    private static String repeat(String str, int count) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < count; i++) {
            result.append(str);
        }
        return result.toString();
    }
}
