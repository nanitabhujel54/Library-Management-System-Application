package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import model.DBConnection;

public class ReturnBookController {

    /**
     * Returns a book by student name and book name.
     * Returns "success" if returned, "not_found" if no matching record, "error" if exception occurs.
     */
    public String returnBook(String studentName, String bookName) {

        if (studentName.isEmpty() || bookName.isEmpty()) return "error";

        String sql = "DELETE FROM issue_book WHERE name=? AND book_name=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, studentName);
            stmt.setString(2, bookName);

            int rows = stmt.executeUpdate();
            if (rows > 0) return "success";      // Book returned
            else return "not_found";             // No matching record

        } catch (Exception e) {
            e.printStackTrace();
            return "error";                       // Exception occurred
        }
    }
}
