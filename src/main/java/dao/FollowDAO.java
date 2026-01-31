package dao;


import java.util.List;

public interface FollowDAO {

    boolean followUser(int followerId, int followingId);


    List<Integer> findFollowers(int userId);   // who follows me

    List<Integer> findFollowing(int userId);   // whom I follow
}
