package org.example;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person implements Learnable {

    private List<Course> enrolledCourses = new ArrayList<>();

    public Student(String name, int age, String id) {
        super(name, age, id);
    }

    @Override
    public String takeCourse(Course course) {
        enrolledCourses.add(course);
        return "Enrolled in: " + course.getTitle();
    }
}
