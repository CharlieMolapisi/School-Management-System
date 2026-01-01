package com.example.awdassignment5.util;
import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    public static String hashPassword(String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt(10));
    }

    public static boolean checkPassword(String plainPassword, String hashed) {
        if (plainPassword == null || hashed == null) {
            return false;
        }
        return BCrypt.checkpw(plainPassword, hashed);
    }
}
