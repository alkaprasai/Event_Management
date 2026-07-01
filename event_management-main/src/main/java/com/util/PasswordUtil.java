package com.util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    public static String hashPassword(String plainPassword) {
        if (plainPassword == null || plainPassword.isBlank()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }

        return BCrypt.hashpw(plainPassword, BCrypt.gensalt(12));
    }

    public static boolean checkPassword(String plainPassword, String hashedPassword) {
        if (plainPassword == null || hashedPassword == null) {
            return false;
        }

        if (!hashedPassword.startsWith("$2a$")
                && !hashedPassword.startsWith("$2b$")
                && !hashedPassword.startsWith("$2y$")) {
            return false;
        }

        return BCrypt.checkpw(plainPassword, hashedPassword);
    }
}