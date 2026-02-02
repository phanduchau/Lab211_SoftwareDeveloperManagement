/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import model.Developer;
import model.Project;
import utils.DeveloperValidator;
import utils.ProjectValidator;
import utils.Validation;
import view.Menu;

/**
 *
 * @author Phan Đức Hậu
 */
/**
 * Controller class for managing projects
 */
public class ProjectController {

    private List<Project> projects;
    private boolean hasUnsavedChanges;

    public ProjectController() {
        this.projects = new ArrayList<>();
        this.hasUnsavedChanges = false;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public boolean hasUnsavedChanges() {
        return hasUnsavedChanges;
    }

    public void setUnsavedChanges(boolean hasUnsavedChanges) {
        this.hasUnsavedChanges = hasUnsavedChanges;
    }

    /**
     * 6. Add a new Project
     */
    public void addNewProject(DeveloperController devController) {
        Menu.displayHeader("Add New Project");

        List<Developer> developers = devController.getDevelopers();
        if (developers.isEmpty()) {
            Menu.displayError("No developers available.  Please add developers first.");
            return;
        }

        // Read Project ID with uniqueness check
        String projectId = ProjectValidator.readUniqueProjectId(
                "Enter Project ID:  ",
                projects
        );

        // Select Developer from menu
        String devId = ProjectValidator.selectDeveloper(developers);
        if (devId == null) {
            Menu.displayError("No developer selected.");
            return;
        }

        // Read Project Name
        String projectName = ProjectValidator.readProjectName("Enter Project Name: ");

        // Read Duration
        int duration = ProjectValidator.readDuration(
                "Enter Duration (months, minimum " + ProjectValidator.getMinDuration() + "): "
        );

        // Read Start Date
        Date startDate = ProjectValidator.readFutureDate(
                "Enter Start Date (dd/MM/yyyy, must be future): "
        );

        // Create and add project
        Project newProject = new Project(projectId, devId, projectName, duration, startDate);

        // Final validation
        StringBuilder errors = new StringBuilder();
        if (ProjectValidator.validateProject(newProject, developers, errors)) {
            projects.add(newProject);
            hasUnsavedChanges = true;

            Menu.displaySuccess("Project added successfully!");
            System.out.println("\nNew Project Details:");
            System.out.println(newProject.toString());
        } else {
            Menu.displayError("Failed to add project:\n" + errors.toString());
        }
    }

    /**
     * 7. List all Projects by Developer (Grouped)
     */
    public void listProjectsByDeveloper(DeveloperController devController) {
        Menu.displayHeader("List Projects by Developer (Grouped)");

        if (projects.isEmpty()) {
            Menu.displayInfo("No projects found in the system.");
            return;
        }

        // Group projects by developer
        Map<String, List<Project>> projectsByDev = projects.stream()
                .collect(Collectors.groupingBy(Project::getDevId));

        SimpleDateFormat sdf = ProjectValidator.getDateFormat();
        int count = 0;

        System.out.println();

        for (Developer dev : devController.getDevelopers()) {
            String devId = dev.getDevId();

            if (projectsByDev.containsKey(devId)) {
                count++;
                List<Project> devProjects = projectsByDev.get(devId);

                // Developer info
                System.out.println("\n[" + count + "] " + dev.getDevId() + " - " + dev.getFullName());
                System.out.println(createLine("-", 85));

                // Table header
                System.out.printf("  %-12s %-35s %-12s %-15s%n",
                        "Project ID", "Project Name", "Duration", "Start Date");
                System.out.println("  " + createLine("-", 80));

                // Project rows
                for (Project proj : devProjects) {
                    System.out.printf("  %-12s %-35s %-12s %-15s%n",
                            proj.getProjectId(),
                            truncate(proj.getProjectName(), 33),
                            proj.getDuration() + " months",
                            sdf.format(proj.getStartDate()));
                }

                System.out.println("  → Total: " + devProjects.size() + " project(s)");
            }
        }

        if (count == 0) {
            Menu.displayInfo("No developers have assigned projects.");
        }
    }

    /**
     * Truncate string if too long
     */
    private String truncate(String text, int maxLength) {
        if (text.length() <= maxLength) {
            return text;
        }
        return text.substring(0, maxLength - 3) + "...";
    }

    /**
     * 8. Calculate Total Experience by Dev ID
     */
    public void calculateTotalExperience(DeveloperController devController) {
        Menu.displayHeader("Calculate Total Experience");

        String devId = DeveloperValidator.readDevId("Enter Developer ID:  ");
        Developer dev = devController.findDeveloperById(devId);

        if (dev == null) {
            Menu.displayError("Developer ID does not exist!");
            return;
        }

        List<Project> devProjects = projects.stream()
                .filter(proj -> proj.getDevId().equalsIgnoreCase(devId))
                .collect(Collectors.toList());

        if (devProjects.isEmpty()) {
            Menu.displayInfo("No projects found for this developer.");
            return;
        }

        int totalMonths = devProjects.stream()
                .mapToInt(Project::getDuration)
                .sum();

        int years = totalMonths / 12;
        int months = totalMonths % 12;

        System.out.println("\n" + createLine("=", 80));
        System.out.println("Developer: " + dev.getFullName() + " (" + devId + ")");
        System.out.println("Total Projects: " + devProjects.size());
        System.out.println("Total Experience: " + totalMonths + " months (" + years + " years " + months + " months)");
        System.out.println(createLine("=", 80));

        System.out.println("\nProject Details:");
        System.out.printf("%-12s %-30s %-15s%n", "Project ID", "Project Name", "Duration");
        System.out.println(createLine("-", 60));
        for (Project proj : devProjects) {
            System.out.printf("%-12s %-30s %-15s%n",
                    proj.getProjectId(),
                    proj.getProjectName(),
                    proj.getDuration() + " months");
        }
    }

    /**
     * Check if developer has projects
     */
    public boolean hasProjectsByDevId(String devId) {
        return projects.stream()
                .anyMatch(proj -> proj.getDevId().equalsIgnoreCase(devId));
    }

    /**
     * Find project by ID
     */
    private Project findProjectById(String projectId) {
        return projects.stream()
                .filter(proj -> proj.getProjectId().equalsIgnoreCase(projectId))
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
