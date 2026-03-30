package vn.codegym.jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Author: WanBi
 * Email : anhnbt.it@gmail.com
 */
public class DBConnection {
    public static final String jdbcURL = "jdbc:mysql://localhost:3306/classicmodels";
    public static final String jdbcUsername = "root";
    public static final String jdbcPassword = "123456";
    private static Connection conn;

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            if (conn == null || conn.isClosed()) {
                conn = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
                if (conn != null) {
                    System.out.println("Connection created successfully");
                }
            }
            return conn;
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
