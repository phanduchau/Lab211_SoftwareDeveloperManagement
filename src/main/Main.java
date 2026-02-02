/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

import controller.DeveloperController;
import controller.ProjectController;
import utils.FileIO;
import utils.Validation;
import view.Menu;

/**
 *
 * @author Phan Đức Hậu
 */
/**
 * Main application class
 */
public class Main {

    private static DeveloperController devController;
    private static ProjectController projController;

    public static void main(String[] args) {
        // Initialize controllers
        devController = new DeveloperController();
        projController = new ProjectController();

        // Load data from files
        loadData();

        // Main menu loop
        boolean running = true;
        while (running) {
            Menu.displayMainMenu();
            int choice = Menu.getUserChoice();

            System.out.println(); // Blank line for readability

            switch (choice) {
                case 1:
                    devController.listAllDevelopers();
                    break;
                case 2:
                    devController.addNewDeveloper();
                    break;
                case 3:
                    devController.searchDeveloperById();
                    break;
                case 4:
                    devController.updateDeveloperSalary();
                    break;
                case 5:
                    devController.listDevelopersByLanguage();
                    break;
                case 6:
                    projController.addNewProject(devController);
                    break;
                case 7:
                    projController.listProjectsByDeveloper(devController);
                    break;
                case 8:
                    projController.calculateTotalExperience(devController);
                    break;
                case 9:
                    devController.removeDeveloper(projController);
                    break;
                case 10:
                    devController.sortDevelopersBySalary();
                    break;
                case 11:
                    saveData();
                    break;
                case 12:
                    running = quitProgram();
                    break;
            }

            if (running) {
                Menu.pressEnterToContinue();
            }
        }

        System.out.println("\nThank you for using DevCorp Management System!");
        System.out.println("Goodbye!");
    }

    /**
     * Load data from files
     */
    private static void loadData() {
        devController.setDevelopers(FileIO.loadDevelopers());
        projController.setProjects(FileIO.loadProjects());
        devController.setUnsavedChanges(false);
        projController.setUnsavedChanges(false);

    }

    /**
     * Save data to files
     */
    private static void saveData() {
        Menu.displayHeader("Save Data to Files");

        boolean devSaved = FileIO.saveDevelopers(devController.getDevelopers());
        boolean projSaved = FileIO.saveProjects(projController.getProjects());

        if (devSaved && projSaved) {
            Menu.displaySuccess("All data saved successfully!");
            devController.setUnsavedChanges(false);
            projController.setUnsavedChanges(false);
        } else {
            Menu.displayError("Failed to save some data.  Please try again.");
        }
    }

    /**
     * Quit program with unsaved changes check
     */
    private static boolean quitProgram() {
        Menu.displayHeader("Quit Program");

        boolean hasChanges = devController.hasUnsavedChanges() || projController.hasUnsavedChanges();

        if (hasChanges) {
            Menu.displayInfo("You have unsaved changes!");
            boolean save = Validation.readYesNo("Do you want to save the changes before exiting? (Y/N): ");

            if (save) {
                saveData();
            }
        }

        boolean confirm = Validation.readYesNo("\nAre you sure you want to exit? (Y/N): ");
        return !confirm; // Return false to exit, true to continue
    }
}
