package org.example;

public class Teacher extends Staff implements Teachable {
    public Teacher(String name, int age, String id) {
        super(name, age, id);
    }

    @Override
    public String teach(Course course) {
        return "Teaching course: " + course.getTitle();
    }
}
