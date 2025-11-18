import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudentPortal {
    private Stage stage;
    private User student;
    private int studentId;
    private VBox mainContent;

    public StudentPortal(Stage stage, User student) {
        this.stage = stage;
        this.student = student;
        // Fetch student record from database using username
        Student studentRecord = StudentDAO.getStudentByUsername(student.getUsername());
        if (studentRecord != null) {
            this.studentId = studentRecord.getStudentId();
        } else {
            this.studentId = 1; // fallback
        }
        showPortal();
    }

    private void showPortal() {
        BorderPane root = new BorderPane();

        // Header
        VBox header = createHeader();
        root.setTop(header);

        // Sidebar
        VBox sidebar = createSidebar();
        root.setLeft(sidebar);

        // Main content (shared)
        this.mainContent = new VBox();
        this.mainContent.setPadding(new Insets(20));
        root.setCenter(this.mainContent);

        Scene scene = new Scene(root, 1000, 650);
        stage.setScene(scene);
        stage.setTitle("Student Portal - " + student.getUsername());
        stage.setOnCloseRequest(e -> Platform.exit());
        stage.show();

        showAttendanceOverview(this.mainContent);
    }

    private VBox createHeader() {
        VBox header = new VBox();
        header.setPadding(new Insets(15));
        header.setStyle("-fx-background-color: #2c3e50;");

        // Fetch student name from database
        Student studentRecord = StudentDAO.getStudentByUsername(student.getUsername());
        String studentName = (studentRecord != null) ? studentRecord.getName() : "Student";

        Label welcomeLabel = new Label("Welcome, " + studentName + " (Student)");
        welcomeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        welcomeLabel.setStyle("-fx-text-fill: white;");

        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle("-fx-font-size: 12; -fx-background-color: #e74c3c; -fx-text-fill: white;");
        logoutBtn.setOnAction(e -> logout());

        HBox topBar = new HBox();
        topBar.setAlignment(Pos.CENTER_LEFT);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        topBar.getChildren().addAll(welcomeLabel, spacer, logoutBtn);

        header.getChildren().add(topBar);
        return header;
    }

    private VBox createSidebar() {
        VBox sidebar = new VBox(10);
        sidebar.setPadding(new Insets(15));
        sidebar.setStyle("-fx-background-color: #34495e;");
        sidebar.setPrefWidth(200);

        Label menuLabel = new Label("Menu");
        menuLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        menuLabel.setStyle("-fx-text-fill: white;");

        Button overviewBtn = new Button("Attendance Overview");
        overviewBtn.setPrefWidth(Double.MAX_VALUE);
        overviewBtn.setStyle("-fx-text-fill: white; -fx-background-color: #2980b9;");

        Button bySubjectBtn = new Button("By Subject");
        bySubjectBtn.setPrefWidth(Double.MAX_VALUE);

        Button alertsBtn = new Button("Alerts & Notifications");
        alertsBtn.setPrefWidth(Double.MAX_VALUE);

        Button recommendationsBtn = new Button("Recommendations");
        recommendationsBtn.setPrefWidth(Double.MAX_VALUE);

        overviewBtn.setOnAction(e -> showAttendanceOverview(this.mainContent));
        bySubjectBtn.setOnAction(e -> showBySubject());
        alertsBtn.setOnAction(e -> showAlerts());
        recommendationsBtn.setOnAction(e -> showRecommendations());

        Button logoutBtn = new Button("Logout");
        logoutBtn.setPrefWidth(Double.MAX_VALUE);
        logoutBtn.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");
        logoutBtn.setOnAction(e -> logout());

        for (Button btn : new Button[] { overviewBtn, bySubjectBtn, alertsBtn, recommendationsBtn }) {
            btn.setPrefHeight(35);
            btn.setStyle(
                    "-fx-font-size: 12; -fx-text-fill: white; -fx-background-color: #34495e; -fx-border-color: #2c3e50;");
        }

        sidebar.getChildren().addAll(menuLabel, overviewBtn, bySubjectBtn, alertsBtn, recommendationsBtn, logoutBtn);
        return sidebar;
    }

    private void showAttendanceOverview(VBox mainContent) {
        this.mainContent.getChildren().clear();

        Label title = new Label("Attendance Overview");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        VBox statsContainer = new VBox(15);
        statsContainer.setPadding(new Insets(15));

        HBox stats = new HBox(30);
        stats.setAlignment(Pos.CENTER_LEFT);

        // Calculate overall attendance from database for this student
        int totalClasses = AttendanceDAO.getTotalClassesForStudent(studentId);
        int totalPresent = AttendanceDAO.getTotalPresentForStudent(studentId);
        int totalAbsent = totalClasses - totalPresent;
        double overallAttendancePercent = totalClasses > 0 ? (totalPresent * 100.0 / totalClasses) : 0;

        VBox overallStat = createStatBox("Overall Attendance", String.format("%.1f%%", overallAttendancePercent));
        VBox presentStat = createStatBox("Total Present", String.valueOf(totalPresent));
        VBox absentStat = createStatBox("Total Absent", String.valueOf(totalAbsent));

        stats.getChildren().addAll(overallStat, presentStat, absentStat);

        statsContainer.getChildren().add(stats);
        this.mainContent.getChildren().addAll(title, statsContainer);
    }

    private VBox createStatBox(String title, String value) {
        VBox box = new VBox();
        box.setPadding(new Insets(20));
        box.setStyle("-fx-border-color: #3498db; -fx-border-radius: 5; -fx-background-color: white;");
        box.setPrefSize(200, 100);

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));

        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("Arial", 24));
        valueLabel.setStyle("-fx-text-fill: #3498db;");

        box.getChildren().addAll(titleLabel, valueLabel);
        return box;
    }

    private void showBySubject() {
        VBox container = new VBox(15);
        container.setPadding(new Insets(20));

        Label title = new Label("Attendance by Subject");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        TableView<SubjectAttendanceRecord> subjectTable = new TableView<>();
        subjectTable.setPrefHeight(400);

        TableColumn<SubjectAttendanceRecord, String> subjectCol = new TableColumn<>("Subject");
        subjectCol.setCellValueFactory(new PropertyValueFactory<>("subject"));

        TableColumn<SubjectAttendanceRecord, Double> attendanceCol = new TableColumn<>("Attendance %");
        attendanceCol.setCellValueFactory(new PropertyValueFactory<>("percentage"));

        TableColumn<SubjectAttendanceRecord, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        subjectTable.getColumns().addAll(subjectCol, attendanceCol, statusCol);

        // Fetch only subjects enrolled for this student
        Student studentRecord = StudentDAO.getStudentByUsername(student.getUsername());
        if (studentRecord != null) {
            List<Subject> subjects = SubjectDAO.getSubjectsByTeacherId(studentRecord.getUserId());
            for (Subject subject : subjects) {
                double percentage = AttendanceDAO.getAttendancePercentage(studentId, subject.getSubjectId());
                String status = percentage >= 75 ? "Safe" : (percentage > 0 ? "At Risk" : "No Data");
                subjectTable.getItems().add(new SubjectAttendanceRecord(subject.getName(), percentage, status));
            }
        }

        mainContent.getChildren().clear();
        mainContent.getChildren().addAll(title, subjectTable);
    }

    private void showAlerts() {
        VBox container = new VBox(15);
        container.setPadding(new Insets(20));

        Label title = new Label("Alerts & Notifications");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        ScrollPane scrollPane = new ScrollPane();
        VBox alertsContainer = new VBox(15);
        alertsContainer.setPadding(new Insets(10));

        // Get all subjects and check attendance for this student
        Student studentRecord = StudentDAO.getStudentByUsername(student.getUsername());
        List<Subject> subjects = (studentRecord != null) ? SubjectDAO.getSubjectsByTeacherId(studentRecord.getUserId())
                : new ArrayList<>();
        boolean hasAlerts = false;

        for (Subject subject : subjects) {
            double attendance = AttendanceDAO.getAttendancePercentage(studentId, subject.getSubjectId());

            if (attendance < 75 && attendance >= 65) {
                // Yellow Alert
                VBox yellowAlert = createAlertBox("⚡ WATCH",
                        "Your attendance in " + subject.getName() + " is " + String.format("%.1f%%", attendance)
                                + ". One more absent class will put you at risk!",
                        "#f39c12", "white");
                alertsContainer.getChildren().add(yellowAlert);
                hasAlerts = true;
            } else if (attendance < 65) {
                // Red Alert
                VBox redAlert = createAlertBox("⚠️ WARNING",
                        "Your attendance in " + subject.getName() + " is " + String.format("%.1f%%", attendance)
                                + ". Please attend upcoming classes regularly!",
                        "#e74c3c", "white");
                alertsContainer.getChildren().add(redAlert);
                hasAlerts = true;
            } else if (attendance >= 90) {
                // Green Alert
                VBox greenAlert = createAlertBox("✓ GREAT!",
                        "Excellent! Your attendance in " + subject.getName() + " is "
                                + String.format("%.1f%%", attendance) + ". Keep it up!",
                        "#27ae60", "white");
                alertsContainer.getChildren().add(greenAlert);
                hasAlerts = true;
            }
        }

        if (!hasAlerts) {
            Label noAlerts = new Label("✓ No alerts. Your attendance is good!");
            noAlerts.setWrapText(true);
            noAlerts.setFont(Font.font("Arial", 12));
            alertsContainer.getChildren().add(noAlerts);
        }

        scrollPane.setContent(alertsContainer);
        scrollPane.setFitToWidth(true);

        mainContent.getChildren().clear();
        mainContent.getChildren().addAll(title, scrollPane);
    }

    private VBox createAlertBox(String alertType, String message, String bgColor, String textColor) {
        VBox alertBox = new VBox();
        alertBox.setPadding(new Insets(15));
        alertBox.setStyle(
                "-fx-background-color: " + bgColor + "; -fx-border-radius: 5; -fx-text-fill: " + textColor + ";");

        Label typeLabel = new Label(alertType);
        typeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        typeLabel.setStyle("-fx-text-fill: " + textColor + ";");

        Label messageLabel = new Label(message);
        messageLabel.setFont(Font.font("Arial", 12));
        messageLabel.setStyle("-fx-text-fill: " + textColor + ";");
        messageLabel.setWrapText(true);

        alertBox.getChildren().addAll(typeLabel, messageLabel);
        return alertBox;
    }

    private void showRecommendations() {
        VBox container = new VBox(15);
        container.setPadding(new Insets(20));

        Label title = new Label("Smart Recommendations");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        VBox recommendationsBox = new VBox(10);
        recommendationsBox.setPadding(new Insets(15));
        recommendationsBox.setStyle("-fx-border-color: #3498db; -fx-border-radius: 5;");

        // Get all subjects and analyze attendance for this student
        Student studentRecord = StudentDAO.getStudentByUsername(student.getUsername());
        List<Subject> subjects = (studentRecord != null) ? SubjectDAO.getSubjectsByTeacherId(studentRecord.getUserId())
                : new ArrayList<>();

        for (Subject subject : subjects) {
            double attendance = AttendanceDAO.getAttendancePercentage(studentId, subject.getSubjectId());

            if (attendance < 75) {
                int totalClasses = AttendanceDAO.getTotalClassesForStudent(studentId);
                int presentClasses = AttendanceDAO.getTotalPresentForStudent(studentId);
                int classesNeeded = (int) Math.ceil((totalClasses * 0.75 - presentClasses) / 0.25);
                if (classesNeeded < 0)
                    classesNeeded = 0;
                Label rec = new Label("📚 In " + subject.getName() + ": You need to attend " + classesNeeded
                        + " more classes to reach 75% attendance.");
                rec.setWrapText(true);
                rec.setFont(Font.font("Arial", 12));
                recommendationsBox.getChildren().add(rec);
            } else if (attendance >= 90) {
                Label rec = new Label("⭐ Excellent work in " + subject.getName() + "! Your attendance is "
                        + String.format("%.1f%%", attendance) + ". Keep it up!");
                rec.setWrapText(true);
                rec.setFont(Font.font("Arial", 12));
                recommendationsBox.getChildren().add(rec);
            } else {
                Label rec = new Label("📊 Your " + subject.getName() + " attendance ("
                        + String.format("%.1f%%", attendance) + ") is good. Try to maintain consistency.");
                rec.setWrapText(true);
                rec.setFont(Font.font("Arial", 12));
                recommendationsBox.getChildren().add(rec);
            }
        }

        container.getChildren().addAll(title, recommendationsBox);

        mainContent.getChildren().clear();
        mainContent.getChildren().addAll(title, recommendationsBox);
    }

    private void logout() {
        try {
            // Clear current scene and show the login window on the same stage
            stage.setScene(null);
            new LoginWindow().start(stage);
            stage.requestFocus();
            stage.toFront();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static class SubjectAttendanceRecord {
        private String subject;
        private double percentage;
        private String status;

        public SubjectAttendanceRecord(String subject, double percentage, String status) {
            this.subject = subject;
            this.percentage = percentage;
            this.status = status;
        }

        public String getSubject() {
            return subject;
        }

        public double getPercentage() {
            return percentage;
        }

        public String getStatus() {
            return status;
        }
    }
}
