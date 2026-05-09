package com.jasmine.appointmentscheduler.model;

public class ClassSlot {
    private int slotId;
    private int classId;
    private int instructorId;
    private String className;
    private String instructorName;
    private String classDate;
    private String startTime;
    private String endTime;
    private int capacity;
    private int spotsBooked;
    private int spotsRemaining;

    public ClassSlot() {}

    public int getSlotId() { return slotId; }
    public void setSlotId(int slotId) { this.slotId = slotId; }

    public int getClassId() { return classId; }
    public void setClassId(int classId) { this.classId = classId; }

    public int getInstructorId() { return instructorId; }
    public void setInstructorId(int instructorId) { this.instructorId = instructorId; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public String getInstructorName() { return instructorName; }
    public void setInstructorName(String instructorName) { this.instructorName = instructorName; }

    public String getClassDate() { return classDate; }
    public void setClassDate(String classDate) { this.classDate = classDate; }

    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }

    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public int getSpotsBooked() { return spotsBooked; }
    public void setSpotsBooked(int spotsBooked) { this.spotsBooked = spotsBooked; }

    public int getSpotsRemaining() { return spotsRemaining; }
    public void setSpotsRemaining(int spotsRemaining) { this.spotsRemaining = spotsRemaining; }
}