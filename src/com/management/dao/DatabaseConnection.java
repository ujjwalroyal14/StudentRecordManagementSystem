package com.management.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    static String url = "jdbc:mysql://localhost:3306/student_db";
    static String user = "root";
    static String password = "Ujjwal@5094";

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected");

        } catch (Exception e) {

            System.out.println(e);

        }

        return con;
    }
}