package dao;

import db.DbConnection;
import model.User;

import java.sql.*;

public class UserDAO {

    public int create(User user) throws Exception {
        String sql = "INSERT INTO users(username, password_hash) VALUES (?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPasswordHash());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }
    

    public User findByUsername(String username) throws Exception {
        String sql = "SELECT * FROM users WHERE username=?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getString("password_hash")
                    );
                }
            }
        }
        return null;
    }
   public boolean insert(User user) {
    String sql = "INSERT INTO users(username, password_hash) VALUES (?, ?)";

    try (Connection conn = DbConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, user.getUsername());
        ps.setString(2, user.getPasswordHash());

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        System.out.println("ERREUR INSERT USER: " + e.getMessage());
        e.printStackTrace();
        return false;
    }
}
}