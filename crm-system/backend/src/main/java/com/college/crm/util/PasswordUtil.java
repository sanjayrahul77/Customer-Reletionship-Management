package com.college.crm.util;

import org.mindrot.jbcrypt.BCrypt;

public final class PasswordUtil {

    private PasswordUtil() {
    }

    public static String hash(String plainText) {
        return BCrypt.hashpw(plainText, BCrypt.gensalt());
    }

    /** Supports the first SQL seed accounts; all accounts created by the application use BCrypt. */
    public static boolean matches(String plainText, String storedPassword) {
        if (storedPassword == null) {
            return false;
        }
        return storedPassword.startsWith("$2") 
                ? BCrypt.checkpw(plainText, storedPassword) 
                : plainText.equals(storedPassword);
    }
}
