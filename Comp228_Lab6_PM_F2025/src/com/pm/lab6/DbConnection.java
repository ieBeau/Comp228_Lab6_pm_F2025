package com.pm.lab6;

import java.sql.*;

public class DbConnection {

    private static final String url = "jdbc:mysql://localhost:3306/lab6";
    private static final String username = "root";
    private static final String password = "8272022!";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

}
