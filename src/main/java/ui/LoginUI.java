package ui;

import model.User;
import service.UserService;
import serviceimpl.UserServiceImpl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Scanner;

public class LoginUI {

    private static final Logger logger = LogManager.getLogger(LoginUI.class);

    private final Scanner scanner = new Scanner(System.in);
    private final UserService userService = new UserServiceImpl();

    public void start() {

        while (true) {
            System.out.println("\n===== REVCONNECT LOGIN =====");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    login();
                    break;

                case 2:
                    new RegistrationUI().start();
                    break;

                case 0:
                    logger.info("Application exited by user from Login menu");
                    System.out.println("Goodbye!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void login() {
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();

        User user = userService.login(email, password);

        if (user != null) {
            logger.info("Login successful for user: {}", user.getUsername());
            System.out.println("Login successful! Welcome " + user.getUsername());
            new UserMenuUI(user).start();
        } else {
            logger.warn("Login failed for email: {}", email);
            System.out.println("Invalid credentials!");
        }
    }

}
