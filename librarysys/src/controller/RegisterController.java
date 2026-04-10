package controller;

import model.DBConnection;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterController {

    public boolean register(String fullname, String email, String username, String password, String role) {

        String sql = "INSERT INTO users(fullname, email, username, password, role) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, fullname);
            pst.setString(2, email);
            pst.setString(3, username);
            pst.setString(4, password);
            pst.setString(5, role);

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}