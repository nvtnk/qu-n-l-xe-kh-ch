package app.ui;
import app.model.BaoDuong;

import java.awt.event.*;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import app.dao.*;
import app.model.Xe;

public class QuanLyBaoDuong extends javax.swing.JFrame {

    private final BaoDuongDAO dao = new BaoDuongDAO();
    private final DefaultTableModel model = new DefaultTableModel(
    new String[]{
        "Mã bảo dưỡng",
        "Mã xe",
        "Lịch bảo dưỡng",
        "Ghi nhận sự cố",
        "Lịch sử sửa chữa",
        "Tình trạng xe"
    }, 0) {

    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }
};
    private boolean dangNap;

    public QuanLyBaoDuong() {
        this("Quản trị viên");
    }

    public QuanLyBaoDuong(String hoTen) {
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
        btnMoi.addActionListener(e -> { xoaForm(); jTextField3.setText(""); napBang(); });
        btnTim.addActionListener(e -> { xoaForm(); napBang(); });
        jTextField3.addActionListener(e -> { xoaForm(); napBang(); });
        napBang();
    } 

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblAccount = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        lblMa = new javax.swing.JLabel();
        lblBien = new javax.swing.JLabel();
        lblLoai = new javax.swing.JLabel();
        txtMa = new javax.swing.JTextField();
        txtBien = new javax.swing.JTextField();
        lblGhe = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();
        txtGhe = new javax.swing.JTextField();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnMoi = new javax.swing.JButton();
        btnTim = new javax.swing.JButton();
        scrollBang = new javax.swing.JScrollPane();
        bang = new javax.swing.JTable();
        tong = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(20, 48, 75));
        lblTitle.setText("Quản lý sửa chữa và Bảo dưỡng");

        lblAccount.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblAccount.setForeground(new java.awt.Color(87, 105, 126));

        btnBack.setBackground(new java.awt.Color(87, 105, 126));
        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("Về trang chính");

        lblMa.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblMa.setText("Mã bảo dưỡng");

        lblBien.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblBien.setText("Mã xe");

        lblLoai.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblLoai.setText("Lịch bảo dưỡng");

        txtMa.setName("txtMaXe"); // NOI18N
        txtMa.addActionListener(this::txtMaActionPerformed);

        txtBien.setName("txtGhiNhanSuCo"); // NOI18N

        lblGhe.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblGhe.setText("Ghi nhận sự cố:");

        lblStatus.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblStatus.setText("Tình trạng xe");

        txtGhe.setName("txtMaBaoDuong"); // NOI18N

        btnThem.setBackground(new java.awt.Color(18, 105, 151));
        btnThem.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnThem.setForeground(new java.awt.Color(255, 255, 255));
        btnThem.setText("Thêm");
        btnThem.setName("btnThem"); // NOI18N

        btnSua.setBackground(new java.awt.Color(18, 105, 151));
        btnSua.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnSua.setForeground(new java.awt.Color(255, 255, 255));
        btnSua.setText("Sửa");
        btnSua.setName("btnSua"); // NOI18N

        btnXoa.setBackground(new java.awt.Color(173, 58, 58));
        btnXoa.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnXoa.setForeground(new java.awt.Color(255, 255, 255));
        btnXoa.setText("Xóa");
        btnXoa.setName("btnXoa"); // NOI18N

        btnMoi.setBackground(new java.awt.Color(87, 105, 126));
        btnMoi.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnMoi.setForeground(new java.awt.Color(255, 255, 255));
        btnMoi.setText("Làm mới");
        btnMoi.setName("btnLamMoi"); // NOI18N

        btnTim.setBackground(new java.awt.Color(18, 105, 151));
        btnTim.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnTim.setForeground(new java.awt.Color(255, 255, 255));
        btnTim.setText("Tìm");
        btnTim.setName("btnTim"); // NOI18N

        bang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã bảo dưỡng", "Mã xe", "Lịch bảo dưỡng", "Ghi nhận sự cố", "Lịch sử sửa chữa", "Tình trạng xe"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollBang.setViewportView(bang);

        tong.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tong.setForeground(new java.awt.Color(87, 105, 126));
        tong.setText(" ");

        jTextField1.setName("txtLichBaoDuong"); // NOI18N

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tốt", "Đang bảo dưỡng", "Cần sửa chữa" }));
        jComboBox1.setName("cboTinhTrangXe"); // NOI18N
        jComboBox1.addActionListener(this::jComboBox1ActionPerformed);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel1.setText("Danh sách bảo dưỡng và sửa chữa");

        jTextField3.setName("txtTim"); // NOI18N

        jTextField2.setName("txtLichSuSuaChu"); // NOI18N

        jLabel2.setText("Lịch sử sửa chữa");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(332, 332, 332)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMa, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(300, 300, 300)
                                .addComponent(lblBien, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(183, 183, 183)
                        .addComponent(lblLoai, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 284, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(btnTim, 112, 112, 112))
                        .addComponent(scrollBang, 914, 914, 914))
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                            .addComponent(lblTitle, 580, 580, 580)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnBack, 148, 148, 148))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(btnThem, 110, 110, 110)
                                    .addGap(95, 95, 95)
                                    .addComponent(btnSua, 110, 110, 110)
                                    .addGap(80, 80, 80)
                                    .addComponent(btnXoa, 110, 110, 110))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lblGhe, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(181, 181, 181)
                                    .addComponent(lblStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtBien, javax.swing.GroupLayout.DEFAULT_SIZE, 247, Short.MAX_VALUE)
                                        .addComponent(txtGhe, javax.swing.GroupLayout.DEFAULT_SIZE, 247, Short.MAX_VALUE))
                                    .addGap(45, 45, 45)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtMa, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(46, 46, 46)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel2)
                                        .addComponent(btnMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(50, 50, 50)
                                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addGap(591, 591, 591)
                .addComponent(lblAccount, 170, 170, 170)
                .addGap(12629, 12629, 12629)
                .addComponent(tong, 700, 700, 700)
                .addContainerGap(6977, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(618, 618, 618)
                .addComponent(tong, 26, 26, 26)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(lblAccount, 32, 32, 32)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblTitle, 38, 38, 38)
                            .addComponent(btnBack, 38, 38, 38))
                        .addGap(108, 108, 108)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMa, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lblBien)
                                .addComponent(lblLoai)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtGhe, 34, 34, 34)
                            .addComponent(txtMa, 34, 34, 34)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(44, 44, 44)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblGhe, 22, 22, 22)
                            .addComponent(lblStatus, 22, 22, 22)
                            .addComponent(jLabel2))
                        .addGap(5, 5, 5)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtBien, 34, 34, 34)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(86, 86, 86)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnThem, 38, 38, 38)
                            .addComponent(btnSua, 38, 38, 38)
                            .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnMoi, 38, 38, 38))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnTim, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(23, 23, 23)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                .addComponent(scrollBang, 270, 270, 270)
                .addGap(24, 24, 24))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtMaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void veTrangChu(String hoTen) {
        new TrangChu(hoTen).setVisible(true);
        dispose();
    }
    private void napBang() {
        try {
            List<BaoDuong> ds = dao.timKiem(jTextField3.getText().trim());
            dangNap = true;
            model.setRowCount(0);
            for (BaoDuong bd : ds) {
            model.addRow(new Object[]{
            bd.getMaBaoDuong(),
            bd.getMaXe(),
            bd.getLichBaoDuong(),
            bd.getGhiNhanSuCo(),
            bd.getLichSuSuaChua(),
            bd.getTinhTrangXe()
                                     });
                                     }
        tong.setText("Tổng số: " + ds.size() + " bản ghi");
        } catch (SQLException e) {
            loi("Không đọc được danh sách xe.\n" + e.getMessage());
        } finally { dangNap = false; }
    }
    private void chonDong() {

    int row = bang.getSelectedRow();

    if (row < 0) return;

    row = bang.convertRowIndexToModel(row);

    // Cột 0: Mã bảo dưỡng
    txtGhe.setText(giaTri(row, 0));

    // Cột 1: Mã xe
    txtMa.setText(giaTri(row, 1));

    // Cột 2: Lịch bảo dưỡng
    jTextField1.setText(giaTri(row, 2));

    // Cột 3: Ghi nhận sự cố
    txtBien.setText(giaTri(row, 3));

    // Cột 4: Lịch sử sửa chữa
    jTextField2.setText(giaTri(row, 4));

    // Cột 5: Tình trạng xe
    jComboBox1.setSelectedItem(giaTri(row, 5));

    // Khóa mã bảo dưỡng khi đang sửa
    txtGhe.setEditable(false);
}
    private String giaTri(int row, int col) {
        Object value = model.getValueAt(row, col);
        return value == null ? "" : value.toString();
    }
    private BaoDuong docForm() {

    String maBD = txtGhe.getText().trim();
    String maXe = txtMa.getText().trim();
    String lichBD = jTextField1.getText().trim();
    String suCo = txtBien.getText().trim();
    String lichSuSua = jTextField2.getText().trim();
    String tinhTrang = String.valueOf(
        jComboBox1.getSelectedItem()
    ).trim();

    if (maBD.isEmpty() || maBD.length() > 10) {
        loi("Mã bảo dưỡng phải có từ 1 đến 10 ký tự.");
        return null;
    }

    if (maXe.isEmpty() || maXe.length() > 10) {
        loi("Mã xe phải có từ 1 đến 10 ký tự.");
        return null;
    }

    return new BaoDuong(
        maBD, maXe, lichBD, suCo, lichSuSua, tinhTrang
    );
}
    private void luu(boolean sua) {

    if (sua && txtGhe.isEditable()) {
        loi("Chọn bản ghi bảo dưỡng cần sửa trong bảng.");
        return;
    }

    if (!sua && !txtGhe.isEditable()) {
        loi("Bấm Làm mới để nhập bản ghi mới.");
        return;
    }

    BaoDuong bd = docForm();

    if (bd == null) return;

    try {
        boolean ok = sua ? dao.sua(bd) : dao.them(bd);

        if (ok) {
            xoaForm();
            napBang();

            JOptionPane.showMessageDialog(
                this,
                sua ? "Đã cập nhật bảo dưỡng."
                    : "Đã thêm bảo dưỡng."
            );

        } else {
            loi("Không có dữ liệu thay đổi.");
        }

    } catch (SQLException e) {
        loi("Lỗi cơ sở dữ liệu.\n" + e.getMessage());
    }
}
    private void xoa() {

    if (txtGhe.isEditable()) {
        loi("Chọn bản ghi bảo dưỡng cần xóa trong bảng.");
        return;
    }

    String ma = txtGhe.getText().trim();

    if (JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc muốn xóa mã bảo dưỡng " + ma + "?",
            "Xác nhận xóa",
            JOptionPane.YES_NO_OPTION
    ) != JOptionPane.YES_OPTION) {
        return;
    }

    try {
        if (dao.xoa(ma)) {
            xoaForm();
            napBang();

            JOptionPane.showMessageDialog(
                this, "Đã xóa bản ghi bảo dưỡng."
            );
        } else {
            loi("Không tìm thấy bản ghi cần xóa.");
        }

    } catch (SQLException e) {
        loi("Lỗi cơ sở dữ liệu.\n" + e.getMessage());
    }
}
    private void xoaForm() {

    bang.clearSelection();

    txtGhe.setEditable(true);

    txtGhe.setText("");
    txtMa.setText("");
    txtBien.setText("");

    jTextField1.setText("");
    jTextField2.setText("");

    jComboBox1.setSelectedIndex(0);

    txtGhe.requestFocusInWindow();
}
private void loi(String s) {
    JOptionPane.showMessageDialog(
        this,
        s,
        "Thông báo",
        JOptionPane.ERROR_MESSAGE
    );
    setSize(980, 680);
setLocationRelativeTo(null);
setResizable(false);
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable bang;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTim;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JLabel lblAccount;
    private javax.swing.JLabel lblBien;
    private javax.swing.JLabel lblGhe;
    private javax.swing.JLabel lblLoai;
    private javax.swing.JLabel lblMa;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JScrollPane scrollBang;
    private javax.swing.JLabel tong;
    private javax.swing.JTextField txtBien;
    private javax.swing.JTextField txtGhe;
    private javax.swing.JTextField txtMa;
    // End of variables declaration//GEN-END:variables
}
