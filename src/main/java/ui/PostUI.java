package ui;

import model.Post;


import model.User;
import service.PostService;
import serviceimpl.PostServiceImpl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.Scanner;

public class PostUI {

    private static final Logger logger = LogManager.getLogger(PostUI.class);

    private final Scanner scanner = new Scanner(System.in);
    private final PostService postService = new PostServiceImpl();
    private final User user;

    public PostUI(User user) {
        this.user = user;
    }

    public void createPost() {

        System.out.println("\n===== CREATE POST =====");

        Post post = new Post();
        post.setUserId(user.getUserId());

        System.out.print("Enter content: ");
        post.setContent(scanner.nextLine());

        System.out.print("Enter hashtags: ");
        post.setHashtags(scanner.nextLine());

        post.setPromotional(false);

        boolean success = postService.createPost(post);

        if (success) {
            logger.info("Post created successfully by userId={}", user.getUserId());
            System.out.println("Post created successfully!");
        } else {
            logger.error("Post creation failed for userId={}", user.getUserId());
            System.out.println("Failed to create post.");
        }
    }

    public void viewMyPosts() {

        System.out.println("\n===== MY POSTS =====");

        List<Post> posts = postService.getPostsByUser(user.getUserId());

        if (posts.isEmpty()) {
            System.out.println("No posts found.");
            return;
        }

        for (Post p : posts) {
            System.out.println("Post ID: " + p.getPostId());
            System.out.println("Content: " + p.getContent());
            System.out.println("Hashtags: " + p.getHashtags());

            int likes = postService.getLikeCount(p.getPostId());
            int comments = postService.getCommentCount(p.getPostId());
            int shares = postService.getShareCount(p.getPostId());
            int reach = postService.getReach(p.getPostId());

            System.out.println("Likes: " + likes);
            System.out.println("Comments: " + comments);
            System.out.println("Shares: " + shares);
            System.out.println("Reach: " + reach);

            System.out.println("-------------------------");
        }
    }

    public void viewFeed() {

        

        List<Post> posts = postService.getAllPosts();
        System.out.println("\n===== FEED =====");


        for (Post p : posts) {


            System.out.println("Post ID: " + p.getPostId());
            System.out.println("User ID: " + p.getUserId());
            System.out.println("Content: " + p.getContent());

            System.out.println("Likes: " + p.getLikeCount());
            System.out.println("Comments: " + p.getCommentCount());
            System.out.println("Shares: " + p.getShareCount());

            System.out.println("-------------------------");
        }
    }


    public void likePost() {
        System.out.print("Enter Post ID to like: ");
        int postId = Integer.parseInt(scanner.nextLine());

        boolean success = postService.likePost(postId, user.getUserId());

        if (success) {
            logger.info("Post liked successfully. postId={}, userId={}", postId, user.getUserId());
            System.out.println("Post liked!");
        } else {
            logger.warn("Failed to like post. postId={}, userId={}", postId, user.getUserId());
            System.out.println("You already liked this post or error occurred.");
        }
    }

    public void commentOnPost() {
        System.out.print("Enter Post ID to comment: ");
        int postId = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter comment: ");
        String text = scanner.nextLine();

        boolean success = postService.commentPost(postId, user.getUserId(), text);

        if (success) {
            logger.info("Comment added successfully. postId={}, userId={}", postId, user.getUserId());
            System.out.println("Comment added!");
        } else {
            logger.error("Failed to add comment. postId={}, userId={}", postId, user.getUserId());
            System.out.println("Failed to add comment.");
        }
    }

    public void sharePost() {
        System.out.print("Enter Post ID to share: ");
        int postId = Integer.parseInt(scanner.nextLine());

        boolean success = postService.sharePost(postId, user.getUserId());

        if (success) {
            logger.info("Post shared successfully. postId={}, userId={}", postId, user.getUserId());
            System.out.println("Post shared!");
        } else {
            logger.error("Failed to share post. postId={}, userId={}", postId, user.getUserId());
            System.out.println("Failed to share post.");
        }
    }
}
