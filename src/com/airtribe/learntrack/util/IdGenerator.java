package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int studentIdCounter = 999;
    private static int courseIdCounter = 999;
    private static int enrollmentIdCounter = 999;

    public static int getNextStudentId() {
        studentIdCounter += 1;
        return studentIdCounter;
    }

    public static int getNextEnrollmentId() {
        enrollmentIdCounter += 1;
        return enrollmentIdCounter;
    }

    public static int getNextCourseId() {
        courseIdCounter += 1;
        return courseIdCounter;
    }
}
