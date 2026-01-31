package repository;


import dao.ShareDAO;
import util.DBConnectionUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ShareRepository implements ShareDAO {

    @Override
    public boolean addShare(int postId, int userId) {

        String sql = "INSERT INTO shares(share_id,post_id, user_id)"+" VALUES (share_seq.nextval,?, ?)";

        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, postId);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
