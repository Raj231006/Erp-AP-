package edu.univ.erp.auth;

public class UserAuth {

    private int userId;
    private String username;
    private String role;
    private String passwordHash;  // NEW FIELD
    public UserAuth() {}
    public UserAuth(int userId, String username, String role) {
        this.userId = userId;
        this.username = username;
        this.role = role;
    }
    // ======= GETTERS =======
    public int getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getRole() { return role; }
    public String getPasswordHash() { return passwordHash; } // NEW
    // ======= SETTERS =======
    public void setUserId(int userId) { this.userId = userId; }
    public void setUsername(String username) { this.username = username; }
    public void setRole(String role) { this.role = role; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; } // NEW
}

