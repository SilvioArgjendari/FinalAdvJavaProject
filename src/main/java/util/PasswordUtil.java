package util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    public static String hash(String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt());
    }

    public static boolean verify(String plainPassword, String hashedPassword) {
        // Support legacy unhashed passwords during migration
        if (hashedPassword == null) {
            return false;
        }
        if (!hashedPassword.startsWith("$2a$") && !hashedPassword.startsWith("$2b$")) {
            // Legacy plain-text password comparison
            return plainPassword.equals(hashedPassword);
        }
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }
}
