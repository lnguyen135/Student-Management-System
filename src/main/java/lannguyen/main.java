package lannguyen;
//Dr. Rivera's Roster:
//  - Jordan Smith | Grade Level: 2 | GPA: 3.8
//  - Marcus Brown | Grade Level: 1 | GPA: 2.9
//In your Main class, create a mix of Student and Instructor objects, store them in a single list, and print each one's summary.
//Example Output

/// // [Student] Jordan Smith | Grade Level: 2 | GPA: 3.8 | Honor Roll: Yes
/// // [Student] Marcus Brown | Grade Level: 1 | GPA: 2.9 | Honor Roll: No
/// // [Instructor] Dr. Rivera | Department: Computer Science
///
public class main {
    public static void main(String[] args) {

        Student s1 = new Student("Jordan", "Smith", 2, 3.8);
        Student s2 = new Student("Marcus", "Brown", 1, 2.9);

        Instructor inst1 = new Instructor("Dr.", "Rivera", "Computer Science");

        // Add students to instructor roster
        inst1.addStudent(s1);
        inst1.addStudent(s2);

        // Create school and add all
        School mySchool = new School();
        mySchool.addStudent(s1);
        mySchool.addStudent(s2);
        mySchool.addInstructor(inst1);

        // Print full directory
        mySchool.printDirectory();

        System.out.println("================================");

        // Optional: Print instructor roster
        inst1.printRoster();
    }
}