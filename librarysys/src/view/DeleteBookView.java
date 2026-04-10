package view;

import controller.DeleteBookController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class DeleteBookView {

    private DeleteBookController deleteController = new DeleteBookController();
    private Label messageLabel = new Label();

    public void showInContent(VBox content) {

        content.getChildren().clear();

        // ===== TITLE =====
        Label titleLabel = new Label("Delete Book");
        titleLabel.getStyleClass().add("title");

        // ===== INPUT FIELDS =====
        TextField bookIDField = createInputField("Enter Book ID (Required)");
        TextField bookNameField = createInputField("Enter Book Name (Optional)");

        // ===== BUTTON =====
        Button deleteButton = new Button("Delete Book");
        deleteButton.getStyleClass().add("btn-primary");

        messageLabel.getStyleClass().add("message-label");

        // ===== DELETE ACTION =====
        deleteButton.setOnAction(e -> {

            String id = bookIDField.getText().trim();
            String name = bookNameField.getText().trim();

            if (id.isEmpty()) {
                setMessage("Book ID is required!", "error");
                return;
            }

            // Confirmation dialog
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setHeaderText("Confirm Delete");
            confirm.setContentText("Book ID: " + id +
                    (name.isEmpty() ? "" : "\nBook Name: " + name));

            confirm.showAndWait().ifPresent(res -> {
                if (res == ButtonType.OK) {

                    boolean deleted = deleteController.deleteBook(id, name);

                    if (deleted) {
                        setMessage("Book deleted successfully!", "success");
                       // bookIDField.clear();
                       // bookNameField.clear();
                    } else {
                        setMessage("Failed to delete book!", "error");
                    }
                }
            });
        });

        // ===== LAYOUT =====
        VBox layout = new VBox(12);
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setPadding(new Insets(20));

        layout.getChildren().addAll(
                titleLabel,
                bookIDField,
                bookNameField,
                deleteButton,
                messageLabel
        );

        content.getChildren().add(layout);
    }

    // ===== HELPER METHODS =====
    private TextField createInputField(String placeholder) {
        TextField tf = new TextField();
        tf.setPromptText(placeholder);
        tf.getStyleClass().add("input");
        return tf;
    }

    private void setMessage(String text, String type) {
        messageLabel.setText(text);

        switch (type) {
            case "success":
                messageLabel.setStyle("-fx-text-fill: green;");
                break;
            case "error":
                messageLabel.setStyle("-fx-text-fill: red;");
                break;
        }
    }
}