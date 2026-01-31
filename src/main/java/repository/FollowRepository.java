package repository;


import dao.FollowDAO;
import util.DBConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FollowRepository implements FollowDAO {

    @Override
    public boolean followUser(int followerId, int followingId) {

        String sql = "INSERT INTO FOLLOWS\r\n"
        		+ "(FOLLOW_ID, FOLLOWER_ID, FOLLOWING_ID)\r\n"
        		+ "VALUES (FOLLOW_SEQ.NEXTVAL, ?, ?)";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, followerId);
            ps.setInt(2, followingId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    @Override
    public List<Integer> findFollowers(int userId) {

        String sql = "SELECT follower_id FROM follows WHERE following_id = ?";
        List<Integer> list = new ArrayList<>();

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(rs.getInt("follower_id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<Integer> findFollowing(int userId) {

        String sql = "SELECT following_id FROM follows WHERE follower_id = ?";
        List<Integer> list = new ArrayList<>();

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(rs.getInt("following_id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
