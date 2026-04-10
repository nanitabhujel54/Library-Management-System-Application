package view;

import controller.ViewBookController;
import controller.ViewBookController.Book;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.util.List;

public class ViewBook {

    private ViewBookController controller = new ViewBookController();
    private ObservableList<Book> bookData = FXCollections.observableArrayList();

    public void showInContent(VBox content) {

        content.getChildren().clear();

        // ===== TITLE =====
        Label titleLabel = new Label("view Books");
        titleLabel.getStyleClass().add("title");

        // ===== SEARCH BAR =====
        TextField searchField = new TextField();
        searchField.setPromptText("Search by Book ID or Title");
        searchField.getStyleClass().add("input");

        Button searchBtn = new Button("Search");
        searchBtn.getStyleClass().add("btn-primary");

        // ===== TABLE VIEW =====
        TableView<Book> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Book, Integer> idCol = new TableColumn<>("Book ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Book, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));

        TableColumn<Book, String> authorCol = new TableColumn<>("Author");
        authorCol.setCellValueFactory(new PropertyValueFactory<>("author"));

        TableColumn<Book, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        table.getColumns().addAll(idCol, titleCol, authorCol, statusCol);

        // ===== LOAD DATA =====
        bookData.setAll(controller.getAllBooks());
        table.setItems(bookData);

        // ===== SEARCH ACTION =====
        searchBtn.setOnAction(e -> filterBooks(searchField.getText().trim(), table));

        searchField.textProperty().addListener((obs, oldVal, newVal) ->
                filterBooks(newVal.trim(), table)
        );

        // ===== LAYOUT =====
        VBox layout = new VBox(12);
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setPadding(new Insets(20));

        layout.getChildren().addAll(
                titleLabel,
                searchField,
                searchBtn,
                table
        );

        content.getChildren().add(layout);
    }

    // ===== FILTER METHOD =====
    private void filterBooks(String keyword, TableView<Book> table) {
        List<Book> filtered = controller.searchBooks(keyword);
        bookData.setAll(filtered);
        table.setItems(bookData);
    }
}