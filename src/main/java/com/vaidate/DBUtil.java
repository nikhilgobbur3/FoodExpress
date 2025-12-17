package com.vaidate;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/Restorent",
                "root",
                "22556688Ay@"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
