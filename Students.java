// Parent class
class Student {

    int studentId;
    String studentName;

    // Constructor
    Student(int studentId, String studentName) {

        this.studentId = studentId;
        this.studentName = studentName;
    }

    // Parent method
    void displayDetails() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
    }
}

// Child class
class ScholarshipStudent extends Student {

    double scholarshipAmount;

    // Constructor
    ScholarshipStudent(int studentId, String studentName,
                       double scholarshipAmount) {

        super(studentId, studentName);

        this.scholarshipAmount = scholarshipAmount;
    }

    // Method overriding
    @Override
    void displayDetails() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Scholarship Amount: Rs. " + scholarshipAmount);
    }
}

// Main class
public class Students {

    public static void main(String[] args) {

        ScholarshipStudent s1 =
            new ScholarshipStudent(101, "Hari", 25000);

        s1.displayDetails();
    }
}