package com.kce.bank.model;

public class Payment {
    private Enrollment enrollment;
    private double amount;

    public Payment(Enrollment enrollment, double amount) {
        this.enrollment = enrollment;
        this.amount = amount;
    }

    public Enrollment getEnrollment() { return enrollment; }
    public double getAmount() { return amount; }
}