package com.revconnect;

import model.Post;

import model.Profile;
import model.User;
import service.PostService;
import service.UserService;
import serviceimpl.PostServiceImpl;
import serviceimpl.UserServiceImpl;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PostServiceTest {

    private final PostService postService = new PostServiceImpl();
    private final UserService userService = new UserServiceImpl();

    @Test
    void testCreatePost() {
    	

    	    String unique = String.valueOf(System.currentTimeMillis());

    	    User user = new User();
    	    user.setEmail("post" + unique + "@gmail.com");
    	    user.setUsername("post" + unique);
    	    user.setPassword("1234");
    	    user.setUserType("PERSONAL");
    	    user.setPrivate(false);

    	    Profile profile = new Profile();
    	    profile.setName("Post User");
    	    profile.setBio("bio");
    	    profile.setProfilePicPath("path");
    	    profile.setLocation("India");

    	    userService.register(user, profile);

    	    User dbUser = userService.login(user.getEmail(), "1234");

    	    Post post = new Post();
    	    post.setUserId(dbUser.getUserId());
    	    post.setContent("JUnit Post");
    	    post.setHashtags("#test");
    	    post.setPromotional(false);

    	    boolean result = postService.createPost(post);

    	    assertTrue(result);
    	}

    @Test
    void testGetAllPosts() {

        List<Post> posts = postService.getAllPosts();
        assertNotNull(posts);
    }
}
