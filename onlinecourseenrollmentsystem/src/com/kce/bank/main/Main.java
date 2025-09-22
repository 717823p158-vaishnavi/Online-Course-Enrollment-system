package com.kce.bank.main;

import com.kce.bank.model.*;
import com.kce.bank.service.*;
import com.kce.bank.exception.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();
        PaymentService paymentService = new PaymentService();

        List<Student> students = new ArrayList<>();
        List<Enrollment> enrollments = new ArrayList<>();  // 🔹 keep track of enrollments

        while (true) {
            System.out.println("\n=== Course Enrollment System ===");
            System.out.println("1. Add Course");
            System.out.println("2. Add Student");
            System.out.println("3. Enroll in Course");
            System.out.println("4. Make Payment");
            System.out.println("5. Display Courses");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Course ID: ");
                    String id = sc.next();
                    System.out.print("Enter Title: ");
                    String title = sc.next();
                    System.out.print("Enter Capacity: ");
                    int cap = sc.nextInt();
                    System.out.print("Enter Fee: ");
                    double fee = sc.nextDouble();
                    courseService.addCourse(new Course(id, title, cap, fee));
                    System.out.println("Course added.");
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    String sid = sc.next();
                    System.out.print("Enter Name: ");
                    String sname = sc.next();
                    System.out.print("Premium Student? (y/n): ");
                    String ans = sc.next();
                    Student st = ans.equalsIgnoreCase("y") ? new PremiumStudent(sid, sname) : new Student(sid, sname);
                    students.add(st);
                    System.out.println("Student added.");
                    break;

                case 3: // 🔹 Only Enrollment (no payment here)
                    System.out.print("Enter Student ID: ");
                    String studId = sc.next();
                    Student found = null;
                    for (Student s : students) {
                        if (s.getStudentId().equals(studId)) found = s;
                    }
                    if (found == null) {
                        System.out.println("Student not found!");
                        break;
                    }
                    System.out.print("Enter Course ID: ");
                    String cid = sc.next();
                    Course course = courseService.findCourse(cid);
                    if (course == null) {
                        System.out.println("Course not found!");
                        break;
                    }
                    try {
                        Enrollment enrollment = enrollmentService.enroll(found, course);
                        enrollments.add(enrollment); // save enrollment for later payment
                        System.out.println("Enrollment successful! Please make payment separately.");
                    } catch (CourseFullException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4: // 🔹 Separate Make Payment
                    System.out.print("Enter Student ID: ");
                    String psid = sc.next();
                    System.out.print("Enter Course ID: ");
                    String pcid = sc.next();

                    Enrollment target = null;
                    for (Enrollment e : enrollments) {
                        if (e.getStudent().getStudentId().equals(psid) &&
                            e.getCourse().getCourseId().equals(pcid)) {
                            target = e;
                        }
                    }
                    if (target == null) {
                        System.out.println("No enrollment found for this student in this course!");
                        break;
                    }

                    Payment payment = paymentService.makePayment(target);
                    Receipt receipt = new Receipt(payment);
                    receipt.printReceipt();
                    break;

                case 5:
                    for (Course c : courseService.getCourses()) {
                        System.out.println(c);
                    }
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
            }
        }
    }
}