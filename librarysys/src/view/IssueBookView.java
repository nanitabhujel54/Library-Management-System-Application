package view;

import controller.IssueBookController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class IssueBookView {

    private IssueBookController issueController = new IssueBookController();
    private Label messageLabel = new Label();

    public void showInContent(VBox content) {

        content.getChildren().clear();

        // ===== TITLE =====
        Label titleLabel = new Label("Issue Book");
        titleLabel.getStyleClass().add("title");

        // ===== INPUT FIELDS =====
        TextField bookIdField = createInputField("Enter Book ID");
        TextField studentField = createInputField("Enter Student Name");
        TextField bookField = createInputField("Enter Book Name");

        DatePicker issueDatePicker = new DatePicker();
        issueDatePicker.setPromptText("Select Issue Date");

        DatePicker returnDatePicker = new DatePicker();
        returnDatePicker.setPromptText("Select Return Date");

        // ===== BUTTON =====
        Button issueButton = new Button("Issue Book");
        issueButton.getStyleClass().add("btn-primary");

        messageLabel.getStyleClass().add("message-label");

        // ===== ACTION =====
        issueButton.setOnAction(e -> {

            String bookId = bookIdField.getText().trim();
            String studentName = studentField.getText().trim();
            String bookName = bookField.getText().trim();
            String issueDate = issueDatePicker.getValue() != null ? issueDatePicker.getValue().toString() : "";
            String returnDate = returnDatePicker.getValue() != null ? returnDatePicker.getValue().toString() : "";

            // Validation
            if (bookId.isEmpty() || studentName.isEmpty() || bookName.isEmpty()
                    || issueDate.isEmpty() || returnDate.isEmpty()) {

                setMessage("Please fill all fields!", "error");
                return;
            }

            // Confirmation
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setHeaderText("Confirm Issue");
            confirm.setContentText("Book: " + bookName + "\nStudent: " + studentName);

            confirm.showAndWait().ifPresent(res -> {
                if (res == ButtonType.OK) {

                    boolean result = issueController.issueBook(
                            bookId, studentName, bookName, issueDate, returnDate
                    );

                    if (result) {
                        setMessage("Book issued successfully!", "success");

                        // Clear fields
                       bookIdField.clear();
                        studentField.clear();
                        bookField.clear();
                        issueDatePicker.setValue(null);
                        returnDatePicker.setValue(null);

                    } else {
                        setMessage("Failed to issue book!", "error");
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
                bookIdField,
                studentField,
                bookField,
                issueDatePicker,
                returnDatePicker,
                issueButton,
                messageLabel
        );

        content.getChildren().add(layout);
    }

    // ===== HELPER METHODS =====
    private TextField createInputField(String text) {
        TextField tf = new TextField();
        tf.setPromptText(text);
        tf.getStyleClass().add("input");
        return tf;
    }

    private void setMessage(String msg, String type) {
        messageLabel.setText(msg);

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