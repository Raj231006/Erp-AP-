package edu.univ.erp.auth;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordHasher {

    public static String hash(String plainText) {
        return BCrypt.hashpw(plainText, BCrypt.gensalt());
    }

    public static boolean verify(String plainText, String hashed) {
        return BCrypt.checkpw(plainText, hashed);
    }
}

