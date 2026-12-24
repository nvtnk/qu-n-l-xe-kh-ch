package app.demo;

import app.db.DBConnect;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class KiemTraKetNoi {
    public static void main(String[] args) throws Exception {
        try (Connection c = DBConnect.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT COUNT(*) FROM xe")) {
            rs.next();
            System.out.println("Kết nối thành công. Số xe: " + rs.getInt(1));
        }
    }
}
