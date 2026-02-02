/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Phan Đức Hậu
 */
public class Developer implements Serializable {

    private String devId;
    private String fullName;
    private List<String> programmingLanguages;
    private double salary;

    public Developer() {
        this.programmingLanguages = new ArrayList<>();
    }

    public Developer(String devId, String fullName, List<String> programmingLanguages, double salary) {
        this.devId = devId;
        this.fullName = fullName;
        this.programmingLanguages = programmingLanguages;
        this.salary = salary;
    }

    // Getters and Setters
    public String getDevId() {
        return devId;
    }

    public void setDevId(String devId) {
        this.devId = devId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public List<String> getProgrammingLanguages() {
        return programmingLanguages;
    }

    public void setProgrammingLanguages(List<String> programmingLanguages) {
        this.programmingLanguages = programmingLanguages;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return String.format("%-10s %-25s %-30s $%.2f",
                devId, fullName, programmingLanguages.toString(), salary);
    }

    /**
     * Convert to file format
     */
    public String toFileFormat() {
        return devId + ", " + fullName + ", " + programmingLanguages.toString() + ", " + (int) salary;
    }
}
