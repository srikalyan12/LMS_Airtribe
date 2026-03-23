package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;

import java.util.ArrayList;

public class CourseService {
    private ArrayList<Course> course = new ArrayList<>();

    public void addCourse(Course c) {
        course.add(c);
    }

    public ArrayList<Course> getAllCourses() {
        return course;
    }

    public Course findCourseById(int id) {
        for(Course c : course) {
            if(c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public void toggleCourseActive(int id, boolean isActive) {
        Course c = findCourseById(id);
        if (c != null) {
            c.setActive(isActive);
        }
    }
 }
