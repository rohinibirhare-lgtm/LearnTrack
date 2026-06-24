package com.airtribe.learntrack.service;

import java.util.ArrayList;
import com.airtribe.learntrack.entity.Course;

public class CourseService {

    private ArrayList<Course> courses = new ArrayList<>();

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(int id) {

        courses.removeIf(course -> course.getId() == id);
    }

    public void listCourses() {

        for (Course course : courses) {
            System.out.println(course);
        }
    }

    public Course searchCourseById(int id){
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            } else {
                System.out.println("no Course Found");
            }
        }
        return null;
    }
}