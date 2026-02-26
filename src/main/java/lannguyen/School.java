package lannguyen;

import java.util.ArrayList;
import java.util.List;
//School class that holds a list of Student objects and a list of Instructor objects.
// It should support adding both and printing a full directory.
class School {

    private ArrayList<Student> students;
    private ArrayList<Instructor> instructors;

    public School() {
        students = new ArrayList<>();
        instructors = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void addInstructor(Instructor instructor) {
        instructors.add(instructor);
    }

    public void printDirectory() {
        System.out.println("School Directory: ");

        for (Student s : students) {
            System.out.println(s.getSummary());
        }
        for (Instructor i : instructors) {
            System.out.println(i.getSummary());
        }
    }
}