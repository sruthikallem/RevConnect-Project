package repository;

import model.User;
import util.DBConnectionUtil;

import java.sql.*;

public class UserRepository {

    // -------- SAVE USER (Registration) --------
    public int saveUser(User user) {

        String sql = "INSERT INTO USERS " +
                "(USER_ID, EMAIL, USERNAME, PASSWORD, USER_TYPE, IS_PRIVATE) " +
                "VALUES (USER_SEQ.NEXTVAL, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, new String[]{"USER_ID"})) {

            ps.setString(1, user.getEmail().trim());
            ps.setString(2, user.getUsername().trim());
            ps.setString(3, user.getPassword().trim());
            ps.setString(4, user.getUserType());
            ps.setBoolean(5, user.isPrivate());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1); // return generated userId
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    // -------- LOGIN --------
    public User findByEmailAndPassword(String email, String password) {

        String sql = "SELECT * FROM USERS WHERE EMAIL = ? AND PASSWORD = ?";

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email.trim());
            ps.setString(2, password.trim());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User user = new User();
                user.setUserId(rs.getInt("USER_ID"));
                user.setEmail(rs.getString("EMAIL"));
                user.setUsername(rs.getString("USERNAME"));
                user.setPassword(rs.getString("PASSWORD"));
                user.setUserType(rs.getString("USER_TYPE"));
                user.setPrivate(rs.getBoolean("IS_PRIVATE"));
                return user;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
