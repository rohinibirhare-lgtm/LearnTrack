package com.airtribe.learntrack.ui;

import java.time.LocalDate;
import java.util.Scanner;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        boolean exit = false;

        while (!exit) {

            System.out.println("\n===== LearnTrack =====");

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Deactivate Student");

            System.out.println("5. Add Course");
            System.out.println("6. View Courses");
            System.out.println("7. Activate Course");
            System.out.println("8. Deactivate Course");

            System.out.println("9. Enroll Student");
            System.out.println("10. View Student Enrollments");
            System.out.println("11. Complete Enrollment");
            System.out.println("12. Cancel Enrollment");

            System.out.println("0. Exit");

            System.out.print("Enter choice : ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    // Add Student
                    scanner.nextLine(); // Consume the leftover newline

                    System.out.print("Enter First Name: ");
                    String firstName = scanner.nextLine();

                    System.out.print("Enter Last Name: ");
                    String lastName = scanner.nextLine();

                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Enter Batch: ");
                    String batch = scanner.nextLine();

                    Student student = new Student(
                            IdGenerator.getNextStudentId(),
                            firstName,
                            lastName,
                            email,
                            batch,
                            true);

                    studentService.addStudent(student);

                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    studentService.listStudents();
                    break;

                case 3:
                    // Search Student
                    System.out.println("Search By:");
                    System.out.println("1. ID");
                    System.out.println("2. First Name");

                    int option = scanner.nextInt();
                    scanner.nextLine();

                    Student serchStudent = null;

                    if (option == 1) {

                        System.out.print("Enter Student ID: ");
                        int searchId = scanner.nextInt();

                        serchStudent = studentService.searchStudentById(searchId);

                    } else if (option == 2) {

                        System.out.print("Enter First Name: ");
                        String searchName = scanner.nextLine();

                        serchStudent = studentService.searchStudentByName(searchName);

                    } else {

                        System.out.println("Invalid search option.");
                        break;
                    }

                    if (serchStudent != null) {
                        System.out.println("\nStudent Found:");
                        System.out.println(serchStudent);
                    } else {
                        System.out.println("Student not found.");
                    }

                    break;

                case 4:

                    System.out.print("Enter Student ID to deactivate: ");
                    int studentId = scanner.nextInt();
                    Student studentToDeactivate = studentService.searchStudentById(studentId);
                    if (studentToDeactivate != null) {
                        studentToDeactivate.setActive(false);
                        System.out.println("Student deactivated successfully!");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 5:
                    scanner.nextLine();
                    System.out.println("Enter Course Name: ");
                    String courseName = scanner.nextLine();

                    System.out.println("Enter Course Description: ");
                    String description = scanner.nextLine();

                    System.out.println("Enter Duration In Weeks: ");
                    String durationInWeeks = scanner.nextLine();

                    Course course = new Course(
                            IdGenerator.getNextCourseId(),
                            courseName,
                            description,
                            durationInWeeks,
                            true);

                    courseService.addCourse(course);
                    System.out.println("Course added successfully!");
                    break;

                case 6:
                    courseService.listCourses();
                    break;

                case 7:
                    scanner.nextLine(); 
                    System.out.println("Enter Course ID to Active");
                    int activeCourseId = scanner.nextInt();
                    Course courseToActive = courseService.searchCourseById(activeCourseId);
                    if (courseToActive != null) {
                        courseToActive.setActive(true);
                        System.out.println("Course Active SuccessfullY!");
                    }
                    break;

                case 8:
                    scanner.nextLine(); 
                    System.out.println("Enter Course ID to Deactive");
                    int courseId = scanner.nextInt();
                    Course courseToDeactive = courseService.searchCourseById(courseId);
                    if (courseToDeactive != null) {
                        courseToDeactive.setActive(false);
                        System.out.println("Course Deactive Successfully!");
                    }
                    break;

                case 9:
                    scanner.nextLine(); 
                    System.out.println("Enter Student Id for Enrollment");
                    int studentEnrollmentId = scanner.nextInt();

                    System.out.println("Enter Course Id for Enrollment");
                    int courseEnrollmentId = scanner.nextInt();

                    System.out.println("Enter Enrollment Date (yyyy-MM-dd):");
                    LocalDate enrollmentDate = LocalDate.parse(scanner.next());

                    Enrollment enrollment = new Enrollment(
                            IdGenerator.getNextEnrollmentId(),
                            studentEnrollmentId,
                            courseEnrollmentId,
                            enrollmentDate,
                            EnrollmentStatus.ACTIVE);
                            
                    enrollmentService.addEnrollStudent(enrollment);

                    System.out.println("Student Enroll SuccessFully!");
                    break;

                case 10:
                    enrollmentService.listEnrollment();
                    break;

                case 11:
                    scanner.nextLine();
                    System.out.println("Enter Complete Enroll Student ID:");
                    int enrollStudentID = scanner.nextInt();
                    Enrollment enrollStudentComplete = enrollmentService.serchEnrollStudent(enrollStudentID);

                    if(enrollStudentComplete != null){
                        enrollStudentComplete.setStatus(EnrollmentStatus.COMPLETED);
                    }
                    System.out.println("Student Enrollments Complete");
                    break;

                case 12:
                    scanner.nextLine();
                    System.out.println("Enter Cancel Enroll Student ID:");
                    int cancleEnrollmentStudentID = scanner.nextInt();
                    Enrollment enrollStudentCancelled = enrollmentService.serchEnrollStudent(cancleEnrollmentStudentID);

                    if(enrollStudentCancelled != null){
                        enrollStudentCancelled.setStatus(EnrollmentStatus.CANCELLED);
                    }
                    System.out.println("Student Enrollments Complete");
                    break;

                case 0:
                    exit = true;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
}