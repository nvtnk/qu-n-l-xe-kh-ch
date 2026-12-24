package app.dao;

import app.db.DBConnect;
import app.model.Xe;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class XeDAO {
    public List<Xe> timKiem(String tuKhoa) throws SQLException {
        String sql = "SELECT MaXe, BienSo, LoaiXe, SoGhe, TinhTrangXe FROM xe "
                + "WHERE MaXe LIKE ? OR BienSo LIKE ? OR LoaiXe LIKE ? OR TinhTrangXe LIKE ? ORDER BY MaXe";
        List<Xe> ds = new ArrayList<>();
        try (Connection c = DBConnect.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 1; i <= 4; i++) ps.setString(i, "%" + tuKhoa + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ds.add(new Xe(rs.getString("MaXe"), rs.getString("BienSo"),
                        rs.getString("LoaiXe"), rs.getInt("SoGhe"), rs.getString("TinhTrangXe")));
            }
        }
        return ds;
    }
    public boolean them(Xe xe) throws SQLException {
        String sql = "INSERT INTO xe (MaXe, BienSo, LoaiXe, SoGhe, TinhTrangXe) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = DBConnect.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, xe.getMaXe());
            ps.setString(2, xe.getBienSo());
            ps.setString(3, xe.getLoaiXe());
            ps.setInt(4, xe.getSoGhe());
            ps.setString(5, xe.getTinhTrangXe());
            return ps.executeUpdate() > 0;
        }
    }
    public boolean sua(Xe xe) throws SQLException {
        String sql = "UPDATE xe SET BienSo=?, LoaiXe=?, SoGhe=?, TinhTrangXe=? WHERE MaXe=?";
        try (Connection c = DBConnect.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, xe.getBienSo());
            ps.setString(2, xe.getLoaiXe());
            ps.setInt(3, xe.getSoGhe());
            ps.setString(4, xe.getTinhTrangXe());
            ps.setString(5, xe.getMaXe());
            return ps.executeUpdate() > 0;
        }
    }
    public boolean xoa(String maXe) throws SQLException {
        try (Connection c = DBConnect.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM xe WHERE MaXe=?")) {
            ps.setString(1, maXe);
            return ps.executeUpdate() > 0;
        }
    }
}
