package com.kce.bank.model;


public class Student {
    private String studentId;
    private String name;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }

    public double getDiscount() {
        return 0.0; // Normal students no discount
    }

    @Override
    public String toString() {
        return studentId + " - " + name;
    }
}