import java.time.LocalDate;

public class Attendance {
    private int attendanceId;
    private int studentId;
    private int subjectId;
    private LocalDate date;
    private String status; // "Present" or "Absent"

    public Attendance(int attendanceId, int studentId, int subjectId, LocalDate date, String status) {
        this.attendanceId = attendanceId;
        this.studentId = studentId;
        this.subjectId = subjectId;
        this.date = date;
        this.status = status;
    }

    public Attendance(int studentId, int subjectId, LocalDate date, String status) {
        this.studentId = studentId;
        this.subjectId = subjectId;
        this.date = date;
        this.status = status;
    }

    // Getters
    public int getAttendanceId() {
        return attendanceId;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getSubjectId() {
        return subjectId;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    // Setters
    public void setAttendanceId(int attendanceId) {
        this.attendanceId = attendanceId;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
