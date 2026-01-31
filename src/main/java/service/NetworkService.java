package service;


import model.ConnectionRequest;
import java.util.List;

public interface NetworkService {

    boolean sendConnectionRequest(int senderId, int receiverId);

    boolean acceptRequest(int requestId);

    boolean followUser(int followerId, int followingId);

    List<Integer> getFollowers(int userId);

    List<Integer> getFollowing(int userId);

    List<ConnectionRequest> getPendingRequests(int userId);
    
}
