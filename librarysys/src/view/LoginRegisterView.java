package view;

import controller.LoginController;
import controller.RegisterController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class LoginRegisterView {

    public void start(Stage stage) {

        LoginController loginController = new LoginController();
        RegisterController registerController = new RegisterController();

        // ================= LEFT PANEL =================
        VBox leftPane = new VBox(15);
        leftPane.setAlignment(Pos.CENTER);
        leftPane.getStyleClass().add("left-pane");

        Label titleLabel = new Label("Library Management System");
        titleLabel.getStyleClass().add("app-title");

        Label descLabel = new Label("Manage books, users & records easily");
        descLabel.getStyleClass().add("app-desc");

        leftPane.getChildren().addAll(titleLabel, descLabel);

        // ================= RIGHT PANEL =================
        VBox rightPane = new VBox(15);
        rightPane.setAlignment(Pos.TOP_CENTER);
        rightPane.setPadding(new Insets(30));
        rightPane.getStyleClass().add("right-pane");

        // ================= TOGGLE =================
        ToggleGroup toggle = new ToggleGroup();

        RadioButton loginToggle = new RadioButton("Login");
        RadioButton registerToggle = new RadioButton("Register");

        loginToggle.setToggleGroup(toggle);
        registerToggle.setToggleGroup(toggle);
        loginToggle.setSelected(true);

        HBox toggleBox = new HBox(20, loginToggle, registerToggle);
        toggleBox.setAlignment(Pos.CENTER);
        toggleBox.getStyleClass().add("toggle-box");

        // ================= MESSAGE =================
        Label messageLabel = new Label();
        messageLabel.getStyleClass().add("message-label");

        // ================= LOGIN FORM =================
        VBox loginForm = new VBox(10);
        loginForm.setAlignment(Pos.CENTER);
        loginForm.getStyleClass().add("form-box");

        TextField loginUser = new TextField();
        loginUser.setPromptText("Username");
        loginUser.getStyleClass().add("input");

        PasswordField loginPass = new PasswordField();
        loginPass.setPromptText("Password");
        loginPass.getStyleClass().add("input");

        Button loginBtn = new Button("Login");
        loginBtn.getStyleClass().add("btn-primary");

        loginBtn.setOnAction(e -> {
            String username = loginUser.getText().trim();
            String password = loginPass.getText().trim();
            if (username.isEmpty() || password.isEmpty()) {
                messageLabel.setText("Fill all login fields!");
                messageLabel.getStyleClass().setAll("message-error");
                return;
            }

            boolean status = loginController.login(username, password);

            if (status) {
                messageLabel.setText("Login Successful!");
                messageLabel.getStyleClass().setAll("message-success");

                String role = loginController.getRole();
                new DashBoardView().start(stage, role);
            } else {
                messageLabel.setText("Invalid username or password!");
                messageLabel.getStyleClass().setAll("message-error");
            }
        });

        loginForm.getChildren().addAll(loginUser, loginPass, loginBtn);

        // ================= REGISTER FORM =================
        VBox registerForm = new VBox(10);
        registerForm.setAlignment(Pos.CENTER);
        registerForm.getStyleClass().add("form-box");

        TextField fullName = new TextField();
        fullName.setPromptText("Full Name");
        fullName.getStyleClass().add("input");

        TextField email = new TextField();
        email.setPromptText("Email");
        email.getStyleClass().add("input");

        TextField regUser = new TextField();
        regUser.setPromptText("Username");
        regUser.getStyleClass().add("input");

        PasswordField regPass = new PasswordField();
        regPass.setPromptText("Password");
        regPass.getStyleClass().add("input");

        PasswordField confirmPass = new PasswordField();
        confirmPass.setPromptText("Confirm Password");
        confirmPass.getStyleClass().add("input");

        ComboBox<String> roleBox = new ComboBox<>();
        roleBox.getItems().addAll("Admin", "Student");
        roleBox.setValue("Library Member");

        CheckBox terms = new CheckBox("I agree to terms");

        Button regBtn = new Button("Register");
        regBtn.getStyleClass().add("btn-primary");

        regBtn.setOnAction(e -> {

            String name = fullName.getText().trim();
            String mail = email.getText().trim();
            String username = regUser.getText().trim();
            String password = regPass.getText().trim();
            String confirm = confirmPass.getText().trim();
            String role = roleBox.getValue();

            // ===== VALIDATION =====

            if (name.isEmpty() || mail.isEmpty() || username.isEmpty() || password.isEmpty()) {
                messageLabel.setText("All fields are required!");
                messageLabel.getStyleClass().setAll("message-error");
                return;
            }

            if (!name.matches("[a-zA-Z ]+")) {
                messageLabel.setText("Full name must contain only letters!");
                messageLabel.getStyleClass().setAll("message-error");
                return;
            }

            if (!mail.contains("@")) {
                messageLabel.setText("Email must contain @!");
                messageLabel.getStyleClass().setAll("message-error");
                return;
            }

            if (!username.matches("[a-zA-Z]+")) {
                messageLabel.setText("Username must contain only letters!");
                messageLabel.getStyleClass().setAll("message-error");
                return;
            }

            if (password.length() < 6) {
                messageLabel.setText("Password must be at least 6 characters!");
                messageLabel.getStyleClass().setAll("message-error");
                return;
            }

            if (!password.equals(confirm)) {
                messageLabel.setText("Passwords do not match!");
                messageLabel.getStyleClass().setAll("message-error");
                return;
            }

            if (!terms.isSelected()) {
                messageLabel.setText("Accept terms first!");
                messageLabel.getStyleClass().setAll("message-error");
                return;
            }

            // ===== REGISTER =====
            boolean status = registerController.register(name, mail, username, password, role);

            if (status) {
                messageLabel.setText("Registered Successfully!");
                messageLabel.getStyleClass().setAll("message-success");

                new DashBoardView().start(stage, role);
            } else {
                messageLabel.setText("Registration Failed!");
                messageLabel.getStyleClass().setAll("message-error");
            }
        });

        registerForm.getChildren().addAll(
                fullName, email, regUser,
                regPass, confirmPass, roleBox, terms, regBtn
        );

        registerForm.setVisible(false);

        // ================= STACK =================
        StackPane formStack = new StackPane(loginForm, registerForm);

        // ================= TOGGLE =================
        loginToggle.setOnAction(e -> {
            loginForm.setVisible(true);
            registerForm.setVisible(false);
            messageLabel.setText("");
        });

        registerToggle.setOnAction(e -> {
            loginForm.setVisible(false);
            registerForm.setVisible(true);
            messageLabel.setText("");
        });

        // ================= MAIN =================
        rightPane.getChildren().addAll(toggleBox, formStack, messageLabel);

        HBox root = new HBox(leftPane, rightPane);
        HBox.setHgrow(leftPane, Priority.ALWAYS);
        HBox.setHgrow(rightPane, Priority.ALWAYS);

        Scene scene = new Scene(root, 900, 500);

        scene.getStylesheets().add(
                getClass().getResource("/css/style.css").toExternalForm()
        );

        stage.setScene(scene);
        stage.setTitle("Login / Register");
        stage.show();
    }
}