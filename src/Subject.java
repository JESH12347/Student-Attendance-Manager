public class Subject {
    private int subjectId;
    private String name;
    private int teacherId;

    public Subject(int subjectId, String name, int teacherId) {
        this.subjectId = subjectId;
        this.name = name;
        this.teacherId = teacherId;
    }

    public Subject(String name, int teacherId) {
        this.name = name;
        this.teacherId = teacherId;
    }

    // Getters
    public int getSubjectId() {
        return subjectId;
    }

    public String getName() {
        return name;
    }

    public int getTeacherId() {
        return teacherId;
    }

    // Setters
    public void setSubjectId(int subjectId) {
        this.subjectId = subjectId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTeacherId(int teacherId) {
        this.teacherId = teacherId;
    }

    @Override
    public String toString() {
        return name;
    }
}
