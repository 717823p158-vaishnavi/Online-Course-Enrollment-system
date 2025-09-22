package com.kce.bank.model;



public class Course {
    private String courseId;
    private String title;
    private int capacity;
    private double fee;

    public Course(String courseId, String title, int capacity, double fee) {
        this.courseId = courseId;
        this.title = title;
        this.capacity = capacity;
        this.fee = fee;
    }

    public String getCourseId() { return courseId; }
    public String getTitle() { return title; }
    public int getCapacity() { return capacity; }
    public double getFee() { return fee; }

    public void reduceCapacity() {
        if (capacity > 0) capacity--;
    }

    @Override
    public String toString() {
        return courseId + " - " + title + " (Seats: " + capacity + ", Fee: " + fee + ")";
    }
}