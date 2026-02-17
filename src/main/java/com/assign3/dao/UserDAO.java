package com.assign3.dao;

import java.sql.*;
import java.util.*;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;

import com.assign3.model.User;

public class UserDAO {

    private static final String URL = "jdbc:mysql://localhost:3304/assign3_security";
    private static final String USER = "comp3026_w2026_jt";
    private static final String PASS = "class123";

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }

    
    private String hashPassword(String password) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(password.getBytes(StandardCharsets.UTF_8));
        StringBuilder sb = new StringBuilder();
        for (byte b : hash) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    
    public boolean insertUser(String username, String password,
                              String mobile, String email) throws Exception {

        String sql = "INSERT INTO users (username, password_hash, mobile, email) VALUES (?, ?, ?, ?)";
        String hashed = hashPassword(password);

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, hashed);
            ps.setString(3, mobile);
            ps.setString(4, email);

            return ps.executeUpdate() > 0;
        }
    }

    
    public List<User> selectUsers() throws Exception {

        String sql = "SELECT * FROM users";
        List<User> list = new ArrayList<>();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                User u = new User();
                u.setUserId(rs.getInt("user_id"));
                u.setUsername(rs.getString("username"));
                u.setPasswordHash(rs.getString("password_hash"));
                u.setMobile(rs.getString("mobile"));
                u.setEmail(rs.getString("email"));
                list.add(u);
            }
        }

        return list;
    }

   
    public void updateUser(int id, String mobile, String email) throws Exception {

        String sql = "UPDATE users SET mobile=?, email=? WHERE user_id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mobile);
            ps.setString(2, email);
            ps.setInt(3, id);
            ps.executeUpdate();
        }
    }

    
    public void deleteUser(int id) throws Exception {

        String sql = "DELETE FROM users WHERE user_id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
