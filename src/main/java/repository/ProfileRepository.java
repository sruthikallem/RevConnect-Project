package repository;

import dao.ProfileDAO;
import model.Profile;
import util.DBConnectionUtil;

import java.sql.*;

public class ProfileRepository implements ProfileDAO {

    @Override
    public boolean createProfile(Profile profile) {

    	String sql = "INSERT INTO PROFILE " +
    	        "(PROFILE_ID, USER_ID, NAME, BIO, PROFILE_PIC_PATH, LOCATION, " +
    	        "CATEGORY, BUSINESS_ADDRESS, CONTACT_INFO, WEBSITE, BUSINESS_HOURS) " +
    	        "VALUES (PROFILE_SEQ.NEXTVAL, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";


        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, profile.getUserId());
            ps.setString(2, profile.getName());
            ps.setString(3, profile.getBio());
            ps.setString(4, profile.getProfilePicPath());
            ps.setString(5, profile.getLocation());

            ps.setString(6, profile.getCategory());
            ps.setString(7, profile.getBusinessAddress());
            ps.setString(8, profile.getContactInfo());
            ps.setString(9, profile.getWebsite());
            ps.setString(10, profile.getBusinessHours());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
