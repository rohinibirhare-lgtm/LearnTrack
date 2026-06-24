package com.airtribe.learntrack.service;

import java.util.ArrayList;

import com.airtribe.learntrack.entity.Enrollment;

public class EnrollmentService {
    private ArrayList<Enrollment> enrollments = new ArrayList<>();

    public void addEnrollStudent(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    public void listEnrollment() {

        for (Enrollment enrollment : enrollments) {
            System.out.println(enrollment);
        }
    }

    public Enrollment serchEnrollStudent(int id){
        for (Enrollment enrollStudent : enrollments) {
            if (enrollStudent.getId() == id) {
                return enrollStudent;
            } else {
                System.out.println("Enroll Student Not Found");
            }
        }
        return null;
    }

}