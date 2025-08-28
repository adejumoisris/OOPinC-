package org.example;

public class Principal extends Staff{

    public Principal(String name, int age, String id) {
        super(name, age, id);
    }

    public boolean admitApplicant(Applicant applicant) {
        return applicant.getAge() >= 10;
    }

    public String expelStudent(Student student) {
        return "Student " + student.getName() + " has been expelled.";
    }
}
