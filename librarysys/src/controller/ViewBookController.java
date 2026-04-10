package controller;

import model.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ViewBookController {

    // Inner class to hold book info
    public static class Book {
        private int id;
        private String title;
        private String author;
        private String status; // Available / Issued

        public Book(int id, String title, String author, String status) {
            this.id = id;
            this.title = title;
            this.author = author;
            this.status = status;
        }

        // Getters for TableView
        public int getId() { return id; }
        public String getTitle() { return title; }
        public String getAuthor() { return author; }
        public String getStatus() { return status; }
    }

    // Get all books
    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT b.id, b.title, b.author, " +
                     "CASE WHEN ib.id IS NULL THEN 'Available' ELSE 'Issued' END AS status " +
                     "FROM book b LEFT JOIN issue_book ib ON b.title = ib.book_name";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                books.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return books;
    }

    // Search books by ID or Title
    public List<Book> searchBooks(String keyword) {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT b.id, b.title, b.author, " +
                     "CASE WHEN ib.id IS NULL THEN 'Available' ELSE 'Issued' END AS status " +
                     "FROM book b LEFT JOIN issue_book ib ON b.title = ib.book_name " +
                     "WHERE b.id = ? OR b.title LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            int bookId = -1;
            try { bookId = Integer.parseInt(keyword); } catch (Exception ignored) {}

            pst.setInt(1, bookId);
            pst.setString(2, "%" + keyword + "%");

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                books.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return books;
    }
}