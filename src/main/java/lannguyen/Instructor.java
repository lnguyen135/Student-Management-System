package lannguyen;

import java.util.ArrayList;

///Instructor extends Person
////
////Additional fields: department
////Methods: getSummary(), createAnnouncement(String message)
////Instructor should also be able to hold a list of assigned Student objects with the ability to add students and print a roster.
////
////Dr. Rivera's Roster:
////  - Jordan Smith | Grade Level: 2 | GPA: 3.8
////  - Marcus Brown | Grade Level: 1 | GPA: 2.9
///
public class Instructor extends Person {
    String department;

    private ArrayList<Student> students;

    public Instructor(String firstName, String lastName, String department) {
        super(firstName, lastName);
        this.department = department;
        this.students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void printRoster() {
        System.out.println(getFullName() + "'s Roster:");
        for (Student s : students) {
            System.out.println("  - " + s.getSummary());
        }
    }

    @Override
    public String getSummary() {
        return "[Instructor] " + getFullName()
                + " | Department: " + department;
    }
}