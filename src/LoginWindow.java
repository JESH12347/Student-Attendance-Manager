import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class LoginWindow extends Application {
    private Stage primaryStage;
    private ComboBox<String> roleCombo;
    private TextField usernameField;
    private PasswordField passwordField;

    @Override
    public void start(Stage stage) throws Exception {
        this.primaryStage = stage;
        showLoginWindow();
    }

    private void showLoginWindow() {
        // Ensure the stage is focused and fields are reset when showing login
        if (primaryStage != null) {
            try {
                primaryStage.requestFocus();
                primaryStage.toFront();
            } catch (Exception ignored) {
            }
        }
        // Main Container
        VBox mainContainer = new VBox(15);
        mainContainer.setPadding(new Insets(40));
        mainContainer.setStyle("-fx-background-color: #f0f0f0;");
        mainContainer.setAlignment(Pos.CENTER);

        // Title
        Label titleLabel = new Label("Student Attendance Manager");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        titleLabel.setStyle("-fx-text-fill: #2c3e50;");

        Label subtitleLabel = new Label("Login Portal");
        subtitleLabel.setFont(Font.font("Arial", 14));
        subtitleLabel.setStyle("-fx-text-fill: #7f8c8d;");

        // Login Form Container
        VBox formContainer = new VBox(12);
        formContainer.setStyle(
                "-fx-border-color: #bdc3c7; -fx-border-radius: 10; -fx-background-color: white; -fx-padding: 30;");
        formContainer.setPrefWidth(350);

        // Role Selection
        Label roleLabel = new Label("Select Role:");
        roleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        roleCombo = new ComboBox<>();
        roleCombo.getItems().addAll("Teacher", "Student");
        roleCombo.setValue("Teacher");
        roleCombo.setPrefWidth(Double.MAX_VALUE);

        // Username
        Label usernameLabel = new Label("Username:");
        usernameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        usernameField = new TextField();
        usernameField.setPromptText("Enter username");
        usernameField.setText("");
        usernameField.setPrefHeight(40);

        // Password
        Label passwordLabel = new Label("Password:");
        passwordLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");
        passwordField.setText("");
        passwordField.setPrefHeight(40);

        // Buttons
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);

        Button loginButton = new Button("Login");
        loginButton.setPrefWidth(120);
        loginButton.setPrefHeight(40);
        loginButton.setStyle(
                "-fx-font-size: 14; -fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold;");
        loginButton.setOnAction(e -> handleLogin());

        Button registerButton = new Button("Register");
        registerButton.setPrefWidth(120);
        registerButton.setPrefHeight(40);
        registerButton.setStyle(
                "-fx-font-size: 14; -fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold;");
        registerButton.setOnAction(e -> showRegisterWindow());

        buttonBox.getChildren().addAll(loginButton, registerButton);

        formContainer.getChildren().addAll(
                roleLabel, roleCombo,
                usernameLabel, usernameField,
                passwordLabel, passwordField,
                buttonBox);

        mainContainer.getChildren().addAll(titleLabel, subtitleLabel, formContainer);

        Scene scene = new Scene(mainContainer, 500, 600);
        primaryStage.setTitle("Student Attendance Manager - Login");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        String role = roleCombo.getValue();

        if (username.isEmpty() || password.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Input Error", "Please fill all fields!");
            return;
        }

        User user = UserDAO.loginUser(username, password);
        if (user != null && user.getRole().equalsIgnoreCase(role)) {
            if (role.equalsIgnoreCase("Teacher")) {
                new TeacherDashboard(primaryStage, user);
            } else {
                new StudentPortal(primaryStage, user);
            }
        } else {
            showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid credentials or role mismatch!");
        }
    }

    private void showRegisterWindow() {
        Stage registerStage = new Stage();
        VBox container = new VBox(12);
        container.setPadding(new Insets(30));
        container.setStyle("-fx-background-color: #f0f0f0;");

        Label title = new Label("Register New Account");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        Label roleLabel = new Label("Role:");
        ComboBox<String> roleCombo = new ComboBox<>();
        roleCombo.getItems().addAll("Teacher", "Student");
        roleCombo.setValue("Teacher");

        Label usernameLabel = new Label("Username:");
        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter username");

        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();
        emailField.setPromptText("Enter email");

        Label passwordLabel = new Label("Password:");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");

        Button registerBtn = new Button("Register");
        registerBtn.setPrefWidth(100);
        registerBtn.setStyle("-fx-font-size: 14; -fx-background-color: #27ae60; -fx-text-fill: white;");
        registerBtn.setOnAction(e -> {
            if (usernameField.getText().isEmpty() || passwordField.getText().isEmpty()
                    || emailField.getText().isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Input Error", "Please fill all fields!");
                return;
            }

            User newUser = new User(usernameField.getText(), passwordField.getText(), roleCombo.getValue());
            newUser.setEmail(emailField.getText());
            if (UserDAO.addUser(newUser)) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "User registered successfully!");
                registerStage.close();
            } else {
                showAlert(Alert.AlertType.ERROR, "Error", "Registration failed!");
            }
        });

        container.getChildren().addAll(
                title,
                roleLabel, roleCombo,
                usernameLabel, usernameField,
                emailLabel, emailField,
                passwordLabel, passwordField,
                registerBtn);

        Scene scene = new Scene(container, 400, 450);
        registerStage.setTitle("Register");
        registerStage.setScene(scene);
        registerStage.show();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
