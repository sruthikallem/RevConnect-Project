package repository;

import util.DBConnectionUtil;

import java.sql.*;

import dao.LikeDAO;

public class LikeRepository implements LikeDAO {

    @Override
    public boolean addLike(int postId, int userId) {

        if (alreadyLiked(postId, userId)) {
            return false;
        }

        String sql = "INSERT INTO likes(like_id, post_id, user_id) VALUES (LIKE_SEQ.NEXTVAL, ?, ?)";

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, postId);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private boolean alreadyLiked(int postId, int userId) {

        String sql = "SELECT COUNT(*) FROM likes WHERE post_id=? AND user_id=?";

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, postId);
            ps.setInt(2, userId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

}
