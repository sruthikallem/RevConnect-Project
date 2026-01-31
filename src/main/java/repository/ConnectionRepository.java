package repository;

import dao.ConnectionDAO;
import model.ConnectionRequest;
import util.DBConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConnectionRepository implements ConnectionDAO {

    @Override
    public boolean sendRequest(int senderId, int receiverId) {

        String sql = "INSERT INTO CONNECTION_REQUESTS " +
                     "(REQUEST_ID, SENDER_ID, RECEIVER_ID, STATUS) " +
                     "VALUES (CONNECTION_REQ_SEQ.NEXTVAL, ?, ?, 'PENDING')";

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, senderId);
            ps.setInt(2, receiverId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean acceptRequest(int requestId) {

        String sql = "UPDATE connection_requests SET status='ACCEPTED' WHERE request_id=?";

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, requestId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<ConnectionRequest> findPendingRequests(int userId) {

        // JOIN USERS TABLE TO FETCH USERNAME
        String sql = "SELECT cr.request_id, cr.sender_id, cr.receiver_id, cr.status, u.username " +
                     "FROM connection_requests cr " +
                     "JOIN users u ON cr.sender_id = u.user_id " +
                     "WHERE cr.receiver_id=? AND cr.status='PENDING'";

        List<ConnectionRequest> list = new ArrayList<>();

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ConnectionRequest cr = new ConnectionRequest();

                cr.setRequestId(rs.getInt("request_id"));
                cr.setSenderId(rs.getInt("sender_id"));
                cr.setReceiverId(rs.getInt("receiver_id"));
                cr.setStatus(rs.getString("status"));

                // NEW LINE
                cr.setSenderUsername(rs.getString("username"));

                list.add(cr);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
