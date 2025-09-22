package com.kce.bank.service;



import com.kce.bank.exception.CourseFullException;
import com.kce.bank.model.*;

public class EnrollmentService {
    public Enrollment enroll(Student student, Course course) throws CourseFullException {
        if (course.getCapacity() <= 0) {
            throw new CourseFullException("Course is full!");
        }
        course.reduceCapacity();
        return new Enrollment(student, course);
    }
}