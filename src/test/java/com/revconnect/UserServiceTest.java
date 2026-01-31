package com.revconnect;

import model.Profile;
import model.User;
import service.UserService;
import serviceimpl.UserServiceImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    private final UserService userService = new UserServiceImpl();

    private String randomEmail() {
        return "user" + System.currentTimeMillis() + "@gmail.com";
    }

    private String randomUsername() {
        return "user" + System.currentTimeMillis();
    }

    @Test
    void testRegisterUser() {

        String email = randomEmail();
        String username = randomUsername();

        User user = new User();
        user.setEmail(email);
        user.setUsername(username);
        user.setPassword("1234");
        user.setUserType("PERSONAL");
        user.setPrivate(false);

        Profile profile = new Profile();
        profile.setName("User Test1");
        profile.setBio("Testing registration");
        profile.setProfilePicPath("path");
        profile.setLocation("India");

        boolean result = userService.register(user, profile);

        assertTrue(result);
    }

    @Test
    void testLoginUser() {

        String email = randomEmail();
        String username = randomUsername();

        User user = new User();
        user.setEmail(email);
        user.setUsername(username);
        user.setPassword("1234");
        user.setUserType("PERSONAL");
        user.setPrivate(false);

        Profile profile = new Profile();
        profile.setName("User Test2");
        profile.setBio("Testing login");
        profile.setProfilePicPath("path");
        profile.setLocation("India");

        userService.register(user, profile);

        User loggedInUser = userService.login(email, "1234");

        assertNotNull(loggedInUser);
    }
}
