package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;

import java.util.ArrayList;

public class StudentService {
    private ArrayList<Student> student = new ArrayList<>();

    public void addStudent(Student s) {
        student.add(s);
//        System.out.println("=================");
//        System.out.println("User Add");
//        System.out.println("=================");
    }

    public Student findStudentById(int id) {
        for(Student s : student) {
            if(s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public void deactivateStudent(int id, boolean isActive) {
        Student s = findStudentById(id);
        if(s != null) {
                s.setActive(isActive);
            }
    }

    public ArrayList<Student> listStudents() {
        return student;
    }
}
