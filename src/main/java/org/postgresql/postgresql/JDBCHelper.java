package org.postgresql.postgresql;
import org.postgresql.postgresql.*;
import java.sql.*;

public class JDBCHelper {
    static {
        try {
            Class.forName(JDBCConstants.DRIVER_NAME);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            JDBCConstants.URL,
            JDBCConstants.USERNAME,
            JDBCConstants.PASSWORD
        );
    }
}
