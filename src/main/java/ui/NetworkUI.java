package ui;

import model.ConnectionRequest;

import model.User;
import service.NetworkService;
import serviceimpl.NetworkServiceImpl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.Scanner;

public class NetworkUI {

    private static final Logger logger = LogManager.getLogger(NetworkUI.class);

    private final Scanner scanner = new Scanner(System.in);
    private final NetworkService networkService = new NetworkServiceImpl();
    private final User user;

    public NetworkUI(User user) {
        this.user = user;
    }

    public void start() {

        while (true) {
            System.out.println("\n===== NETWORK MENU =====");
            System.out.println("1. Send Connection Request");
            System.out.println("2. View Pending Requests");
            System.out.println("3. Follow User");
            System.out.println("0. Back");
            System.out.print("Choose option: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    sendRequest();
                    break;

                case 2:
                    viewPendingRequests();
                    break;

                case 3:
                    followUser();
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    private void sendRequest() {
        System.out.print("Enter user ID to connect with: ");
        int receiverId = Integer.parseInt(scanner.nextLine());

        boolean success = networkService.sendConnectionRequest(user.getUserId(), receiverId);

        if (success) {
            logger.info("Connection request sent from userId={} to userId={}",
                    user.getUserId(), receiverId);
            System.out.println("Request sent!");
        } else {
            logger.error("Failed to send connection request from userId={} to userId={}",
                    user.getUserId(), receiverId);
            System.out.println("Failed to send request.");
        }
    }

    private void viewPendingRequests() {

        System.out.println("\n===== PENDING REQUESTS =====");

        List<ConnectionRequest> requests =
                networkService.getPendingRequests(user.getUserId());

        // 1. If no requests
        if (requests == null || requests.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }

        // 2. Display Requests
        for (ConnectionRequest r : requests) {
            System.out.println("----------------------------");
            System.out.println("Request ID: " + r.getRequestId() +
                    " from User: " + r.getSenderId() +
                    " (" + r.getSenderUsername() + ")");

        }
        System.out.println("----------------------------");

        // 3. Ask Input
        System.out.print("Enter request ID to accept (or 0 to skip): ");
        String input = scanner.nextLine();

        if (input.isBlank()) return;

        int id = Integer.parseInt(input);

        if (id == 0) return;

        boolean success = networkService.acceptRequest(id);

        if (success) {
            logger.info("Connection request accepted. requestId={}, userId={}",
                    id, user.getUserId());
            System.out.println("Request accepted!");
        } else {
            logger.error("Failed to accept connection request. requestId={}, userId={}",
                    id, user.getUserId());
            System.out.println("Invalid request ID.");
        }
    }

    private void followUser() {
        System.out.print("Enter user ID to follow: ");
        int followingId = Integer.parseInt(scanner.nextLine());

        boolean success = networkService.followUser(user.getUserId(), followingId);

        if (success) {
            logger.info("UserId={} followed userId={}", user.getUserId(), followingId);
            System.out.println("Followed successfully!");
        } else {
            logger.error("Failed to follow. userId={} targetUserId={}",
                    user.getUserId(), followingId);
            System.out.println("Failed to follow.");
        }
    }
}
