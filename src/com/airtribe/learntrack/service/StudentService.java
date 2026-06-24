package com.airtribe.learntrack.service;

import java.util.ArrayList;

import com.airtribe.learntrack.entity.Student;

public class StudentService {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public void removeStudent(int id) {

        for (Student student : students) {

            if (student.getId() == id) {
                students.remove(student);
                System.out.println("Student removed.");
                return;
            }
        }

        System.out.println("Student not found.");
    }

    public void updateStudent(int id, String batch) {

        for (Student student : students) {

            if (student.getId() == id) {
                student.setBatch(batch);
                System.out.println("Student updated.");
                return;
            }
        }

        System.out.println("Student not found.");
    }

    public void listStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    public Student searchStudentById(int id) {

        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            } else {
                System.out.println("no Student Found");
            }
        }
        return null;
    }

    public Student searchStudentByName(String name) {

        for (Student student : students) {
            if (student.getFirstName().equalsIgnoreCase(name)) {
                return student;
            }
        }

        return null;
    }

}