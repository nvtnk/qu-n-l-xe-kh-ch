package app.dao;

import app.db.DBConnect;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.*;
import java.util.HexFormat;

public class TaiKhoanDAO {
    public String dangNhap(String tenDN, char[] matKhau) throws SQLException {
        String sql = "SELECT salt, mat_khau, ho_ten FROM taikhoan WHERE ten_dn=?";
        try (Connection c = DBConnect.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, tenDN);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                String hash = sha256(rs.getString("salt") + new String(matKhau));
                return MessageDigest.isEqual(hash.getBytes(StandardCharsets.US_ASCII),
                        rs.getString("mat_khau").getBytes(StandardCharsets.US_ASCII))
                        ? rs.getString("ho_ten") : null;
            }
        }
    }
    private String sha256(String value) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256")
                    .digest(value.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
