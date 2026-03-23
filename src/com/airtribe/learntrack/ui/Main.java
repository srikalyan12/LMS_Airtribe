package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.Scanner;

public class Main {

    static void inputScanner() throws EntityNotFoundException {
        Scanner sc = new Scanner(System.in);
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();
        while(true) {
            System.out.println("STUDENT: [0]Exit [1]Add [2]View [3]Search [4]Deactivate | COURSE: [5]Add [6]View | ENROLL: [7]Enroll [8]View [9]Update");
            System.out.print("Please Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();
            int _id;
            switch(choice) {
                case 1:
                    // Add Student String firstName, String lastName, String email, String batch, boolean active
                    System.out.print("Enter Fist Name: ");
                    String fName = sc.nextLine();
                    System.out.println();
                    System.out.print("Enter Last Name: ");
                    String lName = sc.nextLine();
                    System.out.println();
                    System.out.print("Enter the Email: ");
                    String email = sc.nextLine();
                    System.out.println();
                    System.out.print("Enter batch: ");
                    String batch = sc.nextLine();
                    System.out.println();
                    System.out.print("Enter is active true/false: ");
                    boolean active = sc.nextBoolean();
                    System.out.println();
                    int id = IdGenerator.getNextCourseId();
                    Student student = new Student(id, fName, lName, email, batch, active);
                    studentService.addStudent(student);
                    break;
                case 2:
                    for(Student s : studentService.listStudents()) {
                        System.out.println("=================");
                        System.out.println("Student ID : " + s.getId());
                        System.out.println("First Name : " + s.getFirstName());
                        System.out.println("Last Name : " + s.getLastName());
                        System.out.println("Email : " + s.getEmail());
                        System.out.println("Batch : " + s.getBatch());
                        System.out.println("Student Active : " + s.isActive());
                        System.out.println("=================");
                    }
                    break;

                case 3:
                    // Search Student
                    System.out.print("Enter Student ID you need to find: ");
                    _id = sc.nextInt();
                    studentService.findStudentById(_id);
                    break;

                case 4:
                    System.out.print("Enter Student ID you need need to make active or deactivate: ");
                    _id = sc.nextInt();
                    System.out.println();
                    System.out.print("1. Activate");
                    System.out.print("2. Deactivate");
                    int activeDeactivateFlag = sc.nextInt();
                    studentService.deactivateStudent(_id, activeDeactivateFlag == 1);
                    break;

                case 5:
                    // Add Course
                    System.out.print("Enter Course Name: ");
                    String courseName = sc.nextLine();
                    System.out.println();
                    System.out.print("Enter Course Description: ");
                    String description = sc.nextLine();
                    System.out.println();
                    System.out.print("Enter the Course Duration In Weeks: ");
                    int durationInWeeks = sc.nextInt();
                    System.out.println();
                    System.out.print("Enter Course is Active: 1. Active 2.Not Active");
                    int courseActive = sc.nextInt();
                    System.out.println();
                    _id = IdGenerator.getNextCourseId();
                    Course course = new Course(_id, courseName, description, durationInWeeks, courseActive == 1);
                    courseService.addCourse(course);
                    break;

                case 6:
                    // View Courses
                    for(Course c : courseService.getAllCourses()) {
                        System.out.println("=================");
                        System.out.println("Course ID : " + c.getId());
                        System.out.println("Course Name : " + c.getCourseName());
                        System.out.println("Course Description : " + c.getDescription());
                        System.out.println("Course Duration In Weeks : " + c.getDurationInWeeks());
                        System.out.println("Course Active : " + c.isActive());
                        System.out.println("=================");
                    }
                    break;

                case 7:
                    // Enroll Student
                    System.out.print("Enter Student Id which you need to enroll: ");
                    int studentId = sc.nextInt();
                    System.out.println();
                    System.out.print("Enter Course Id which you need to enroll: ");
                    int courseId = sc.nextInt();
                    sc.nextLine();
                    System.out.println();
                    System.out.print("Enter enrollment date: ");
                    String enrollmentDate = sc.nextLine();
                    System.out.println();
                    Enrollment enrollment = null;
                    try {
                        System.out.print("Enter Course is Active as ACTIVE or COMPLETED, or CANCELLED :");
                        String enrollmentActive = sc.nextLine().toUpperCase().trim();
                        System.out.println();
                        EnrollmentStatus enrollmentActiveCheck = EnrollmentStatus.valueOf(enrollmentActive);
                        _id = IdGenerator.getNextEnrollmentId();
                        enrollment = new Enrollment(_id, studentId,courseId, enrollmentDate, enrollmentActiveCheck);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid status entered. Please use ACTIVE, COMPLETED, or CANCELLED.");
                    }
                    enrollmentService.enrollStudent(enrollment);
                    break;

                case 8:
                    // View Enrollments
                    System.out.print("Enter Student ID you need to view enrollemnt: ");
                    _id = sc.nextInt();
                    Enrollment e = enrollmentService.getEnrollmentsByStudentId(_id);
                    System.out.println("=================");
                    System.out.println("Course ID : " + e.getCourseId());
                    System.out.println("Student ID : " + e.getStudentId());
                    System.out.println("EnrollmentDate Date " + e.getEnrollmentDate());
                    System.out.println("EnrollmentDate Status : " + e.getStatus());
                    System.out.println("=================");
                    break;

                case 9:
                    // Update Enrollment Status
                    try {
                        System.out.println("Enter Enrollment Id which you need to change status");
                        _id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Course is Active as ACTIVE or COMPLETED, or CANCELLED :");
                        String enrollmentActive = sc.nextLine().toUpperCase().trim();
                        System.out.println();
                        EnrollmentStatus enrollmentActiveCheck = EnrollmentStatus.valueOf(enrollmentActive);
                        enrollmentService.updateEnrollmentStatus(_id, enrollmentActiveCheck);
                    } catch (IllegalArgumentException ex) {
                        System.out.println("Invalid status entered. Please use ACTIVE, COMPLETED, or CANCELLED.");
                    }
                    break;

                case 0:
                    System.exit(0);

                default:
                    // invalid input
            }
        }
    }

    public static void main(String[] args) {
        try {
            inputScanner();
        } catch (Exception exception) {
            try {
                System.out.println("Invalid input");
                inputScanner();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

    }
}