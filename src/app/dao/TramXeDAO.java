package app.dao;

import app.db.DBConnect;
import app.model.TramXe;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TramXeDAO {
    public List<TramXe> timKiem(String tuKhoa) throws SQLException {
        return timKiem(tuKhoa, "Tất cả");
    }

    public List<TramXe> timKiem(String tuKhoa, String vaiTro) throws SQLException {
        StringBuilder sql = new StringBuilder(
                "SELECT MaTram, TenTram, DiaChi, SoDienThoai, LoaiTram FROM tramxe "
                + "WHERE (MaTram LIKE ? OR TenTram LIKE ? OR DiaChi LIKE ? "
                + "OR SoDienThoai LIKE ? OR LoaiTram LIKE ?)");
        String dieuKienVaiTro = taoDieuKienVaiTro(vaiTro);
        if (!dieuKienVaiTro.isEmpty()) {
            sql.append(" AND ").append(dieuKienVaiTro);
        }
        sql.append(" ORDER BY MaTram");

        List<TramXe> ds = new ArrayList<>();
        try (Connection c = DBConnect.getConnection();
             PreparedStatement ps = c.prepareStatement(sql.toString())) {
            String mau = "%" + (tuKhoa == null ? "" : tuKhoa) + "%";
            for (int i = 1; i <= 5; i++) {
                ps.setString(i, mau);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ds.add(new TramXe(
                            rs.getString("MaTram"),
                            rs.getString("TenTram"),
                            rs.getString("DiaChi"),
                            rs.getString("SoDienThoai"),
                            rs.getString("LoaiTram")));
                }
            }
        }
        return ds;
    }

    private String taoDieuKienVaiTro(String vaiTro) {
        if (vaiTro == null || vaiTro.isEmpty() || "Tất cả".equals(vaiTro)) {
            return "";
        }
        if ("Trạm đi".equals(vaiTro)) {
            return "LoaiTram IN ('Xuất phát', 'Đón trả', 'Trạm đi')";
        }
        if ("Trạm đến".equals(vaiTro)) {
            return "LoaiTram IN ('Đón trả', 'Trạm đến')";
        }
        if ("Xuất phát".equals(vaiTro)) {
            return "LoaiTram = 'Xuất phát'";
        }
        if ("Đón trả".equals(vaiTro)) {
            return "LoaiTram = 'Đón trả'";
        }
        return "";
    }

    public boolean them(TramXe tram) throws SQLException {
        String sql = "INSERT INTO tramxe (MaTram, TenTram, DiaChi, SoDienThoai, LoaiTram) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection c = DBConnect.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ganDuLieu(ps, tram);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean sua(TramXe tram) throws SQLException {
        String sql = "UPDATE tramxe SET TenTram=?, DiaChi=?, SoDienThoai=?, LoaiTram=? "
                + "WHERE MaTram=?";
        try (Connection c = DBConnect.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, tram.getTenTram());
            ps.setString(2, tram.getDiaChi());
            ps.setString(3, tram.getSoDienThoai());
            ps.setString(4, tram.getLoaiTram());
            ps.setString(5, tram.getMaTram());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean xoa(String maTram) throws SQLException {
        try (Connection c = DBConnect.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM tramxe WHERE MaTram=?")) {
            ps.setString(1, maTram);
            return ps.executeUpdate() > 0;
        }
    }

    private void ganDuLieu(PreparedStatement ps, TramXe tram) throws SQLException {
        ps.setString(1, tram.getMaTram());
        ps.setString(2, tram.getTenTram());
        ps.setString(3, tram.getDiaChi());
        ps.setString(4, tram.getSoDienThoai());
        ps.setString(5, tram.getLoaiTram());
    }
}
