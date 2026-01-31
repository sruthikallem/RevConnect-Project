package dao;

import model.ConnectionRequest;

import java.util.List;

public interface ConnectionDAO {

    boolean sendRequest(int senderId, int receiverId);

    boolean acceptRequest(int requestId);


    List<ConnectionRequest> findPendingRequests(int userId);
}
