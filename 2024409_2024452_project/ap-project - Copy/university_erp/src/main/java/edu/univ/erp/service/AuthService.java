package edu.univ.erp.service;

import edu.univ.erp.data.UserAuthDAO;
import edu.univ.erp.auth.UserAuth;

/**
 * Authentication service responsible for validating login credentials.
 *
 * This class now follows the NEW project architecture:
 *   - Service layer → handles business logic
 *   - Data layer   → performs database operations
 */
public class AuthService {

    private final UserAuthDAO userAuthDAO = new UserAuthDAO();

    /**
     * Validates login credentials using UserAuthDAO.
     *
     * @param username Username entered by user
     * @param password Raw password (unhashed)
     * @return UserAuth object if valid, else null
     */
    public UserAuth login(String username, String password) {
        return userAuthDAO.login(username, password);
    }
}



