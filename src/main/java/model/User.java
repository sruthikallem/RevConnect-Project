package model;

import java.time.LocalDateTime;

public class User {

    private int userId;
    private String email;
    private String username;
    private String password;
    private String userType;   // PERSONAL, CREATOR, BUSINESS
    private boolean isPrivate;
    private LocalDateTime createdAt;

    public User() {}

    public User(int userId, String email, String username, String password,
                String userType, boolean isPrivate, LocalDateTime createdAt) {
        this.userId = userId;
        this.email = email;
        this.username = username;
        this.password = password;
        this.userType = userType;
        this.isPrivate = isPrivate;
        this.createdAt = createdAt;
    }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getUserType() { return userType; }
    public void setUserType(String userType) { this.userType = userType; }

    public boolean isPrivate() { return isPrivate; }
    public void setPrivate(boolean isPrivate) { this.isPrivate = isPrivate; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "User{id=" + userId + ", username='" + username + "'}";
    }
}
