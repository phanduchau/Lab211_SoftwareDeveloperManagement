/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author Phan Đức Hậu
 */
public class Project implements Serializable {

    private String projectId;
    private String devId;
    private String projectName;
    private int duration; // in months
    private Date startDate;

    public Project() {
    }

    public Project(String projectId, String devId, String projectName, int duration, Date startDate) {
        this.projectId = projectId;
        this.devId = devId;
        this.projectName = projectName;
        this.duration = duration;
        this.startDate = startDate;
    }

    // Getters and Setters
    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public String getDevId() {
        return devId;
    }

    public void setDevId(String devId) {
        this.devId = devId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return String.format("%-10s %-10s %-25s %-8d %s",
                projectId, devId, projectName, duration, sdf.format(startDate));
    }

    /**
     * Convert to file format
     */
    public String toFileFormat() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return projectId + ", " + devId + ", " + projectName + ", " + duration + ", " + sdf.format(startDate);
    }
}
