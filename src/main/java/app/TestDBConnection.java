package app;



import util.DBConnectionUtil;

import java.sql.Connection;

public class TestDBConnection {

    public static void main(String[] args) {

        Connection conn = DBConnectionUtil.getConnection();

        if (conn != null) {
            System.out.println("Connection successful!");
        } else {
            System.out.println("Connection failed!");
        }
    }
}


