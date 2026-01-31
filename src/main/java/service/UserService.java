package service;

import model.User;

import model.Profile;

public interface UserService {

    boolean register(User user, Profile profile);

    User login(String email, String password);

    boolean updatePrivacy(int userId, boolean isPrivate);
}
