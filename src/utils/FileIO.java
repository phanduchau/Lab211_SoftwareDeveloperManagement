/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import model.Developer;
import model.Project;

/**
 *
 * @author Phan Đức Hậu
 */
/**
 * Utility class for file operations
 */
public class FileIO {

    private static final String DEVELOPERS_FILE = "data/developers.txt";
    private static final String PROJECTS_FILE = "data/projects.txt";

    /**
     * Load developers from file
     */
    public static List<Developer> loadDevelopers() {
        List<Developer> developers = new ArrayList<>();
        File file = new File(DEVELOPERS_FILE);

        if (!file.exists()) {
            System.out.println("Developers file not found. Starting with empty list.");
            return developers;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                try {
                    Developer dev = parseDeveloper(line);
                    if (dev != null) {
                        developers.add(dev);
                    }
                } catch (Exception e) {
                    System.out.println("Error parsing line: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading developers file: " + e.getMessage());
        }

        return developers;
    }

    /**
     * Parse a developer from file line
     */
    private static Developer parseDeveloper(String line) {
        try {
            String[] parts = line.split(",");
            if (parts.length < 4) {
                return null;
            }

            String devId = parts[0].trim();
            String fullName = parts[1].trim();

            // Parse languages - they are between [ ]
            String langStr = "";
            for (int i = 2; i < parts.length - 1; i++) {
                langStr += parts[i] + ",";
            }
            langStr = langStr.replaceAll("[\\[\\]]", "").trim();

            List<String> languages = new ArrayList<>();
            for (String lang : langStr.split(",")) {
                String trimmedLang = lang.trim();
                if (!trimmedLang.isEmpty()) {
                    languages.add(trimmedLang);
                }
            }

            double salary = Double.parseDouble(parts[parts.length - 1].trim());

            return new Developer(devId, fullName, languages, salary);
        } catch (Exception e) {
            System.out.println("Error parsing developer: " + e.getMessage());
            return null;
        }
    }

    /**
     * Save developers to file
     */
    public static boolean saveDevelopers(List<Developer> developers) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(DEVELOPERS_FILE))) {
            for (Developer dev : developers) {
                pw.println(dev.toFileFormat());
            }
            System.out.println("Successfully saved " + developers.size() + " developers to file.");
            return true;
        } catch (IOException e) {
            System.out.println("Error saving developers: " + e.getMessage());
            return false;
        }
    }

    /**
     * Load projects from file
     */
    public static List<Project> loadProjects() {
        List<Project> projects = new ArrayList<>();
        File file = new File(PROJECTS_FILE);

        if (!file.exists()) {
            System.out.println("Projects file not found. Starting with empty list.");
            return projects;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                try {
                    Project proj = parseProject(line);
                    if (proj != null) {
                        projects.add(proj);
                    }
                } catch (Exception e) {
                    System.out.println("Error parsing line: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading projects file: " + e.getMessage());
        }

        return projects;
    }

    /**
     * Parse a project from file line
     */
    private static Project parseProject(String line) {
        try {
            String[] parts = line.split(",");
            if (parts.length < 5) {
                return null;
            }

            String projectId = parts[0].trim();
            String devId = parts[1].trim();
            String projectName = parts[2].trim();
            int duration = Integer.parseInt(parts[3].trim());

            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            Date startDate = sdf.parse(parts[4].trim());

            return new Project(projectId, devId, projectName, duration, startDate);
        } catch (ParseException | NumberFormatException e) {
            System.out.println("Error parsing project: " + e.getMessage());
            return null;
        }
    }

    /**
     * Save projects to file
     */
    public static boolean saveProjects(List<Project> projects) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(PROJECTS_FILE))) {
            for (Project proj : projects) {
                pw.println(proj.toFileFormat());
            }
            System.out.println("Successfully saved " + projects.size() + " projects to file.");
            return true;
        } catch (IOException e) {
            System.out.println("Error saving projects: " + e.getMessage());
            return false;
        }
    }
}
