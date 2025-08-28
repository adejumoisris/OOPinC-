package org.example;

public class Main {
    public static void main(String[] args) {

        Principal principal =   new Principal("Mrs. Ada", 55, "P001");
        Applicant applicant = new Applicant("Chinedu", 10, "A101");

        if (principal.admitApplicant(applicant)) {
            Student student = new Student(applicant.getName(), applicant.getAge(), "S101");
            Course math = new Course("Mathematics");
            Teacher teacher = new Teacher("Mr. Bayo", 40, "T201");

            System.out.println(teacher.teach(math));
            System.out.println(student.takeCourse(math));
        } else {
            System.out.println("Applicant not admitted");
        }
    }
}