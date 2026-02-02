/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import model.Developer;
import utils.DeveloperValidator;
import utils.Validation;
import view.Menu;

/**
 *
 * @author Phan Đức Hậu
 */
/**
 * Controller class for managing developers
 */
public class DeveloperController {

    private List<Developer> developers;
    private boolean hasUnsavedChanges;

    public DeveloperController() {
        this.developers = new ArrayList<>();
        this.hasUnsavedChanges = false;
    }

    public void setDevelopers(List<Developer> developers) {
        this.developers = developers;
    }

    public List<Developer> getDevelopers() {
        return developers;
    }

    public boolean hasUnsavedChanges() {
        return hasUnsavedChanges;
    }

    public void setUnsavedChanges(boolean hasUnsavedChanges) {
        this.hasUnsavedChanges = hasUnsavedChanges;
    }

    /**
     * 1. List all Developers
     */
    public void listAllDevelopers() {
        Menu.displayHeader("List All Developers");

        if (developers.isEmpty()) {
            Menu.displayInfo("No developers found in the system.");
            return;
        }

        displayDeveloperTable(developers);
    }

    /**
     * Display developers in a formatted table
     */
    private void displayDeveloperTable(List<Developer> devList) {
        System.out.println("\n" + createLine("-", 100));
        System.out.printf("%-10s %-25s %-30s %-15s%n",
                "Dev ID", "Full Name", "Languages", "Salary (USD)");
        System.out.println(createLine("-", 100));

        for (Developer dev : devList) {
            System.out.println(dev.toString());
        }

        System.out.println(createLine("-", 100));
        System.out.println("Total: " + devList.size() + " developer(s)");
    }

    /**
     * 2. Add a new Developer
     */
    public void addNewDeveloper() {
        Menu.displayHeader("Add New Developer");

        // Read and validate Developer ID with uniqueness check
        String devId = DeveloperValidator.readUniqueDevId(
                "Enter Developer ID (DEVxxx): ",
                developers
        );

        // Read Full Name
        String fullName = DeveloperValidator.readFullName(
                "Enter Full Name (at least 2 words): "
        );

        // Read Programming Languages
        System.out.println("Enter Programming Languages (comma-separated, e.g., Java, Python, C++):");
        List<String> languages = DeveloperValidator.readLanguages("> ");

        // Read Salary
        double salary = DeveloperValidator.readSalary(
                "Enter Salary (minimum $" + DeveloperValidator.getMinSalary() + "): $"
        );

        // Create and add developer
        Developer newDev = new Developer(devId, fullName, languages, salary);

        // Final validation
        StringBuilder errors = new StringBuilder();
        if (DeveloperValidator.validateDeveloper(newDev, errors)) {
            developers.add(newDev);
            hasUnsavedChanges = true;

            Menu.displaySuccess("Developer added successfully!");
            System.out.println("\nNew Developer Details:");
            System.out.println(newDev.toString());
        } else {
            Menu.displayError("Failed to add developer:\n" + errors.toString());
        }
    }

    /**
     * 3. Search for a Developer by ID
     */
    public void searchDeveloperById() {
        Menu.displayHeader("Search Developer by ID");

        String devId = DeveloperValidator.readDevId("Enter Developer ID to search: ");
        Developer dev = findDeveloperById(devId);

        if (dev == null) {
            Menu.displayError("Developer ID does not exist!");
        } else {
            System.out.println("\nDeveloper Found:");
            List<Developer> singleList = new ArrayList<>();
            singleList.add(dev);
            displayDeveloperTable(singleList);
        }
    }

    /**
     * 4. Update a Developer's salary by ID
     */
    public void updateDeveloperSalary() {
        Menu.displayHeader("Update Developer Salary");

        String devId = DeveloperValidator.readDevId("Enter Developer ID to update: ");
        Developer dev = findDeveloperById(devId);

        if (dev == null) {
            Menu.displayError("Developer ID does not exist!");
            return;
        }

        System.out.println("\nCurrent Developer Information:");
        System.out.println(dev.toString());
        System.out.println();

        double newSalary = DeveloperValidator.readUpdatedSalary(
                "Enter New Salary (minimum $" + DeveloperValidator.getMinSalary() + "): $",
                dev.getSalary()
        );

        dev.setSalary(newSalary);
        hasUnsavedChanges = true;

        Menu.displaySuccess("Salary updated successfully!");
        System.out.println("\nUpdated Developer Information:");
        System.out.println(dev.toString());
    }

    /**
     * 5. List all Developers by Language
     */
    public void listDevelopersByLanguage() {
        Menu.displayHeader("List Developers by Language");

        String language = Validation.readNonEmptyString("Enter Programming Language to search: ");

        List<Developer> filtered = developers.stream()
                .filter(dev -> dev.getProgrammingLanguages().stream()
                .anyMatch(lang -> lang.equalsIgnoreCase(language)))
                .collect(Collectors.toList());

        if (filtered.isEmpty()) {
            Menu.displayInfo("No developers found with language: " + language);
        } else {
            System.out.println("\nDevelopers with " + language + " skills:");
            displayDeveloperTable(filtered);
        }
    }

    /**
     * 9. Remove a Developer by ID
     */
    public void removeDeveloper(ProjectController projectController) {
        Menu.displayHeader("Remove Developer");

        String devId = DeveloperValidator.readDevId("Enter Developer ID to remove: ");
        Developer dev = findDeveloperById(devId);

        if (dev == null) {
            Menu.displayError("Developer ID does not exist!");
            return;
        }

        // Check if developer has projects
        if (projectController.hasProjectsByDevId(devId)) {
            Menu.displayError("Cannot delete:  Developer is assigned to projects.");
            return;
        }

        System.out.println("\nDeveloper to be removed:");
        System.out.println(dev.toString());

        boolean confirm = Validation.readYesNo("\nAre you sure you want to remove this developer? (Y/N): ");

        if (confirm) {
            developers.remove(dev);
            hasUnsavedChanges = true;
            Menu.displaySuccess("Developer removed successfully!");
        } else {
            Menu.displayInfo("Operation cancelled.");
        }
    }

    /**
     * 10. Sort Developers by Salary [.reversed())];
     */
    public void sortDevelopersBySalary() {
        Menu.displayHeader("Sort Developers by Salary");

        if (developers.isEmpty()) {
            Menu.displayInfo("No developers to sort.");
            return;
        }

        List<Developer> sorted = new ArrayList<>(developers);
        Collections.sort(sorted, Comparator.comparingDouble(Developer::getSalary));

        System.out.println("\nDevelopers sorted by Salary (Ascending):");
        displayDeveloperTable(sorted);
    }

    /**
     * Find developer by ID
     */
    public Developer findDeveloperById(String devId) {
        return developers.stream()
                .filter(dev -> dev.getDevId().equalsIgnoreCase(devId))
                .findFirst()
                .orElse(null);
    }

    /**
     * Helper method to create a line of repeated characters (Java 8 compatible)
     */
    private String createLine(String character, int length) {
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < length; i++) {
            line.append(character);
        }
        return line.toString();
    }
}
