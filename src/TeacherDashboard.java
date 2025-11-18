import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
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
import java.util.List;

public class TeacherDashboard {
    private Stage stage;
    private User teacher;
    private Scene mainScene;
    private VBox mainContent;
    private ComboBox<Subject> subjectCombo;
    private ComboBox<Student> studentCombo;
    private TableView<StudentAttendanceRecord> attendanceTable;
    private Label welcomeLabel;

    public TeacherDashboard(Stage stage, User teacher) {
        this.stage = stage;
        this.teacher = teacher;
        showDashboard();
    }

    private void showDashboard() {
        BorderPane root = new BorderPane();

        // Header
        VBox header = createHeader();
        root.setTop(header);

        // Sidebar with navigation
        VBox sidebar = createSidebar();
        root.setLeft(sidebar);

        // Main content area (shared)
        this.mainContent = new VBox();
        this.mainContent.setPadding(new Insets(20));
        root.setCenter(this.mainContent);

        mainScene = new Scene(root, 1200, 700);
        stage.setScene(mainScene);
        stage.setTitle("Teacher Dashboard - " + teacher.getUsername());
        stage.setOnCloseRequest(e -> Platform.exit());
        stage.show();

        // Load default content
        showDashboardHome();
    }

    private VBox createHeader() {
        VBox header = new VBox();
        header.setPadding(new Insets(15));
        header.setStyle("-fx-background-color: #2c3e50;");

        welcomeLabel = new Label("Welcome, " + teacher.getUsername() + " (Teacher)");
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

        Button dashboardBtn = new Button("Dashboard");
        dashboardBtn.setPrefWidth(Double.MAX_VALUE);
        dashboardBtn.setStyle("-fx-text-fill: white; -fx-background-color: #2980b9;");

        Button studentsBtn = new Button("Manage Students");
        studentsBtn.setPrefWidth(Double.MAX_VALUE);

        Button subjectsBtn = new Button("Manage Subjects");
        subjectsBtn.setPrefWidth(Double.MAX_VALUE);

        Button attendanceBtn = new Button("Mark Attendance");
        attendanceBtn.setPrefWidth(Double.MAX_VALUE);

        Button reportsBtn = new Button("View Reports");
        reportsBtn.setPrefWidth(Double.MAX_VALUE);

        Button insightsBtn = new Button("Smart Insights");
        insightsBtn.setPrefWidth(Double.MAX_VALUE);

        dashboardBtn.setOnAction(e -> showDashboardHome());
        studentsBtn.setOnAction(e -> showManageStudents());
        subjectsBtn.setOnAction(e -> showManageSubjects());
        attendanceBtn.setOnAction(e -> showMarkAttendance());
        reportsBtn.setOnAction(e -> showReports());
        insightsBtn.setOnAction(e -> showSmartInsights());

        for (Button btn : new Button[] { dashboardBtn, studentsBtn, subjectsBtn, attendanceBtn, reportsBtn,
                insightsBtn }) {
            btn.setPrefHeight(35);
            btn.setStyle(
                    "-fx-font-size: 12; -fx-text-fill: white; -fx-background-color: #34495e; -fx-border-color: #2c3e50;");
        }

        // Use direct calls to view methods (they will update mainContent)
        dashboardBtn.setOnAction(e -> showDashboardHome());
        studentsBtn.setOnAction(e -> showManageStudents());
        subjectsBtn.setOnAction(e -> showManageSubjects());
        attendanceBtn.setOnAction(e -> showMarkAttendance());
        reportsBtn.setOnAction(e -> showReports());
        insightsBtn.setOnAction(e -> showSmartInsights());

        sidebar.getChildren().addAll(menuLabel, dashboardBtn, studentsBtn, subjectsBtn, attendanceBtn, reportsBtn,
                insightsBtn);
        return sidebar;
    }

