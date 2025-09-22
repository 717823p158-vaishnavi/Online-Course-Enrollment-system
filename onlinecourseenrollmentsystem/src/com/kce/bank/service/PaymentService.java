package com.kce.bank.service;



import com.kce.bank.model.*;

public class PaymentService {
    public Payment makePayment(Enrollment enrollment) {
        Student student = enrollment.getStudent();
        Course course = enrollment.getCourse();

        double discount = course.getFee() * student.getDiscount();
        double finalFee = course.getFee() - discount;

        return new Payment(enrollment, finalFee);
    }
}
