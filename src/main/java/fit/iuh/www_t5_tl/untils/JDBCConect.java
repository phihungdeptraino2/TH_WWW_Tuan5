package fit.iuh.www_t5_tl.untils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCConect {
    public static Connection getConnection() {
        Connection con = null;

        try {

            String url = "jdbc:mariadb://localhost:3306/quanlydienthoai";
            String user = "root";
            String password = "root";
            Class.forName("org.mariadb.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);

        }
        System.out.println("Connection Established");
        return con;

    }
}