    private void showDashboardHome() {
        mainContent.getChildren().clear();

        Label dashboardTitle = new Label("Dashboard Overview");
        dashboardTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        VBox statsContainer = new VBox(15);
        statsContainer.setPadding(new Insets(15));
        statsContainer.setStyle("-fx-border-color: #bdc3c7; -fx-border-radius: 5; -fx-background-color: #ecf0f1;");

        int totalStudents = StudentDAO.getStudentsByTeacherId(teacher.getUserId()).size();
        int totalSubjects = SubjectDAO.getSubjectsByTeacherId(teacher.getUserId()).size();

        HBox stats = new HBox(30);
        stats.setAlignment(Pos.CENTER_LEFT);

        VBox studentStat = createStatBox("Total Students", String.valueOf(totalStudents));
        VBox subjectStat = createStatBox("Total Subjects", String.valueOf(totalSubjects));

        stats.getChildren().addAll(studentStat, subjectStat);

        mainContent.getChildren().addAll(dashboardTitle, statsContainer, stats);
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

    private void showManageStudents() {
        VBox container = new VBox(15);
        container.setPadding(new Insets(20));

        Label title = new Label("Manage Students");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        HBox inputBox = new HBox(10);
        inputBox.setPadding(new Insets(10));

        TextField nameField = new TextField();
        nameField.setPromptText("Student Name");

        TextField emailField = new TextField();
        emailField.setPromptText("Student Email");

        Button addBtn = new Button("Add Student");
        addBtn.setStyle("-fx-padding: 8; -fx-background-color: #27ae60; -fx-text-fill: white;");
        addBtn.setOnAction(e -> {
            if (nameField.getText().isEmpty() || emailField.getText().isEmpty()) {
                showAlert("Error", "Please fill all fields!");
                return;
            }
            Student student = new Student(nameField.getText(), emailField.getText());
            if (StudentDAO.addStudent(student, teacher.getUserId())) {
                showAlert("Success", "Student added!");
                nameField.clear();
                emailField.clear();
                refreshStudentTable(container);
            }
        });

        inputBox.getChildren().addAll(nameField, emailField, addBtn);

        // Students Table
        TableView<Student> studentsTable = new TableView<>();
        studentsTable.setPrefHeight(400);

        TableColumn<Student, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Student, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        TableColumn<Student, Void> deleteCol = new TableColumn<>("Action");
        deleteCol.setCellFactory(col -> new TableCell<Student, Void>() {
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    Button deleteBtn = new Button("Delete");
                    deleteBtn.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");
                    Student student = getTableView().getItems().get(getIndex());
                    deleteBtn.setOnAction(e -> {
                        StudentDAO.deleteStudent(student.getStudentId());
                        refreshStudentTable(container);
                    });
                    setGraphic(deleteBtn);
                }
            }
        });

        studentsTable.getColumns().addAll(nameCol, emailCol, deleteCol);

        List<Student> students = StudentDAO.getStudentsByTeacherId(teacher.getUserId());
        studentsTable.getItems().addAll(students);

        // assemble container
        container.getChildren().addAll(title, inputBox, studentsTable);

