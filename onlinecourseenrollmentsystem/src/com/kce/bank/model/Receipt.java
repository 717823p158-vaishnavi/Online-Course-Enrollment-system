package com.kce.bank.model;



public class Receipt {
    private Payment payment;

    public Receipt(Payment payment) {
        this.payment = payment;
    }

    public void printReceipt() {
        System.out.println("===== RECEIPT =====");
        System.out.println("Student: " + payment.getEnrollment().getStudent().getName());
        System.out.println("Course: " + payment.getEnrollment().getCourse().getTitle());
        System.out.println("Paid Amount: " + payment.getAmount());
        System.out.println("===================");
    }
}