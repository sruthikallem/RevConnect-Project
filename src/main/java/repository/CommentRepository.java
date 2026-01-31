package repository;


import dao.CommentDAO;

import util.DBConnectionUtil;

import java.sql.*;


public class CommentRepository implements CommentDAO {


    @Override
    public boolean addComment(int postId, int userId, String text) {

        String sql = "INSERT INTO comments"+"(comment_id,post_id, user_id, comment_text) VALUES (COMMENT_SEQ.NEXTVAL,?, ?, ?)";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, postId);
            ps.setInt(2, userId);
            ps.setString(3, text);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
