package database;

import model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class StudentDAO {

    public static void addStudent(Student student) {

        try {

            Connection connection =
                    DBConnection.getConnection();

            String query =
                    "INSERT INTO students VALUES (?, ?, ?, ?)";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setString(1, student.getId());

            ps.setString(2, student.getName());

            ps.setString(3, student.getDepartment());

            ps.setString(4, student.getMarks());

            ps.executeUpdate();

            System.out.println(
                    "Student Added To Database"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public static ArrayList<Student> getAllStudents() {

        ArrayList<Student> students =
                new ArrayList<>();

        try {

            Connection connection =
                    DBConnection.getConnection();

            String query =
                    "SELECT * FROM students";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                Student student =
                        new Student(
                                rs.getString("id"),
                                rs.getString("name"),
                                rs.getString("department"),
                                rs.getString("marks")
                        );

                students.add(student);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return students;
    }

    public static void deleteStudent(String id) {

        try {

            Connection connection =
                    DBConnection.getConnection();

            String query =
                    "DELETE FROM students WHERE id = ?";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setString(1, id);

            ps.executeUpdate();

            System.out.println(
                    "Student Deleted Successfully"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public static void updateStudent(Student student) {

        try {

            Connection connection =
                    DBConnection.getConnection();

            String query =
                    "UPDATE students SET " +
                            "name = ?, " +
                            "department = ?, " +
                            "marks = ? " +
                            "WHERE id = ?";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setString(1, student.getName());

            ps.setString(2, student.getDepartment());

            ps.setString(3, student.getMarks());

            ps.setString(4, student.getId());

            ps.executeUpdate();

            System.out.println(
                    "Student Updated Successfully"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public static int getTotalStudents() {

        int total = 0;

        try {

            Connection connection =
                    DBConnection.getConnection();

            String query =
                    "SELECT COUNT(*) FROM students";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                total = rs.getInt(1);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return total;
    }

    public static int getTopperMarks() {

        int marks = 0;

        try {

            Connection connection =
                    DBConnection.getConnection();

            String query =
                    "SELECT MAX(marks) FROM students";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                marks = rs.getInt(1);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return marks;
    }

    public static int getAverageMarks() {

        int avg = 0;

        try {

            Connection connection =
                    DBConnection.getConnection();

            String query =
                    "SELECT AVG(marks) FROM students";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                avg = rs.getInt(1);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return avg;
    }

    public static int getDepartmentCount() {

        int count = 0;

        try {

            Connection connection =
                    DBConnection.getConnection();

            String query =
                    "SELECT COUNT(DISTINCT department) " +
                            "FROM students";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                count = rs.getInt(1);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return count;
    }
}
