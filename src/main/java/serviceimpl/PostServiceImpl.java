package serviceimpl;

import dao.CommentDAO;
import dao.LikeDAO;
import dao.PostDAO;
import dao.ShareDAO;

import model.Post;

import repository.CommentRepository;
import repository.LikeRepository;
import repository.PostRepository;
import repository.ShareRepository;

import service.PostService;
import util.DBConnectionUtil;

import java.sql.Connection;
import java.util.List;

public class PostServiceImpl implements PostService {

    private final PostDAO postDAO = new PostRepository();
    private final LikeDAO likeDAO = new LikeRepository();
    private final CommentDAO commentDAO = new CommentRepository();
    private final ShareDAO shareDAO = new ShareRepository();

    // ================= CREATE =================

    @Override
    public boolean createPost(Post post) {
        return postDAO.createPost(post);
    }

    // ================= FETCH =================

    @Override
    public List<Post> getPostsByUser(int userId) {
        return postDAO.findPostsByUser(userId);
    }

    /**
     * 🔥 IMPORTANT FIX HERE
     * Feed loads counts using ONE DB connection
     */
    @Override
    public List<Post> getAllPosts() {

        List<Post> posts = postDAO.findAllPosts();

        // reuse single connection for feed
        try (Connection conn = DBConnectionUtil.getConnection()) {

            PostRepository postRepo = (PostRepository) postDAO;

            for (Post post : posts) {

                int postId = post.getPostId();

                post.setLikeCount(
                        postRepo.countLikes(conn, postId)
                );
                post.setCommentCount(
                        postRepo.countComments(conn, postId)
                );
                post.setShareCount(
                        postRepo.countShares(conn, postId)
                );
            }

        } catch (Exception e) {
            e.printStackTrace(); // or logger if you want
        }

        return posts;
    }

    // ================= SINGLE COUNT METHODS =================
    // OK for one-off usage (NOT inside feed loops)

    @Override
    public int getLikeCount(int postId) {
        return postDAO.countLikes(postId);
    }

    @Override
    public int getCommentCount(int postId) {
        return postDAO.countComments(postId);
    }

    @Override
    public int getShareCount(int postId) {
        return postDAO.countShares(postId);
    }

    // ================= REACH =================

    @Override
    public int getReach(int postId) {
        return getLikeCount(postId)
             + getCommentCount(postId)
             + getShareCount(postId);
    }

    // ================= ACTIONS =================

    @Override
    public boolean likePost(int postId, int userId) {
        return likeDAO.addLike(postId, userId);
    }

    @Override
    public boolean commentPost(int postId, int userId, String text) {
        return commentDAO.addComment(postId, userId, text);
    }

    @Override
    public boolean sharePost(int postId, int userId) {
        return shareDAO.addShare(postId, userId);
    }
}
