package dao;


import model.Post;
import java.util.List;
import java.util.Optional;

public interface PostDAO {

    boolean createPost(Post post);


    List<Post> findPostsByUser(int userId);      // profile posts

    List<Post> findAllPosts();                   // feed / discovery

    int countLikes(int postId);

    int countComments(int postId);

    int countShares(int postId);

}

