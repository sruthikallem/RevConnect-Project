package dao;

import model.User;

import java.util.Optional;

public interface UserDAO {

    boolean saveUser(User user);                 // Register

    Optional<User> findByEmail(String email);    // Login fetch

    boolean updatePrivacy(int userId, boolean isPrivate);
}

