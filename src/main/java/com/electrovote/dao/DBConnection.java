package com.electrovote.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/electravote";
    private static final String USER = "CodingFoxie";
    private static final String PASSWORD = "CodingFoxie";

    static {
    	try {
			Class.forName("com.mysql.js.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
    }
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
