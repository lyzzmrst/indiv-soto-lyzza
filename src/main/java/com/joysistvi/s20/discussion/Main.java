package com.joysistvi.s20.discussion;

import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {

    static String url = "jdbc:mysql://localhost:3306/studio_db";
    static String username = "root";
    static String password = "";
    public static void main(String[] args) {
        testConnection();
    }
    static void testConnection(){
        try{
            DriverManager.getConnection(url, username, password);
            System.out.println("Connected Successfully");
        } catch (SQLException e){
            System.out.println("Connection Error: " + e);
        }
    }
}
