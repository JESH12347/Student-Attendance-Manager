import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SubjectDAO {

    public static boolean addSubject(Subject subject) {
        String query = "INSERT INTO subjects (name, teacher_id) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, subject.getName());
            stmt.setInt(2, subject.getTeacherId());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static List<Subject> getSubjectsByTeacherId(int teacherId) {
        List<Subject> subjects = new ArrayList<>();
        String query = "SELECT * FROM subjects WHERE teacher_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, teacherId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                subjects.add(new Subject(rs.getInt("subject_id"), rs.getString("name"),
                        rs.getInt("teacher_id")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return subjects;
    }

    public static Subject getSubjectById(int subjectId) {
        String query = "SELECT * FROM subjects WHERE subject_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, subjectId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Subject(rs.getInt("subject_id"), rs.getString("name"),
                        rs.getInt("teacher_id"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static boolean deleteSubject(int subjectId) {
        String query = "DELETE FROM subjects WHERE subject_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, subjectId);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static List<Subject> getAllSubjects() {
        List<Subject> subjects = new ArrayList<>();
        String query = "SELECT * FROM subjects";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(query)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                subjects.add(new Subject(rs.getInt("subject_id"), rs.getString("name"),
                        rs.getInt("teacher_id")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return subjects;
    }
}
