package app.ui;

import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.List;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import app.dao.*;
import app.model.Xe;

public class QuanLyXe extends javax.swing.JFrame {

    private final XeDAO dao = new XeDAO();
    private final DefaultTableModel model = new DefaultTableModel(new String[]{
            "Mã xe", "Biển số", "Loại xe", "Số ghế", "Tình trạng"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
        @Override public Class<?> getColumnClass(int c) { return c == 3 ? Integer.class : String.class; }
    };
    private boolean dangNap;

    public QuanLyXe() {
        this("Quản trị viên");
    }

    public QuanLyXe(String hoTen) {
        initComponents();
        setTitle("Quản lý xe khách");
        setLocationRelativeTo(null);
        lblAccount.setText(hoTen);
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { veTrangChu(hoTen); }
        });
        btnBack.addActionListener(e -> veTrangChu(hoTen));
        bang.setModel(model);
        bang.setRowHeight(32);
        bang.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        bang.setAutoCreateRowSorter(true);
        bang.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && !dangNap) chonDong();
        });
        btnThem.addActionListener(e -> luu(false));
        btnSua.addActionListener(e -> luu(true));
        btnXoa.addActionListener(e -> xoa());
        btnMoi.addActionListener(e -> { xoaForm(); txtTim.setText(""); napBang(); });
        btnTim.addActionListener(e -> { xoaForm(); napBang(); });
        txtTim.addActionListener(e -> { xoaForm(); napBang(); });
        napBang();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblAccount = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        lblInfo = new javax.swing.JLabel();
        lblMa = new javax.swing.JLabel();
        lblBien = new javax.swing.JLabel();
        lblLoai = new javax.swing.JLabel();
        txtMa = new javax.swing.JTextField();
        txtBien = new javax.swing.JTextField();
        cboLoai = new javax.swing.JComboBox();
        lblGhe = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();
        txtGhe = new javax.swing.JTextField();
        cboTrangThai = new javax.swing.JComboBox();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnMoi = new javax.swing.JButton();
        lblList = new javax.swing.JLabel();
        txtTim = new javax.swing.JTextField();
        btnTim = new javax.swing.JButton();
        scrollBang = new javax.swing.JScrollPane();
        bang = new javax.swing.JTable();
        tong = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(20, 48, 75));
        lblTitle.setText("Quản lý xe");

        lblAccount.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblAccount.setForeground(new java.awt.Color(87, 105, 126));

        btnBack.setBackground(new java.awt.Color(87, 105, 126));
        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("Về trang chính");

        lblInfo.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        lblInfo.setForeground(new java.awt.Color(20, 48, 75));
        lblInfo.setText("Thông tin xe");

        lblMa.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblMa.setText("Mã xe");

        lblBien.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblBien.setText("Biển số");

        lblLoai.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblLoai.setText("Loại xe");

        txtMa.addActionListener(this::txtMaActionPerformed);

        cboLoai.setEditable(true);
        cboLoai.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Xe giường nằm", "Xe ghế ngồi", "Xe limousine" }));

        lblGhe.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblGhe.setText("Số ghế");

        lblStatus.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblStatus.setText("Tình trạng xe");

        cboTrangThai.setEditable(true);
        cboTrangThai.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Đang hoạt động", "Đang bảo dưỡng", "Ngừng hoạt động" }));

        btnThem.setBackground(new java.awt.Color(18, 105, 151));
        btnThem.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnThem.setForeground(new java.awt.Color(255, 255, 255));
        btnThem.setText("Thêm");

        btnSua.setBackground(new java.awt.Color(18, 105, 151));
        btnSua.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnSua.setForeground(new java.awt.Color(255, 255, 255));
        btnSua.setText("Sửa");

        btnXoa.setBackground(new java.awt.Color(173, 58, 58));
        btnXoa.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnXoa.setForeground(new java.awt.Color(255, 255, 255));
        btnXoa.setText("Xóa");

        btnMoi.setBackground(new java.awt.Color(87, 105, 126));
        btnMoi.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnMoi.setForeground(new java.awt.Color(255, 255, 255));
        btnMoi.setText("Làm mới");

        lblList.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        lblList.setForeground(new java.awt.Color(20, 48, 75));
        lblList.setText("Danh sách xe");

        btnTim.setBackground(new java.awt.Color(18, 105, 151));
        btnTim.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnTim.setForeground(new java.awt.Color(255, 255, 255));
        btnTim.setText("Tìm");

        scrollBang.setViewportView(bang);

        tong.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tong.setForeground(new java.awt.Color(87, 105, 126));
        tong.setText(" ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lblTitle, 580, 580, 580))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(610, 610, 610)
                        .addComponent(lblAccount, 170, 170, 170))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(790, 790, 790)
                        .addComponent(btnBack, 148, 148, 148))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lblInfo, 400, 400, 400))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lblMa, 280, 280, 280))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(334, 334, 334)
                        .addComponent(lblBien, 280, 280, 280))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(644, 644, 644)
                        .addComponent(lblLoai, 294, 294, 294))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(txtMa, 280, 280, 280))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(334, 334, 334)
                        .addComponent(txtBien, 280, 280, 280))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(644, 644, 644)
                        .addComponent(cboLoai, 294, 294, 294))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lblGhe, 280, 280, 280))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(334, 334, 334)
                        .addComponent(lblStatus, 280, 280, 280))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(txtGhe, 280, 280, 280))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(334, 334, 334)
                        .addComponent(cboTrangThai, 280, 280, 280))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(btnThem, 110, 110, 110))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(144, 144, 144)
                        .addComponent(btnSua, 110, 110, 110))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(264, 264, 264)
                        .addComponent(btnXoa, 110, 110, 110))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(384, 384, 384)
                        .addComponent(btnMoi, 130, 130, 130))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lblList, 400, 400, 400))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(586, 586, 586)
                        .addComponent(txtTim, 230, 230, 230))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(826, 826, 826)
                        .addComponent(btnTim, 112, 112, 112))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(scrollBang, 914, 914, 914))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(tong, 700, 700, 700)))
                .addContainerGap(31, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblTitle, 38, 38, 38))
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblAccount, 32, 32, 32))
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(btnBack, 38, 38, 38))
            .addGroup(layout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addComponent(lblInfo, 28, 28, 28))
            .addGroup(layout.createSequentialGroup()
                .addGap(98, 98, 98)
                .addComponent(lblMa, 22, 22, 22))
            .addGroup(layout.createSequentialGroup()
                .addGap(98, 98, 98)
                .addComponent(lblBien, 22, 22, 22))
            .addGroup(layout.createSequentialGroup()
                .addGap(98, 98, 98)
                .addComponent(lblLoai, 22, 22, 22))
            .addGroup(layout.createSequentialGroup()
                .addGap(122, 122, 122)
                .addComponent(txtMa, 34, 34, 34))
            .addGroup(layout.createSequentialGroup()
                .addGap(122, 122, 122)
                .addComponent(txtBien, 34, 34, 34))
            .addGroup(layout.createSequentialGroup()
                .addGap(122, 122, 122)
                .addComponent(cboLoai, 34, 34, 34))
            .addGroup(layout.createSequentialGroup()
                .addGap(166, 166, 166)
                .addComponent(lblGhe, 22, 22, 22))
            .addGroup(layout.createSequentialGroup()
                .addGap(166, 166, 166)
                .addComponent(lblStatus, 22, 22, 22))
            .addGroup(layout.createSequentialGroup()
                .addGap(190, 190, 190)
                .addComponent(txtGhe, 34, 34, 34))
            .addGroup(layout.createSequentialGroup()
                .addGap(190, 190, 190)
                .addComponent(cboTrangThai, 34, 34, 34))
            .addGroup(layout.createSequentialGroup()
                .addGap(238, 238, 238)
                .addComponent(btnThem, 38, 38, 38))
            .addGroup(layout.createSequentialGroup()
                .addGap(238, 238, 238)
                .addComponent(btnSua, 38, 38, 38))
            .addGroup(layout.createSequentialGroup()
                .addGap(238, 238, 238)
                .addComponent(btnXoa, 38, 38, 38))
            .addGroup(layout.createSequentialGroup()
                .addGap(238, 238, 238)
                .addComponent(btnMoi, 38, 38, 38))
            .addGroup(layout.createSequentialGroup()
                .addGap(292, 292, 292)
                .addComponent(lblList, 30, 30, 30))
            .addGroup(layout.createSequentialGroup()
                .addGap(292, 292, 292)
                .addComponent(txtTim, 34, 34, 34))
            .addGroup(layout.createSequentialGroup()
                .addGap(292, 292, 292)
                .addComponent(btnTim, 34, 34, 34))
            .addGroup(layout.createSequentialGroup()
                .addGap(338, 338, 338)
                .addComponent(scrollBang, 270, 270, 270))
            .addGroup(layout.createSequentialGroup()
                .addGap(618, 618, 618)
                .addComponent(tong, 26, 26, 26))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtMaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaActionPerformed

    private void veTrangChu(String hoTen) {
        new TrangChu(hoTen).setVisible(true);
        dispose();
    }
    private void napBang() {
        try {
            List<Xe> ds = dao.timKiem(txtTim.getText().trim());
            dangNap = true;
            model.setRowCount(0);
            for (Xe x : ds) model.addRow(new Object[]{x.getMaXe(), x.getBienSo(),
                    x.getLoaiXe(), x.getSoGhe(), x.getTinhTrangXe()});
            tong.setText("Tổng số: " + ds.size() + " xe");
        } catch (SQLException e) {
            loi("Không đọc được danh sách xe.\n" + e.getMessage());
        } finally { dangNap = false; }
    }
    private void chonDong() {
        int row = bang.getSelectedRow();
        if (row < 0) return;
        row = bang.convertRowIndexToModel(row);
        txtMa.setText(giaTri(row, 0));
        txtMa.setEditable(false);
        txtBien.setText(giaTri(row, 1));
        cboLoai.setSelectedItem(giaTri(row, 2));
        txtGhe.setText(giaTri(row, 3));
        cboTrangThai.setSelectedItem(giaTri(row, 4));
    }
    private String giaTri(int row, int col) {
        Object value = model.getValueAt(row, col);
        return value == null ? "" : value.toString();
    }
    private Xe docForm() {
        String ma = txtMa.getText().trim(), bien = txtBien.getText().trim();
        String loai = String.valueOf(cboLoai.getSelectedItem()).trim();
        String trangThai = String.valueOf(cboTrangThai.getSelectedItem()).trim();
        if (ma.isEmpty() || ma.length() > 10) { loi("Mã xe phải có từ 1 đến 10 ký tự."); return null; }
        if (bien.isEmpty() || bien.length() > 20) { loi("Biển số phải có từ 1 đến 20 ký tự."); return null; }
        if (loai.isEmpty() || loai.length() > 100 || trangThai.isEmpty() || trangThai.length() > 50) {
            loi("Kiểm tra loại xe và tình trạng xe."); return null;
        }
        try {
            int ghe = Integer.parseInt(txtGhe.getText().trim());
            if (ghe <= 0) throw new NumberFormatException();
            return new Xe(ma, bien, loai, ghe, trangThai);
        } catch (NumberFormatException e) {
            loi("Số ghế phải là số nguyên dương."); return null;
        }
    }
    private void luu(boolean sua) {
        if (sua && txtMa.isEditable()) { loi("Chọn xe cần sửa trong bảng."); return; }
        if (!sua && !txtMa.isEditable()) { loi("Bấm Làm mới để nhập xe mới."); return; }
        Xe xe = docForm();
        if (xe == null) return;
        try {
            boolean ok = sua ? dao.sua(xe) : dao.them(xe);
            if (ok) {
                xoaForm();
                napBang();
                JOptionPane.showMessageDialog(this, sua ? "Đã cập nhật xe." : "Đã thêm xe.");
            } else loi("Không có dữ liệu thay đổi hoặc xe không còn tồn tại.");
        } catch (SQLException e) {
            loi(e.getErrorCode() == 1062 ? "Mã xe đã tồn tại." : "Lỗi cơ sở dữ liệu.\n" + e.getMessage());
        }
    }
    private void xoa() {
        if (txtMa.isEditable()) { loi("Chọn xe cần xóa trong bảng."); return; }
        String ma = txtMa.getText().trim();
        if (JOptionPane.showConfirmDialog(this, "Xóa xe " + ma + "?", "Xác nhận",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        try {
            if (dao.xoa(ma)) {
                xoaForm();
                napBang();
                JOptionPane.showMessageDialog(this, "Đã xóa xe.");
            } else loi("Xe không còn tồn tại.");
        } catch (SQLException e) {
            loi(e.getErrorCode() == 1451 ? "Không thể xóa vì xe đã có chuyến hoặc lịch bảo dưỡng."
                    : "Lỗi cơ sở dữ liệu.\n" + e.getMessage());
        }
    }
    private void xoaForm() {
        bang.clearSelection();
        txtMa.setEditable(true);
        txtMa.setText(""); txtBien.setText(""); txtGhe.setText("");
        cboLoai.setSelectedIndex(0); cboTrangThai.setSelectedIndex(0);
        txtMa.requestFocusInWindow();
    }
    private void loi(String s) {
        JOptionPane.showMessageDialog(this, s, "Thông báo", JOptionPane.ERROR_MESSAGE);
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable bang;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTim;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox cboLoai;
    private javax.swing.JComboBox cboTrangThai;
    private javax.swing.JLabel lblAccount;
    private javax.swing.JLabel lblBien;
    private javax.swing.JLabel lblGhe;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblList;
    private javax.swing.JLabel lblLoai;
    private javax.swing.JLabel lblMa;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JScrollPane scrollBang;
    private javax.swing.JLabel tong;
    private javax.swing.JTextField txtBien;
    private javax.swing.JTextField txtGhe;
    private javax.swing.JTextField txtMa;
    private javax.swing.JTextField txtTim;
    // End of variables declaration//GEN-END:variables
}
