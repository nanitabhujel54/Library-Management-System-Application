package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.DBConnection;

public class IssueBookController {

    public boolean issueBook(String bookId, String name, String bookName, String issueDate, String returnDate) {

        if (bookId.isEmpty() || name.isEmpty() || bookName.isEmpty() || issueDate.isEmpty() || returnDate.isEmpty())
            return false;

        String checkBookSql = "SELECT * FROM books WHERE book_id = ?";
        String checkIssuedSql = "SELECT * FROM issue_book WHERE book_id = ?";
        String insertSql = "INSERT INTO issue_book (book_id, name, book_name, issue_date, return_date) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            // ✅ 1. Check if book exists in books table
            try (PreparedStatement pst = con.prepareStatement(checkBookSql)) {
                pst.setInt(1, Integer.parseInt(bookId));
                ResultSet rs = pst.executeQuery();

                if (!rs.next()) {
                    return false; // ❌ book_id NOT in database
                }
            }

            // ✅ 2. Check if already issued
            try (PreparedStatement pst = con.prepareStatement(checkIssuedSql)) {
                pst.setInt(1, Integer.parseInt(bookId));
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    return false; // ❌ already issued
                }
            }

            // ✅ 3. Issue book
            try (PreparedStatement pst = con.prepareStatement(insertSql)) {

                pst.setInt(1, Integer.parseInt(bookId));
                pst.setString(2, name);
                pst.setString(3, bookName);
                pst.setString(4, issueDate);
                pst.setString(5, returnDate);

                int rows = pst.executeUpdate();
                return rows > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}