package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import model.DBConnection;

public class DeleteBookController {
    /**
     * Deletes a book by ID (required) and optional title.
     * Returns true if a row was actually deleted.
     */
    public boolean deleteBook(String bookId, String bookName) {
        if (bookId.isEmpty()) return false; // ID is required

        String sql;
        boolean useTitle = !bookName.isEmpty();
        // Use title in WHERE clause only if provided
        if (useTitle) {
            sql = "DELETE FROM book WHERE id=? AND title=?";
        } else {
            sql = "DELETE FROM book WHERE id=?";
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, Integer.parseInt(bookId)); // assuming ID is INT
            if (useTitle) stmt.setString(2, bookName);

            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}