        // replace main content
        mainContent.getChildren().clear();
        mainContent.getChildren().add(container);
    }

    private void refreshStudentTable(VBox container) {
        // This would refresh the table - implementation simplified
        showManageStudents();
    }

    private void showManageSubjects() {
        VBox container = new VBox(15);
        container.setPadding(new Insets(20));

        Label title = new Label("Manage Subjects");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        HBox inputBox = new HBox(10);
        inputBox.setPadding(new Insets(10));

        TextField subjectField = new TextField();
        subjectField.setPromptText("Subject Name");

        Button addBtn = new Button("Add Subject");
        addBtn.setStyle("-fx-padding: 8; -fx-background-color: #27ae60; -fx-text-fill: white;");
        addBtn.setOnAction(e -> {
            if (subjectField.getText().isEmpty()) {
                showAlert("Error", "Please enter subject name!");
                return;
            }
            Subject subject = new Subject(subjectField.getText(), teacher.getUserId());
            if (SubjectDAO.addSubject(subject)) {
                showAlert("Success", "Subject added!");
                subjectField.clear();
                // refresh view so counts and lists update
                showManageSubjects();
            }
        });

        inputBox.getChildren().addAll(subjectField, addBtn);

        TableView<Subject> subjectsTable = new TableView<>();
        subjectsTable.setPrefHeight(400);

        TableColumn<Subject, String> nameCol = new TableColumn<>("Subject");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Subject, Void> deleteCol = new TableColumn<>("Action");
        deleteCol.setCellFactory(col -> new TableCell<Subject, Void>() {
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    Button deleteBtn = new Button("Delete");
                    deleteBtn.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");
                    Subject subject = getTableView().getItems().get(getIndex());
                    deleteBtn.setOnAction(e -> {
                        SubjectDAO.deleteSubject(subject.getSubjectId());
                        showManageSubjects();
                    });
                    setGraphic(deleteBtn);
                }
            }
        });

        subjectsTable.getColumns().addAll(nameCol, deleteCol);

        List<Subject> subjects = SubjectDAO.getSubjectsByTeacherId(teacher.getUserId());
        subjectsTable.getItems().addAll(subjects);

        // assemble container
        container.getChildren().addAll(title, inputBox, subjectsTable);

        mainContent.getChildren().clear();
        mainContent.getChildren().add(container);
    }

    private void showMarkAttendance() {
        VBox container = new VBox(15);
        container.setPadding(new Insets(20));

        Label title = new Label("Mark Attendance");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        HBox filterBox = new HBox(10);
        filterBox.setPadding(new Insets(10));

        Label subjectLabel = new Label("Select Subject:");
        subjectCombo = new ComboBox<>();
        List<Subject> subjects = SubjectDAO.getSubjectsByTeacherId(teacher.getUserId());
        subjectCombo.getItems().addAll(subjects);

        Label studentLabel = new Label("Select Student:");
        studentCombo = new ComboBox<>();
        // Pre-populate students
        List<Student> allStudents = StudentDAO.getStudentsByTeacherId(teacher.getUserId());
        studentCombo.getItems().addAll(allStudents);

        subjectCombo.setOnAction(e -> {
            // Students list stays same regardless of subject; just ensure it's populated
            if (studentCombo.getItems().isEmpty()) {
                List<Student> students = StudentDAO.getStudentsByTeacherId(teacher.getUserId());
                studentCombo.getItems().addAll(students);
            }
        });

        filterBox.getChildren().addAll(subjectLabel, subjectCombo, studentLabel, studentCombo);

        HBox attendanceBox = new HBox(10);
        attendanceBox.setPadding(new Insets(10));

        RadioButton presentRadio = new RadioButton("Present");
        RadioButton absentRadio = new RadioButton("Absent");
        ToggleGroup group = new ToggleGroup();
        presentRadio.setToggleGroup(group);
        absentRadio.setToggleGroup(group);
        presentRadio.setSelected(true);

        Button markBtn = new Button("Mark Attendance");
        markBtn.setStyle("-fx-padding: 8; -fx-background-color: #27ae60; -fx-text-fill: white;");
        markBtn.setOnAction(e -> {
            if (subjectCombo.getValue() == null || studentCombo.getValue() == null) {
                showAlert("Error", "Please select subject and student!");
                return;
            }
            String status = presentRadio.isSelected() ? "Present" : "Absent";
            Attendance att = new Attendance(studentCombo.getValue().getStudentId(),
                    subjectCombo.getValue().getSubjectId(), LocalDate.now(), status);
            if (AttendanceDAO.markAttendance(att)) {
                showAlert("Success", "Attendance marked!");
            }
        });

        attendanceBox.getChildren().addAll(presentRadio, absentRadio, markBtn);

        // assemble container
        container.getChildren().addAll(title, filterBox, attendanceBox);

        mainContent.getChildren().clear();
        mainContent.getChildren().add(container);
    }

    private void showReports() {
        VBox container = new VBox(15);
        container.setPadding(new Insets(20));

        Label title = new Label("Attendance Reports");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        HBox filterBox = new HBox(10);
        Label subjectLabel = new Label("Select Subject:");
        subjectCombo = new ComboBox<>();
        List<Subject> subjects = SubjectDAO.getSubjectsByTeacherId(teacher.getUserId());
        subjectCombo.getItems().addAll(subjects);

        filterBox.getChildren().addAll(subjectLabel, subjectCombo);

        TableView<StudentReportRecord> reportTable = new TableView<>();
        reportTable.setPrefHeight(400);

        TableColumn<StudentReportRecord, String> nameCol = new TableColumn<>("Student Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<StudentReportRecord, Double> attendanceCol = new TableColumn<>("Attendance %");
        attendanceCol.setCellValueFactory(new PropertyValueFactory<>("percentage"));

        TableColumn<StudentReportRecord, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        reportTable.getColumns().addAll(nameCol, attendanceCol, statusCol);

        subjectCombo.setOnAction(e -> {
            if (subjectCombo.getValue() != null) {
                reportTable.getItems().clear();
                List<Student> students = StudentDAO.getStudentsByTeacherId(teacher.getUserId());
                for (Student student : students) {
                    double percentage = AttendanceDAO.getAttendancePercentage(student.getStudentId(),
                            subjectCombo.getValue().getSubjectId());
                    String status = percentage >= 75 ? "Safe" : "At Risk";
                    reportTable.getItems().add(new StudentReportRecord(student.getName(), percentage, status));
                }
            }
        });

        // assemble container
        container.getChildren().addAll(title, filterBox, reportTable);

        mainContent.getChildren().clear();
        mainContent.getChildren().add(container);
    }

    private void showSmartInsights() {
        VBox container = new VBox(15);
        container.setPadding(new Insets(20));

        Label title = new Label("Smart Insights");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        HBox insightsBox = new HBox(20);
        insightsBox.setPadding(new Insets(10));

        // Get all students for this teacher
        List<Student> students = StudentDAO.getStudentsByTeacherId(teacher.getUserId());
        List<Subject> subjects = SubjectDAO.getSubjectsByTeacherId(teacher.getUserId());

        // Calculate attendance for each student (overall across all subjects)
        java.util.Map<Student, Double> studentAttendance = new java.util.HashMap<>();
        for (Student student : students) {
            double totalClasses = 0;
            double totalPresent = 0;
            for (Subject subject : subjects) {
                int classes = AttendanceDAO.getTotalClassesForStudent(student.getStudentId());
                int present = AttendanceDAO.getTotalPresentForStudent(student.getStudentId());
                totalClasses += classes;
                totalPresent += present;
            }
            double avgAttendance = totalClasses > 0 ? (totalPresent * 100.0 / totalClasses) : 0;
            studentAttendance.put(student, avgAttendance);
        }

        // Top 5 Regular Students (sorted by attendance desc)
        VBox top5Box = new VBox(10);
        top5Box.setStyle("-fx-border-color: #bdc3c7; -fx-padding: 15;");
        Label top5Title = new Label("Top 5 Most Regular Students");
        top5Title.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        ListView<String> top5List = new ListView<>();

        studentAttendance.entrySet().stream()
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .limit(5)
                .forEachOrdered(entry -> top5List.getItems().add((top5List.getItems().size() + 1) + ". " +
                        entry.getKey().getName() + " - " +
                        String.format("%.1f%%", entry.getValue())));

        top5Box.getChildren().addAll(top5Title, top5List);

        // At Risk Students (< 75%)
        VBox atRiskBox = new VBox(10);
        atRiskBox.setStyle("-fx-border-color: #e74c3c; -fx-padding: 15;");
        Label atRiskTitle = new Label("Students at Risk (<75%)");
        atRiskTitle.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        ListView<String> atRiskList = new ListView<>();

        studentAttendance.entrySet().stream()
                .filter(entry -> entry.getValue() < 75 && entry.getValue() > 0)
                .sorted((a, b) -> Double.compare(a.getValue(), b.getValue()))
                .forEachOrdered(entry -> atRiskList.getItems().add((atRiskList.getItems().size() + 1) + ". " +
                        entry.getKey().getName() + " - " +
                        String.format("%.1f%%", entry.getValue())));

        if (atRiskList.getItems().isEmpty()) {
            atRiskList.getItems().add("No students at risk!");
        }

        atRiskBox.getChildren().addAll(atRiskTitle, atRiskList);

        insightsBox.getChildren().addAll(top5Box, atRiskBox);
        // assemble container
        container.getChildren().addAll(title, insightsBox);
        mainContent.getChildren().clear();
        mainContent.getChildren().add(container);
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

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Helper classes for table records
    public static class StudentAttendanceRecord {
        private String name;
        private String status;

        public StudentAttendanceRecord(String name, String status) {
            this.name = name;
            this.status = status;
        }

        public String getName() {
            return name;
        }

        public String getStatus() {
            return status;
        }
    }

    public static class StudentReportRecord {
        private String name;
        private double percentage;
        private String status;

        public StudentReportRecord(String name, double percentage, String status) {
            this.name = name;
            this.percentage = percentage;
            this.status = status;
        }

        public String getName() {
            return name;
        }

        public double getPercentage() {
            return percentage;
        }

        public String getStatus() {
            return status;
        }
    }
}
