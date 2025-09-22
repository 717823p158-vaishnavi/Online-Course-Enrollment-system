package com.kce.bank.model;


public class PremiumStudent extends Student {
    public PremiumStudent(String studentId, String name) {
        super(studentId, name);
    }

    @Override
    public double getDiscount() {
        return 0.2; // 20% discount
    }
}