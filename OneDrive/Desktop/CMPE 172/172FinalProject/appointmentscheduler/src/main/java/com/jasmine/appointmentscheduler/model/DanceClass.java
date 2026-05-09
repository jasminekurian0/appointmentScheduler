package com.jasmine.appointmentscheduler.model;

public class DanceClass {
    private int classId;
    private String className;
    private String description;
    private int durationMinutes;
    private String difficultyLevel;

    public DanceClass() {}

    public DanceClass(int classId, String className, String description, int durationMinutes, String difficultyLevel) {
        this.classId = classId;
        this.className = className;
        this.description = description;
        this.durationMinutes = durationMinutes;
        this.difficultyLevel = difficultyLevel;
    }

    public int getClassId() { return classId; }
    public void setClassId(int classId) { this.classId = classId; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }

    public String getDifficultyLevel() { return difficultyLevel; }
    public void setDifficultyLevel(String difficultyLevel) { this.difficultyLevel = difficultyLevel; }
}