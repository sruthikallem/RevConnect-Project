package serviceimpl;

import dao.ConnectionDAO;

import dao.FollowDAO;
import model.ConnectionRequest;
import repository.ConnectionRepository;
import repository.FollowRepository;
import service.NetworkService;
import java.util.List;

public class NetworkServiceImpl implements NetworkService {

    private final ConnectionDAO connectionDAO = new ConnectionRepository();
    private final FollowDAO followDAO = new FollowRepository();

    @Override
    public boolean sendConnectionRequest(int senderId, int receiverId) {
        return connectionDAO.sendRequest(senderId, receiverId);
    }
    
    

    @Override
    public boolean acceptRequest(int requestId) {
        return connectionDAO.acceptRequest(requestId);
    }

    @Override
    public boolean followUser(int followerId, int followingId) {
        return followDAO.followUser(followerId, followingId);
    }

    @Override
    public List<Integer> getFollowers(int userId) {
        return followDAO.findFollowers(userId);
    }

    @Override
    public List<Integer> getFollowing(int userId) {
        return followDAO.findFollowing(userId);
    }

    @Override
    public List<ConnectionRequest> getPendingRequests(int userId) {
        return connectionDAO.findPendingRequests(userId);
    }
}
