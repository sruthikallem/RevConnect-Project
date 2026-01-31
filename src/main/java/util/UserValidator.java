package util;

import java.util.regex.Pattern;

public class UserValidator {

    // Email: abc123@gmail.com
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.com$");

    // Password: min 8 chars, 1 letter, 1 digit, 1 special char
    private static final Pattern PASSWORD_PATTERN =
            Pattern.compile("^(?=.*[A-Za-z])(?=.*\\d)(?=.*[@$!%*#?&]).{8,}$");

    // Phone: exactly 10 digits
    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^[0-9]{10}$");

    // JPG validation
    public static boolean isValidJpgPath(String path) {
        if (path == null || path.isBlank()) return false;
        path = path.toLowerCase();
        return path.endsWith(".jpg");
    }

    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean isValidPassword(String password) {
        return password != null && PASSWORD_PATTERN.matcher(password).matches();
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone).matches();
    }
}
