package com.contact.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.contact.model.User;
import com.contact.util.DBConnection;
import com.contact.util.PasswordUtil;

public class UserDAO {

    // Register new user
    public boolean registerUser(User user) {

        String sql = "INSERT INTO users "
                + "(name, email, password_hash) "
                + "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String hashedPassword =
                    PasswordUtil.hashPassword(user.getPassword());

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, hashedPassword);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Find user by email for login
    public User loginUser(String email) {

        String sql = "SELECT * FROM users WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    User user = new User();

                    user.setId(rs.getInt("id"));
                    user.setName(rs.getString("name"));
                    user.setEmail(rs.getString("email"));

                    // Retrieve stored password hash
                    user.setPassword(
                            rs.getString("password_hash"));

                    // Retrieve Admin or User role
                    user.setRole(
                            rs.getString("role"));

                    // Retrieve account status
                    user.setStatus(
                            rs.getString("status"));

                    return user;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    

public boolean isUserActive(int userId) {

    String sql = "SELECT status FROM users WHERE id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, userId);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return "ACTIVE".equalsIgnoreCase(
                    rs.getString("status"));
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return false;
}

}
