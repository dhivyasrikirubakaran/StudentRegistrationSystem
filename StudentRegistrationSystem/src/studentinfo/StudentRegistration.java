package studentinfo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class StudentRegistration {

    // JDBC connection details
    static final String DB_URL = "jdbc:mysql://localhost:3306/student_registration_db"; // your DB
    static final String USER = "root"; // MySQL username
    static final String PASS = "root19"; // Replace with your MySQL password

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection con = DriverManager.getConnection(DB_URL, USER, PASS);
            con.setAutoCommit(true); // enable auto-commit

            System.out.println("Connected to MySQL successfully!");

            boolean running = true;
            while (running) {
                System.out.println("\n--- Student Registration System ---");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Exit");
                System.out.print("Choose an option: ");
                String choice = sc.nextLine(); // read as string to avoid Scanner issues

                switch (choice) {
                    case "1":
                        // Add Student
                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Roll Number: ");
                        String rollNumber = sc.nextLine(); // roll_number is VARCHAR(20)

                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();

                        // Insert into table 'student'
                        String sqlInsert = "INSERT INTO student (name, roll_number, department) VALUES (?, ?, ?)";
                        PreparedStatement pst = con.prepareStatement(sqlInsert);
                        pst.setString(1, name);
                        pst.setString(2, rollNumber);
                        pst.setString(3, dept);
                        pst.executeUpdate();

                        System.out.println("Student added successfully!");
                        break;

                    case "2":
                        // View All Students
                        String sqlSelect = "SELECT * FROM student";
                        PreparedStatement pstSelect = con.prepareStatement(sqlSelect);
                        ResultSet rs = pstSelect.executeQuery();

                        System.out.println("\nID | Name | Roll Number | Department");
                        System.out.println("--------------------------------------");
                        while (rs.next()) {
                            System.out.printf("%d | %s | %s | %s\n",
                                    rs.getInt("id"),
                                    rs.getString("name"),
                                    rs.getString("roll_number"),
                                    rs.getString("department"));
                        }
                        break;

                    case "3":
                        running = false;
                        System.out.println("Exiting system...");
                        break;

                    default:
                        System.out.println("Invalid option. Please try again.");
                        break;
                }
            }

            // Close resources
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}