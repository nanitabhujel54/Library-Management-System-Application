package view;
import controller.AddBookController;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class AddBookView {
	private AddBookController addController = new AddBookController();
    public void showInContent(VBox content) {
        content.getChildren().clear();
        content.setSpacing(10);
        content.setPadding(new Insets(20));
        Label titleLabel = new Label("Add Book");
        TextField titleField = new TextField();
        titleField.setPromptText("Book Name");
        TextField authorField = new TextField();
        authorField.setPromptText("Author");
        Label messageLabel = new Label(); // For feedback messages
        Button addBtn = new Button("Add Book");
        addBtn.setOnAction(e -> {
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();
            // Validation
            if (title.isEmpty() || author.isEmpty()) {
                setMessage(messageLabel, "Please fill all fields!", "error");
                return;
            }
            // Add book
            boolean result = addController.addBook(title, author);
            if (result) {
                setMessage(messageLabel, "Book Added Successfully!", "success");
                titleField.clear();
                authorField.clear();
            } else {
                setMessage(messageLabel, "Failed to add book!", "error");
            }
        });

        content.getChildren().addAll(titleLabel, titleField, authorField, addBtn, messageLabel);
    }

    // Method to show feedback messages
    private void setMessage(Label label, String message, String type) {
        label.setText(message);
        switch (type) {
            case "success":
                label.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
                break;
            case "error":
                label.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
                break;
            default:
                label.setStyle("-fx-text-fill: black;");
        }
    }
}