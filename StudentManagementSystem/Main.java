
import java.util.*;
import java.sql.*;

class Student {
    private int studentId;
    private String studentName;
    private double marks;

    Student(int studentId, String studentName, double marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Marks: " + marks);
    }
}

class ScholarshipStudent extends Student {
    double scholarshipAmount;

    ScholarshipStudent(int id, String name, double marks, double amount) {
        super(id, name, marks);
        scholarshipAmount = amount;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Scholarship Amount: " + scholarshipAmount);
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);

    // SECTION A

    static void evenOdd() {
        System.out.print("Enter number: ");
        int n = sc.nextInt();

        String result = (n % 2 == 0) ? "Even" : "Odd";
        System.out.println(result);
    }

    static void largest() {
        System.out.print("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a >= b && a >= c)
            System.out.println("Largest: " + a);
        else if (b >= a && b >= c)
            System.out.println("Largest: " + b);
        else
            System.out.println("Largest: " + c);
    }

    static void multiplicationTable() {
        System.out.print("Enter number: ");
        int n = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }

    static void sumOfDigits() {
        System.out.print("Enter number: ");
        int n = Math.abs(sc.nextInt());
        int sum = 0;

        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }

        System.out.println("Sum of digits: " + sum);
    }

    static void palindrome() {
        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int original = n;
        int reverse = 0;

        while (n > 0) {
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n /= 10;
        }

        if (original >= 0 && original == reverse)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }

    // SECTION C - QUESTION 1

    static void studentClass() {
        Student s = new Student(101, "Arun", 85.5);
        s.displayDetails();
    }

    // SECTION C - QUESTION 2

    static void inheritance() {
        ScholarshipStudent s =
            new ScholarshipStudent(102, "Rahul", 90, 10000);

        s.displayDetails();
    }

    // SECTION D - INSERT STUDENT

    static void addStudent() {
        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String query = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, dept);
            ps.setDouble(5, marks);

            int rows = ps.executeUpdate();

            System.out.println(rows + " Student Inserted");

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DISPLAY STUDENTS

    static void viewStudents() {
        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String query = "SELECT * FROM students";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println("Student ID: " + rs.getInt("student_id"));
                System.out.println("Student Name: " + rs.getString("student_name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Marks: " + rs.getDouble("marks"));
                System.out.println("----------------------");
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // UPDATE STUDENT

    static void updateStudent() {
        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String query = "UPDATE students SET marks = ? WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Marks: ");
            double marks = sc.nextDouble();

            ps.setDouble(1, marks);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Student Updated Successfully");
            else
                System.out.println("Student Not Found");

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DELETE STUDENT

    static void deleteStudent() {
        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String query = "DELETE FROM students WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Student Deleted Successfully");
            else
                System.out.println("Student Not Found");

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // MAIN METHOD

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== QUESTION PAPER PROGRAM =====");
            System.out.println("1. Even or Odd");
            System.out.println("2. Largest of Three Numbers");
            System.out.println("3. Multiplication Table");
            System.out.println("4. Sum of Digits");
            System.out.println("5. Palindrome");
            System.out.println("6. Student Class");
            System.out.println("7. Inheritance and Method Overriding");
            System.out.println("8. Add Student");
            System.out.println("9. Display Students");
            System.out.println("10. Update Student");
            System.out.println("11. Delete Student");
            System.out.println("12. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    evenOdd();
                    break;

                case 2:
                    largest();
                    break;

                case 3:
                    multiplicationTable();
                    break;

                case 4:
                    sumOfDigits();
                    break;

                case 5:
                    palindrome();
                    break;

                case 6:
                    studentClass();
                    break;

                case 7:
                    inheritance();
                    break;

                case 8:
                    addStudent();
                    break;

                case 9:
                    viewStudents();
                    break;

                case 10:
                    updateStudent();
                    break;

                case 11:
                    deleteStudent();
                    break;

                case 12:
                    System.out.println("Program Ended");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
