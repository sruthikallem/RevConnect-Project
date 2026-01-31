package repository;

import dao.PostDAO;
import model.Post;
import util.DBConnectionUtil;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PostRepository implements PostDAO {

    private static final Logger logger = LogManager.getLogger(PostRepository.class);

    // ================= CREATE POST =================

    @Override
    public boolean createPost(Post post) {

        String sql = """
            INSERT INTO POSTS
            (POST_ID, USER_ID, CONTENT, HASHTAGS, IS_PROMOTIONAL, SCHEDULED_TIME)
            VALUES (POST_SEQ.NEXTVAL, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, post.getUserId());
            ps.setString(2, post.getContent());
            ps.setString(3, post.getHashtags());
            ps.setBoolean(4, post.isPromotional());
            ps.setTimestamp(5, post.getScheduledTime());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            logger.error("Error creating post", e);
            return false;
        }
    }

    // ================= FETCH POSTS =================

    @Override
    public List<Post> findPostsByUser(int userId) {

        String sql = "SELECT * FROM posts WHERE user_id = ? ORDER BY created_at DESC";
        List<Post> posts = new ArrayList<>();

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    posts.add(mapPost(rs));
                }
            }

        } catch (SQLException e) {
            logger.error("Error fetching user posts", e);
        }
        return posts;
    }

    @Override
    public List<Post> findAllPosts() {

        String sql = "SELECT * FROM posts ORDER BY created_at DESC";
        List<Post> posts = new ArrayList<>();

        try (Connection conn = DBConnectionUtil.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                posts.add(mapPost(rs));
            }

        } catch (SQLException e) {
            logger.error("Error fetching all posts", e);
        }
        return posts;
    }

    // ================= COUNT METHODS (SAFE DEFAULT) =================

    @Override
    public int countLikes(int postId) {
        try (Connection conn = DBConnectionUtil.getConnection()) {
            return countLikes(conn, postId);
        } catch (SQLException e) {
            logger.error("Error counting likes for postId=" + postId, e);
            return 0;
        }
    }

    @Override
    public int countComments(int postId) {
        try (Connection conn = DBConnectionUtil.getConnection()) {
            return countComments(conn, postId);
        } catch (SQLException e) {
            logger.error("Error counting comments for postId=" + postId, e);
            return 0;
        }
    }

    @Override
    public int countShares(int postId) {
        try (Connection conn = DBConnectionUtil.getConnection()) {
            return countShares(conn, postId);
        } catch (SQLException e) {
            logger.error("Error counting shares for postId=" + postId, e);
            return 0;
        }
    }

    // ================= FEED-OPTIMIZED METHODS =================
    // Use THESE from Service when looping posts

    public int countLikes(Connection conn, int postId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM likes WHERE post_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = executeCount(ps, postId)) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    public int countComments(Connection conn, int postId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM comments WHERE post_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = executeCount(ps, postId)) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    public int countShares(Connection conn, int postId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM shares WHERE post_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = executeCount(ps, postId)) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    // ================= COMMON HELPERS =================

    private ResultSet executeCount(PreparedStatement ps, int postId) throws SQLException {
        ps.setInt(1, postId);
        return ps.executeQuery();
    }

    private Post mapPost(ResultSet rs) throws SQLException {
        Post post = new Post();
        post.setPostId(rs.getInt("post_id"));
        post.setUserId(rs.getInt("user_id"));
        post.setContent(rs.getString("content"));
        post.setHashtags(rs.getString("hashtags"));
        post.setPromotional(rs.getBoolean("is_promotional"));
        return post;
    }
}
