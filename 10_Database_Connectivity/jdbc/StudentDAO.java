import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

    public void addStudent(Student s) {
        String sql = "INSERT INTO students (name, email, course, marks, city) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            setStudent(ps, s);
            ps.executeUpdate();
            System.out.println("Student added.");

        } catch (SQLException e) {
            System.out.println("Could not add student: " + e.getMessage());
        }
    }

    public static void addStudent(Connection con, Student s) throws SQLException {
        String sql = "INSERT INTO students (name, email, course, marks, city) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            setStudent(ps, s);
            ps.executeUpdate();
        }
    }

    private static void setStudent(PreparedStatement ps, Student s) throws SQLException {
        ps.setString(1, s.getName());
        ps.setString(2, s.getEmail());
        ps.setString(3, s.getCourse());
        ps.setDouble(4, s.getMarks());
        ps.setString(5, s.getCity());
    }

    public void showAllStudents() {
        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            showRows(rs);

        } catch (SQLException e) {
            System.out.println("Could not display students: " + e.getMessage());
        }
    }

    public void searchById(int id) {
        String sql = "SELECT * FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                showRows(rs);
            }

        } catch (SQLException e) {
            System.out.println("Search failed: " + e.getMessage());
        }
    }

    public void updateMarks(int id, double marks) {
        String sql = "UPDATE students SET marks = ? WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, marks);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Marks updated.");
            } else {
                System.out.println("Student not found.");
            }

        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }

    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted.");
            } else {
                System.out.println("Student not found.");
            }

        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
        }
    }

    public void searchByCourse(String course) {
        String sql = "SELECT * FROM students WHERE course = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, course);

            try (ResultSet rs = ps.executeQuery()) {
                showRows(rs);
            }

        } catch (SQLException e) {
            System.out.println("Course search failed: " + e.getMessage());
        }
    }

    public void showAboveMarks(double marks) {
        String sql = "SELECT * FROM students WHERE marks > ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, marks);

            try (ResultSet rs = ps.executeQuery()) {
                showRows(rs);
            }

        } catch (SQLException e) {
            System.out.println("Report failed: " + e.getMessage());
        }
    }

    public static void showAboveReport(Connection con, double marks) throws SQLException {
        String sql = "SELECT * FROM students WHERE marks > ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, marks);

            try (ResultSet rs = ps.executeQuery()) {
                showRows(rs);
            }
        }
    }

    public static void showBelowMarks(Connection con, double marks) throws SQLException {
        String sql = "SELECT * FROM students WHERE marks < ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, marks);

            try (ResultSet rs = ps.executeQuery()) {
                showRows(rs);
            }
        }
    }

    public static void showAverageMarks(Connection con) throws SQLException {
        String sql = "SELECT AVG(marks) AS average_marks FROM students";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("Average marks: " + rs.getDouble("average_marks"));
            }
        }
    }

    private static void showRows(ResultSet rs) throws SQLException {
        boolean found = false;

        while (rs.next()) {
            found = true;
            System.out.println(
                "ID: " + rs.getInt("student_id")
                + ", Name: " + rs.getString("name")
                + ", Email: " + rs.getString("email")
                + ", Course: " + rs.getString("course")
                + ", Marks: " + rs.getDouble("marks")
                + ", City: " + rs.getString("city")
            );
        }

        if (found == false) {
            System.out.println("No students found.");
        }
    }
}
