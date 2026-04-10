package controller;

import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import view.*;

public class DashboardController {

    public void handleAction(BorderPane root, String action, String role, Stage stage) {

        VBox content = (VBox) root.getCenter();
        switch (action) {
            case "Dashboard":
                content.getChildren().clear();
                content.getChildren().add(new javafx.scene.control.Label("Welcome to Dashboard"));
                break;
            case "Add Books":
                new AddBookView().showInContent(content);
                break;
            case "View Books":
                new ViewBook().showInContent(content);
                break;
            case "Issue Books":
                new IssueBookView().showInContent(content);
                break;
            case "Return Books":
                new ReturnBookView().showInContent(content);
                break;

            case "Delete Books":
                new DeleteBookView().showInContent(content);
                break;

            case "Logout":
                new LoginRegisterView().start(stage);
                break;
        }
    }
}