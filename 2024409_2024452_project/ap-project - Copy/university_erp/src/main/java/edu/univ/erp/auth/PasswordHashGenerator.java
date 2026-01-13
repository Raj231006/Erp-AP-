package edu.univ.erp.auth;

public class PasswordHashGenerator {
    public static void main(String[] args) {

        String[] passwords = {
            "admin123",
            "student123",
            "instructor123"
        };

        for (String plainPassword : passwords) {
            String hash = PasswordHasher.hash(plainPassword);
            System.out.println("Password: " + plainPassword);
            System.out.println("Generated hash: " + hash);
            System.out.println("------------------------------------");
        }
    }
}

