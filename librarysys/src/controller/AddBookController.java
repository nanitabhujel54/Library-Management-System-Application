package controller;

import model.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddBookController {

    public boolean addBook(String title, String author) {
    	boolean status = false;
        String sql = "INSERT INTO book ( title, author) VALUES (?, ?)";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);

//            stmt.setString(1, id);
              
            stmt.setString(1, title);
            stmt.setString(2, author);

            stmt.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}