package app.dao;

import app.db.DBConnect;
import app.model.TaiXe;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TaiXeDAO {
    public List<TaiXe> timKiem(String tuKhoa) throws SQLException {
        String sql = "SELECT MaTaiXe, HoTen, BangLai, SoDienThoai, TrangThaiLamViec "
                + "FROM taixe WHERE MaTaiXe LIKE ? OR HoTen LIKE ? OR BangLai LIKE ? "
                + "OR SoDienThoai LIKE ? OR TrangThaiLamViec LIKE ? ORDER BY MaTaiXe";
        List<TaiXe> ds = new ArrayList<>();
        try (Connection c = DBConnect.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            String mau = "%" + tuKhoa + "%";
            for (int i = 1; i <= 5; i++) ps.setString(i, mau);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ds.add(new TaiXe(rs.getString("MaTaiXe"), rs.getString("HoTen"),
                            rs.getString("BangLai"), rs.getString("SoDienThoai"),
                            rs.getString("TrangThaiLamViec")));
                }
            }
        }
        return ds;
    }

    public boolean them(TaiXe taiXe) throws SQLException {
        String sql = "INSERT INTO taixe (MaTaiXe, HoTen, BangLai, SoDienThoai, TrangThaiLamViec) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection c = DBConnect.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ganDuLieu(ps, taiXe);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean sua(TaiXe taiXe) throws SQLException {
        String sql = "UPDATE taixe SET HoTen=?, BangLai=?, SoDienThoai=?, TrangThaiLamViec=? "
                + "WHERE MaTaiXe=?";
        try (Connection c = DBConnect.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, taiXe.getHoTen());
            ps.setString(2, taiXe.getBangLai());
            ps.setString(3, taiXe.getSoDienThoai());
            ps.setString(4, taiXe.getTrangThaiLamViec());
            ps.setString(5, taiXe.getMaTaiXe());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean xoa(String maTaiXe) throws SQLException {
        try (Connection c = DBConnect.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM taixe WHERE MaTaiXe=?")) {
            ps.setString(1, maTaiXe);
            return ps.executeUpdate() > 0;
        }
    }

    private void ganDuLieu(PreparedStatement ps, TaiXe taiXe) throws SQLException {
        ps.setString(1, taiXe.getMaTaiXe());
        ps.setString(2, taiXe.getHoTen());
        ps.setString(3, taiXe.getBangLai());
        ps.setString(4, taiXe.getSoDienThoai());
        ps.setString(5, taiXe.getTrangThaiLamViec());
    }
}
