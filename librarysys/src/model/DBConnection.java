package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private final static String url = "jdbc:mysql://localhost:3306/library_DB";
    private final static String user = "root";
    private final static String password = "@/<nanita2008>";

    public static Connection getConnection() {    // abstraction
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Database connected.");
            return conn;
        } catch (SQLException e) {
            System.out.println("Database connection failed.");
            e.printStackTrace();
            return null;
        }
    }
}