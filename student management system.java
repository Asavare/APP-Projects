import java.sql.*;
import java.util.*;

public class StudentManagement {
    static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    static final String USER = "root"; // your MySQL username
    static final String PASS = "root"; // your MySQL password

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            con = DriverManager.getConnection(URL, USER, PASS);
            while (true) {
                System.out.println("\n--- Student Management System ---");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int ch = sc.nextInt();
                sc.nextLine();

                switch (ch) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        viewStudents();
                        break;
                    case 3:
                        updateStudent();
                        break;
                    case 4:
                        deleteStudent();
                        break;
                    case 5:
                        con.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void addStudent() throws SQLException {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter grade: ");
        String grade = sc.nextLine();

        PreparedStatement ps = con.prepareStatement("INSERT INTO students(name, age, grade) VALUES (?, ?, ?)");
        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, grade);
        ps.executeUpdate();
        System.out.println("Student added successfully!");
    }

    static void viewStudents() throws SQLException {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");
        System.out.println("\nID\tName\tAge\tGrade");
        while (rs.next()) {
            System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getInt(3) + "\t" + rs.getString(4));
        }
    }

    static void updateStudent() throws SQLException {
        System.out.print("Enter student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter new grade: ");
        String grade = sc.nextLine();

        PreparedStatement ps = con.prepareStatement("UPDATE students SET grade=? WHERE id=?");
        ps.setString(1, grade);
        ps.setInt(2, id);
        int rows = ps.executeUpdate();
        if (rows > 0)
            System.out.println("Student updated successfully!");
        else
            System.out.println("Student not found!");
    }

    static void deleteStudent() throws SQLException {
        System.out.print("Enter student ID to delete: ");
        int id = sc.nextInt();

        PreparedStatement ps = con.prepareStatement("DELETE FROM students WHERE id=?");
        ps.setInt(1, id);
        int rows = ps.executeUpdate();
        if (rows > 0)
            System.out.println("Student deleted successfully!");
        else
            System.out.println("Student not found!");
    }
}
