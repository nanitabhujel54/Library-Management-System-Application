package view;

import controller.DashboardController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DashBoardView {

    private BorderPane root;
    private VBox contentPane;
    private DashboardController controller = new DashboardController();

    public void start(Stage stage, String role) {

        root = new BorderPane();

        // ================= SIDEBAR =================
        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(20));
        sidebar.setPrefWidth(200);
        sidebar.getStyleClass().add("sidebar");

        Label logo = new Label("📚 LMS");
        logo.getStyleClass().add("logo");

        Label roleLabel = new Label("Role: " + role);
        roleLabel.getStyleClass().add("role-label");

        // ================= BUTTONS =================
        Button dashboardBtn = createBtn("Dashboard");
        Button addBookBtn = createBtn("Add Books");
        Button viewBookBtn = createBtn("View Books");
        Button issueBookBtn = createBtn("Issue Books");
        Button returnBookBtn = createBtn("Return Books");
        Button deleteBookBtn = createBtn("Delete Books");
        Button logoutBtn = createBtn("Logout");

        boolean isAdmin = role.equalsIgnoreCase("Admin");
        boolean isStudent = role.equalsIgnoreCase("Student");

        // ================= ROLE BASED VISIBILITY =================
        sidebar.getChildren().addAll(logo, roleLabel, dashboardBtn);

        if (isAdmin) {
            
            sidebar.getChildren().addAll(
                    addBookBtn,
                    viewBookBtn,
                    deleteBookBtn
            );

        } else if (isStudent) {
            
            sidebar.getChildren().addAll(
                    viewBookBtn,
                    issueBookBtn,
                    returnBookBtn
            );
        }

        sidebar.getChildren().add(logoutBtn);

        // ================= CONTENT =================
        contentPane = new VBox();
        contentPane.setPadding(new Insets(20));
        contentPane.setAlignment(Pos.TOP_LEFT);

        showDashboard();

        // ================= ACTIONS =================
        dashboardBtn.setOnAction(e ->
                controller.handleAction(root, "Dashboard", role, stage));

        addBookBtn.setOnAction(e ->
                controller.handleAction(root, "Add Books", role, stage));

        viewBookBtn.setOnAction(e ->
                controller.handleAction(root, "View Books", role, stage));

        issueBookBtn.setOnAction(e ->
                controller.handleAction(root, "Issue Books", role, stage));

        returnBookBtn.setOnAction(e ->
                controller.handleAction(root, "Return Books", role, stage));

        deleteBookBtn.setOnAction(e ->
                controller.handleAction(root, "Delete Books", role, stage));

        logoutBtn.setOnAction(e ->
                controller.handleAction(root, "Logout", role, stage));

        root.setLeft(sidebar);
        root.setCenter(contentPane);

        Scene scene = new Scene(root, 900, 500);
        scene.getStylesheets().add(
                getClass().getResource("/css/style.css").toExternalForm()
        );

        stage.setScene(scene);
        stage.setTitle("Dashboard");
        stage.show();
    }

    // ================= DEFAULT DASHBOARD =================
    private void showDashboard() {
        contentPane.getChildren().clear();

        Label welcome = new Label("Welcome to Library Management System");
        welcome.getStyleClass().add("welcome-text");

        contentPane.getChildren().add(welcome);
    }

    private Button createBtn(String text) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.getStyleClass().add("sidebar-btn");
        return btn;
    }
}