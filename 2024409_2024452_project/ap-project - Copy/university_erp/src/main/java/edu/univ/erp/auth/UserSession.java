package edu.univ.erp.auth;

public class UserSession {
    private static int userId;
    private static String role;

    public static void start(int id, String userRole) {
        userId = id;
        role = userRole;
    }

    public static int getUserId() {
        return userId;
    }

    public static String getRole() {
        return role;
    }
}

