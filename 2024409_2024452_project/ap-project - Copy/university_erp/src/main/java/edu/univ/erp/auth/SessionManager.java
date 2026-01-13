package edu.univ.erp.auth;

public final class SessionManager {

    private static UserAuth currentUser = null;

    private SessionManager() {}

    public static void setCurrentUser(UserAuth user) {
        currentUser = user;
    }

    public static UserAuth getCurrentUser() {
        return currentUser;
    }

    public static void clear() {
        currentUser = null;
    }

    public static boolean isLoggedIn() {
        return currentUser != null;
    }

    public static int getUserId() {
        return currentUser == null ? -1 : currentUser.getUserId();
    }

    public static String getUsername() {
        return currentUser == null ? null : currentUser.getUsername();
    }

    public static String getRole() {
        return currentUser == null ? null : currentUser.getRole();
    }
}
