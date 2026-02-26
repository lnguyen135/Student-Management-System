package lannguyen;
//Fields: id, firstName, lastName, email
//Method: getSummary()
/*Requirements
All fields must be private
All classes require a constructor
Person must be abstract
getSummary() must be overridden in each subclass
No instanceof checks in your loop*/

abstract class Person {
    private int id;
    private String firstName;
    private String lastName;
    private String email;

    public Person(String firstName, String lastName) {

        this.firstName = firstName;
        this.lastName = lastName;

    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public abstract String getSummary();
}