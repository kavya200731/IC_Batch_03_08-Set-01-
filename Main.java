class Student {

    // Private variables
    private int studentId;
    private String studentName;
    private double marks;

    // Parameterized constructor
    public Student(int studentId, String studentName, double marks) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.marks = marks;
    }

    // Getter methods
    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public double getMarks() {
        return marks;
    }

    // Setter methods
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    // Display method
    public void displayDetails() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Marks: " + marks);
    }
}

public class Main {

    public static void main(String[] args) {

        // Creating object
        Student s1 = new Student(101, "Hari", 90.5);

        // Display details
        s1.displayDetails();
    }
}