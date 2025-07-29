/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.ArrayList;
/**
 *
 * @author WINDOWS 11
 */
public class Users {
    static String port = "3306";
    static String dbName = "SimpleWebApp";
    static String dbUser = "root";
    static String dbPass = "1234";
    
    static String connStr = "jdbc:mysql://localhost:" + port + "/" + dbName + "?user=" + dbUser + "&password=" + dbPass + "&useSSL=false&allowPublicKeyRetrieval=true";
    
    public static ArrayList<String[]> getUsers(String role) throws SQLException{
        try(Connection conn = DriverManager.getConnection(connStr)){
            ArrayList<String[]> arrList = new ArrayList<String[]>();
            PreparedStatement stmt = null;
            if(role.equals("admin")){
                stmt = conn.prepareStatement("SELECT user_name, role FROM users");
                ResultSet rs = stmt.executeQuery();
                while(rs.next()){
                    String[] arr = {rs.getString("user_name"), rs.getString("role")}; 
                    arrList.add(arr);
                }
                return arrList;
            }
        }
        return null;
    }
}
