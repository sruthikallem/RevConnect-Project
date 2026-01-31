package service;

import model.Post;




import java.util.List;

public interface PostService {

    boolean createPost(Post post);

    List<Post> getPostsByUser(int userId);

    List<Post> getAllPosts();   // for feed

    int getLikeCount(int postId);

    int getCommentCount(int postId);

    int getShareCount(int postId);

    int getReach(int postId);

    boolean likePost(int postId, int userId);

    boolean commentPost(int postId, int userId, String text);

    boolean sharePost(int postId, int userId);

}
