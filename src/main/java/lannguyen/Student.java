package lannguyen;
//Student extends Person
//
//Additional fields: gradeLevel, gpa
//Methods: getSummary(), isOnHonorRoll()

public class Student extends Person {
    int gradeLevel;
    double gpa;

    public int getGradeLevel() {
        return gradeLevel;
    }

    public void setGradeLevel(int gradeLevel) {
        this.gradeLevel = gradeLevel;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public Student(String firstName, String lastName, int gradeLevel, double gpa) {
        super(firstName, lastName);
        this.gradeLevel = gradeLevel;
        this.gpa = gpa;

    }
    public boolean isHonorRoll() {
        return gpa >= 3.5;
    }

    @Override
    public String getSummary() {
        return "[Student] " + getFullName()
                + " | Grade Level: " + gradeLevel
                + " | GPA: " + gpa
                + " | Honor Roll: "
                + (isHonorRoll() ? "Yes" : "No");
    }
    }





