package edu.univ.erp.access;

import edu.univ.erp.auth.SessionManager;
import edu.univ.erp.service.MaintenanceService;

import javax.swing.*;

/**
 * Centralized Access Control for all roles & permissions.
 * Now moved to the new "access" layer.
 */
public class AccessControl {

    /**
     * Checks whether the current user has at least one of the allowed roles.
     * Returns true if allowed, false otherwise.
     */
    public static boolean requireRole(String... allowedRoles) {

        // Not logged in → Block
        if (!SessionManager.isLoggedIn()) {
            JOptionPane.showMessageDialog(
                    null,
                    "You must be logged in!",
                    "Access Denied",
                    JOptionPane.ERROR_MESSAGE
            );
            return false;
        }

        String userRole = SessionManager.getRole();

        // Allow if a matching role exists
        for (String role : allowedRoles) {
            if (role.equalsIgnoreCase(userRole)) {
                return true;
            }
        }

        // Block unauthorized role
        JOptionPane.showMessageDialog(
                null,
                "Access restricted!\nYour role: " + userRole,
                "Access Denied",
                JOptionPane.ERROR_MESSAGE
        );

        return false;
    }

    /**
     * Blocks write operations when maintenance mode is ON.
     * Admin is allowed to write even in maintenance mode.
     *
     * Returns:
     *   true  → write allowed
     *   false → write blocked
     */
    public static boolean requireWritable() {

        // Admin can always write, even in maintenance mode.
        if ("ADMIN".equalsIgnoreCase(SessionManager.getRole())) {
            return true;
        }

        MaintenanceService service = new MaintenanceService();
        boolean maintenance = service.isMaintenanceOn();

        // Block writes for non-admin users when maintenance mode is ON
        if (maintenance) {
            JOptionPane.showMessageDialog(
                    null,
                    "System is in Maintenance Mode.\n" +
                            "All modifications are temporarily disabled.",
                    "Read-Only Mode",
                    JOptionPane.WARNING_MESSAGE
            );
            return false;
        }

        return true; // Writing allowed
    }
}

