package ui;

import model.Profile;
import model.User;
import service.UserService;
import serviceimpl.UserServiceImpl;
import util.UserValidator;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Scanner;

public class RegistrationUI {

    private static final Logger logger = LogManager.getLogger(RegistrationUI.class);

    private final Scanner scanner = new Scanner(System.in);
    private final UserService userService = new UserServiceImpl();

    public void start() {

        System.out.println("\n===== REGISTER =====");

        User user = new User();
        Profile profile = new Profile();

        /* ================= EMAIL ================= */
        String email;
        while (true) {
            System.out.print("Email: ");
            email = scanner.nextLine().trim();

            if (UserValidator.isValidEmail(email)) {
                user.setEmail(email);
                break;
            } else {
                System.out.println(" Invalid email format! Example: abc@gmail.com");
            }
        }

        /* ================= USERNAME ================= */
        String username;
        while (true) {
            System.out.print("Username: ");
            username = scanner.nextLine().trim();

            if (username.length() >= 3) {
                user.setUsername(username);
                break;
            } else {
                System.out.println(" Username must be at least 3 characters long.");
            }
        }

        /* ================= PASSWORD ================= */
        String password;
        while (true) {
            System.out.print("Password: ");
            password = scanner.nextLine();

            if (UserValidator.isValidPassword(password)) {
                user.setPassword(password);
                break;
            } else {
                System.out.println(
                    " Password must contain:\n" +
                    "- At least 8 characters\n" +
                    "- One letter\n" +
                    "- One number\n" +
                    "- One special character (@$!%*#?&)"
                );
            }
        }

        /* ================= ACCOUNT TYPE ================= */
        System.out.println("\nSelect Account Type:");
        System.out.println("1. Personal User");
        System.out.println("2. Content Creator");
        System.out.println("3. Business Account");
        System.out.print("Enter choice: ");

        int choice = Integer.parseInt(scanner.nextLine());

        if (choice == 2) {
            user.setUserType("CREATOR");
        } else if (choice == 3) {
            user.setUserType("BUSINESS");
        } else {
            user.setUserType("PERSONAL");
        }

        user.setPrivate(false);

        /* ================= PROFILE ================= */
        System.out.println("\n--- Create Profile ---");

        System.out.print("Name: ");
        profile.setName(scanner.nextLine());

        System.out.print("Bio: ");
        profile.setBio(scanner.nextLine());

        /* ================= PROFILE PIC ================= */
        String picPath;
        while (true) {
            System.out.print("Profile Pic Path (.jpg only): ");
            picPath = scanner.nextLine().trim();

            if (UserValidator.isValidJpgPath(picPath)) {
                profile.setProfilePicPath(picPath);
                break;
            } else {
                System.out.println("❌ Invalid format! Only .jpg files are allowed.");
            }
        }

        /* ================= LOCATION ================= */
        String location;
        while (true) {
            System.out.print("Location: ");
            location = scanner.nextLine().trim();

            if (!location.isEmpty()) {
                profile.setLocation(location);
                break;
            } else {
                System.out.println("❌ Location cannot be empty.");
            }
        }

        /* ================= CREATOR / BUSINESS EXTRA ================= */
        if (user.getUserType().equals("CREATOR") || user.getUserType().equals("BUSINESS")) {

            System.out.print("Category / Industry: ");
            profile.setCategory(scanner.nextLine());

            String phone;
            while (true) {
                System.out.print("Contact Info (10-digit phone number): ");
                phone = scanner.nextLine().trim();

                if (UserValidator.isValidPhone(phone)) {
                    profile.setContactInfo(phone);
                    break;
                } else {
                    System.out.println("❌ Invalid phone number! Must be exactly 10 digits.");
                }
            }

            if (user.getUserType().equals("BUSINESS")) {
                System.out.print("Business Address: ");
                profile.setBusinessAddress(scanner.nextLine());

                System.out.print("Business Hours: ");
                profile.setBusinessHours(scanner.nextLine());
            }
        }

        /* ================= SAVE ================= */
        boolean success = userService.register(user, profile);

        if (success) {
            logger.info("Registration successful for email: {} (type: {})",
                    user.getEmail(), user.getUserType());
            System.out.println("✅ Registration successful! Please login.");
        } else {
            logger.error("Registration failed for email: {} (type: {})",
                    user.getEmail(), user.getUserType());
            System.out.println("❌ Registration failed!");
        }
    }
}
