package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;

import java.util.ArrayList;

public class EnrollmentService {
    ArrayList<Enrollment> enrollment = new ArrayList<>();

    public void enrollStudent(Enrollment e) {
        enrollment.add(e);
    }

    public Enrollment getEnrollmentsByStudentId(int studentId) {
        for(Enrollment e : enrollment) {
            if(e.getStudentId() == studentId) {
                return e;
            }
        }
        return null;
    }

    public void updateEnrollmentStatus(int id, EnrollmentStatus status) {
        for(Enrollment e : enrollment) {
            if(e.getId() == id) {
                e.setStatus(status);
            }
        }
    }
}
