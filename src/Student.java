public class Student {
    private int studentId;
    private String name;
    private String email;
    private int userId;

    public Student(int studentId, String name, String email, int userId) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.userId = userId;
    }

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Getters
    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getUserId() {
        return userId;
    }

    // Setters
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return name;
    }
}
