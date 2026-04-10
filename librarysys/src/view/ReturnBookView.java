package view;

import controller.ReturnBookController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class ReturnBookView {

    private ReturnBookController returnController = new ReturnBookController();
    private Label messageLabel = new Label();

    public void showInContent(VBox content) {

        content.getChildren().clear();

        // ===== TITLE =====
        Label titleLabel = new Label("Return Book");
        titleLabel.getStyleClass().add("title");

        // ===== INPUT FIELDS =====
        TextField studentField = createInputField("Enter Student Name");
        TextField bookField = createInputField("Enter Book Name");

        // ===== BUTTON =====
        Button returnButton = new Button("Return Book");
        returnButton.getStyleClass().add("btn-primary");

        messageLabel.getStyleClass().add("message-label");

        // ===== RETURN ACTION =====
        returnButton.setOnAction(e -> {

            String studentName = studentField.getText().trim();
            String bookName = bookField.getText().trim();

            if (studentName.isEmpty() || bookName.isEmpty()) {
                setMessage("Please fill all fields!", "error");
                return;
            }

            // Confirmation dialog
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setHeaderText("Confirm Return");
            confirm.setContentText("Student: " + studentName + "\nBook: " + bookName);

            confirm.showAndWait().ifPresent(res -> {
                if (res == ButtonType.OK) {

                    String result = returnController.returnBook(studentName, bookName);

                    switch (result) {
                        case "success":
                            setMessage("Book returned successfully!", "success");
                            studentField.clear();
                            bookField.clear();
                            break;

                        case "not_found":
                            setMessage("No matching record found!", "error");
                            break;

                        default:
                            setMessage("An error occurred!", "error");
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
                studentField,
                bookField,
                returnButton,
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