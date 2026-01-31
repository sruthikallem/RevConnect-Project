package util;

import config.DBConfig;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnectionUtil {

    private static Connection connection = null;
    private static boolean printed = false;

    public static Connection getConnection() {

        try {
            if (connection == null || connection.isClosed()) {

                Class.forName("oracle.jdbc.driver.OracleDriver");

                connection = DriverManager.getConnection(
                        DBConfig.DB_URL,
                        DBConfig.DB_USERNAME,
                        DBConfig.DB_PASSWORD
                );

                if (!printed) {
                    System.out.println("DB Connected!");
                    printed = true;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return connection;
    }
}
