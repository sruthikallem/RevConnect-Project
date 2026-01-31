package ui;

import model.User;
import java.util.Scanner;

public class UserMenuUI {

    private final Scanner scanner = new Scanner(System.in);
    private final User loggedInUser;

    public UserMenuUI(User user) {
        this.loggedInUser = user;
    }

    public void start() {

        PostUI postUI = new PostUI(loggedInUser);
        NetworkUI networkUI = new NetworkUI(loggedInUser);

        while (true) {
            System.out.println("===== USER MENU =====");
            System.out.println("1. Create Post");
            System.out.println("2. View My Posts");
            System.out.println("3. View Feed");
            System.out.println("4. Like a Post");
            System.out.println("5. Comment on a Post");
            System.out.println("6. Share a Post");
            System.out.println("7. Network Options");
            System.out.println("0. Logout");

            System.out.print("Choose option: ");

            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Please enter a valid option.");
                continue;
            }

            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
                continue;
            }

            switch (choice) {
                case 1:
                    postUI.createPost();
                    break;

                case 2:
                    postUI.viewMyPosts();
                    break;

                case 3:
                    postUI.viewFeed();
                    break;

                case 4:
                    postUI.likePost();
                    break;

                case 5:
                    postUI.commentOnPost();
                    break;

                case 6:
                    postUI.sharePost();
                    break;

                case 7:
                    networkUI.start();
                    break;

                case 0:
                    System.out.println("Logging out...");
                    return;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}
