package app.ui;

import app.dao.TaiXeDAO;
import app.model.TaiXe;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class QuanLyTaiXe extends JFrame {
    private final String hoTenTaiKhoan;
    private final TaiXeDAO dao = new TaiXeDAO();
    private final DefaultTableModel model = new DefaultTableModel(new String[]{
        "Mã tài xế", "Họ tên", "Bằng lái", "Số điện thoại", "Trạng thái làm việc"
    }, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private boolean dangNap;

    public QuanLyTaiXe() {
        this("Quản trị viên");
    }

    public QuanLyTaiXe(String hoTen) {
        this.hoTenTaiKhoan = hoTen;
        initComponents();
        setTitle("Quản lý tài xế");
        setLocationRelativeTo(null);
        lblAccount.setText(hoTen);
        bang.setModel(model);
        bang.setRowHeight(32);
        bang.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        bang.setAutoCreateRowSorter(true);
        bang.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && !dangNap) chonDong();
        });
        btnBack.addActionListener(e -> veTrangChu());
        btnThem.addActionListener(e -> luu(false));
        btnSua.addActionListener(e -> luu(true));
        btnXoa.addActionListener(e -> xoa());
        btnMoi.addActionListener(e -> lamMoi(true));
        btnTim.addActionListener(e -> { lamMoi(false); napBang(); });
        txtTim.addActionListener(e -> { lamMoi(false); napBang(); });
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { veTrangChu(); }
        });
        napBang();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code>//GEN-BEGIN:initComponents
    private void initComponents() {
        lblTitle = new javax.swing.JLabel();
        lblAccount = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        lblInfo = new javax.swing.JLabel();
        lblMa = new javax.swing.JLabel();
        lblTen = new javax.swing.JLabel();
        lblBangLai = new javax.swing.JLabel();
        txtMa = new javax.swing.JTextField();
        txtTen = new javax.swing.JTextField();
        cboBangLai = new JComboBox<>();
        lblPhone = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        cboTrangThai = new JComboBox<>();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnMoi = new javax.swing.JButton();
        lblList = new javax.swing.JLabel();
        txtTim = new javax.swing.JTextField();
        btnTim = new javax.swing.JButton();
        bang = new javax.swing.JTable();
        scrollBang = new javax.swing.JScrollPane();
        tong = new javax.swing.JLabel();
        scrollBang.setViewportView(bang);
        lblTitle.setText("Quản lý tài xế");
        lblInfo.setText("Thông tin tài xế");
        lblMa.setText("Mã tài xế");
        lblTen.setText("Họ tên");
        lblBangLai.setText("Bằng lái");
        lblPhone.setText("Số điện thoại");
        lblStatus.setText("Trạng thái làm việc");
        lblList.setText("Danh sách tài xế");
        btnBack.setText("Về trang chính");
        btnThem.setText("Thêm");
        btnSua.setText("Sửa");
        btnXoa.setText("Xóa");
        btnMoi.setText("Làm mới");
        btnTim.setText("Tìm");
        txtTim.setToolTipText("Tìm theo mã, họ tên, bằng lái, số điện thoại hoặc trạng thái");
        lblTitle.setForeground(new java.awt.Color(20, 48, 75));
        lblTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 25));
        lblAccount.setForeground(new java.awt.Color(87, 105, 126));
        lblAccount.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        lblInfo.setForeground(new java.awt.Color(20, 48, 75));
        lblInfo.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 19));
        lblList.setForeground(new java.awt.Color(20, 48, 75));
        lblList.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 19));
        for (javax.swing.JLabel label : new javax.swing.JLabel[]{lblMa, lblTen, lblBangLai,
                lblPhone, lblStatus}) {
            label.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        }
        for (javax.swing.JButton button : new javax.swing.JButton[]{btnBack, btnThem,
                btnSua, btnXoa, btnMoi, btnTim}) {
            button.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15));
            button.setFocusPainted(false);
        }
        btnBack.setBackground(new java.awt.Color(87, 105, 126));
        btnBack.setForeground(java.awt.Color.WHITE);
        for (javax.swing.JButton button : new javax.swing.JButton[]{btnThem, btnSua, btnTim}) {
            button.setBackground(new java.awt.Color(18, 105, 151));
            button.setForeground(java.awt.Color.WHITE);
        }
        btnXoa.setBackground(new java.awt.Color(173, 58, 58));
        btnXoa.setForeground(java.awt.Color.WHITE);
        btnMoi.setBackground(new java.awt.Color(87, 105, 126));
        btnMoi.setForeground(java.awt.Color.WHITE);
        tong.setForeground(new java.awt.Color(87, 105, 126));
        tong.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        cboBangLai.setEditable(true);
        cboBangLai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{
            "B2", "C", "D", "E", "FC"
        }));
        cboTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{
            "Đang làm việc", "Nghỉ phép", "Ngừng làm việc"
        }));
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblTitle, 580, 580, 580))
            .addGroup(layout.createSequentialGroup().addGap(610).addComponent(lblAccount, 170, 170, 170))
            .addGroup(layout.createSequentialGroup().addGap(790).addComponent(btnBack, 148, 148, 148))
            .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblInfo, 400, 400, 400))
            .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblMa, 280, 280, 280))
            .addGroup(layout.createSequentialGroup().addGap(334).addComponent(lblTen, 280, 280, 280))
            .addGroup(layout.createSequentialGroup().addGap(644).addComponent(lblBangLai, 294, 294, 294))
            .addGroup(layout.createSequentialGroup().addGap(24).addComponent(txtMa, 280, 280, 280))
            .addGroup(layout.createSequentialGroup().addGap(334).addComponent(txtTen, 280, 280, 280))
            .addGroup(layout.createSequentialGroup().addGap(644).addComponent(cboBangLai, 294, 294, 294))
            .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblPhone, 280, 280, 280))
            .addGroup(layout.createSequentialGroup().addGap(334).addComponent(lblStatus, 280, 280, 280))
            .addGroup(layout.createSequentialGroup().addGap(24).addComponent(txtPhone, 280, 280, 280))
            .addGroup(layout.createSequentialGroup().addGap(334).addComponent(cboTrangThai, 280, 280, 280))
            .addGroup(layout.createSequentialGroup().addGap(24).addComponent(btnThem, 110, 110, 110))
            .addGroup(layout.createSequentialGroup().addGap(144).addComponent(btnSua, 110, 110, 110))
            .addGroup(layout.createSequentialGroup().addGap(264).addComponent(btnXoa, 110, 110, 110))
            .addGroup(layout.createSequentialGroup().addGap(384).addComponent(btnMoi, 130, 130, 130))
            .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblList, 400, 400, 400))
            .addGroup(layout.createSequentialGroup().addGap(586).addComponent(txtTim, 230, 230, 230))
            .addGroup(layout.createSequentialGroup().addGap(826).addComponent(btnTim, 112, 112, 112))
            .addGroup(layout.createSequentialGroup().addGap(24).addComponent(scrollBang, 914, 914, 914))
            .addGroup(layout.createSequentialGroup().addGap(24).addComponent(tong, 700, 700, 700))
        );
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addGap(14).addComponent(lblTitle, 38, 38, 38))
            .addGroup(layout.createSequentialGroup().addGap(16).addComponent(lblAccount, 32, 32, 32))
            .addGroup(layout.createSequentialGroup().addGap(14).addComponent(btnBack, 38, 38, 38))
            .addGroup(layout.createSequentialGroup().addGap(62).addComponent(lblInfo, 28, 28, 28))
            .addGroup(layout.createSequentialGroup().addGap(98).addComponent(lblMa, 22, 22, 22))
            .addGroup(layout.createSequentialGroup().addGap(98).addComponent(lblTen, 22, 22, 22))
            .addGroup(layout.createSequentialGroup().addGap(98).addComponent(lblBangLai, 22, 22, 22))
            .addGroup(layout.createSequentialGroup().addGap(122).addComponent(txtMa, 34, 34, 34))
            .addGroup(layout.createSequentialGroup().addGap(122).addComponent(txtTen, 34, 34, 34))
            .addGroup(layout.createSequentialGroup().addGap(122).addComponent(cboBangLai, 34, 34, 34))
            .addGroup(layout.createSequentialGroup().addGap(166).addComponent(lblPhone, 22, 22, 22))
            .addGroup(layout.createSequentialGroup().addGap(166).addComponent(lblStatus, 22, 22, 22))
            .addGroup(layout.createSequentialGroup().addGap(190).addComponent(txtPhone, 34, 34, 34))
            .addGroup(layout.createSequentialGroup().addGap(190).addComponent(cboTrangThai, 34, 34, 34))
            .addGroup(layout.createSequentialGroup().addGap(238).addComponent(btnThem, 38, 38, 38))
            .addGroup(layout.createSequentialGroup().addGap(238).addComponent(btnSua, 38, 38, 38))
            .addGroup(layout.createSequentialGroup().addGap(238).addComponent(btnXoa, 38, 38, 38))
            .addGroup(layout.createSequentialGroup().addGap(238).addComponent(btnMoi, 38, 38, 38))
            .addGroup(layout.createSequentialGroup().addGap(292).addComponent(lblList, 30, 30, 30))
            .addGroup(layout.createSequentialGroup().addGap(292).addComponent(txtTim, 34, 34, 34))
            .addGroup(layout.createSequentialGroup().addGap(292).addComponent(btnTim, 34, 34, 34))
            .addGroup(layout.createSequentialGroup().addGap(338).addComponent(scrollBang, 270, 270, 270))
            .addGroup(layout.createSequentialGroup().addGap(618).addComponent(tong, 26, 26, 26))
        );
        pack();
    }
    // </editor-fold>//GEN-END:initComponents

    private void napBang() {
        try {
            List<TaiXe> ds = dao.timKiem(txtTim.getText().trim());
            dangNap = true;
            model.setRowCount(0);
            for (TaiXe tx : ds) {
                model.addRow(new Object[]{tx.getMaTaiXe(), tx.getHoTen(), tx.getBangLai(),
                    tx.getSoDienThoai(), tx.getTrangThaiLamViec()});
            }
            tong.setText("Tổng số: " + ds.size() + " tài xế");
        } catch (SQLException e) {
            loi("Không đọc được danh sách tài xế.\n" + e.getMessage());
        } finally {
            dangNap = false;
        }
    }

    private void chonDong() {
        int row = bang.getSelectedRow();
        if (row < 0) return;
        row = bang.convertRowIndexToModel(row);
        txtMa.setText(giaTri(row, 0));
        txtMa.setEditable(false);
        txtTen.setText(giaTri(row, 1));
        cboBangLai.setSelectedItem(giaTri(row, 2));
        txtPhone.setText(giaTri(row, 3));
        cboTrangThai.setSelectedItem(giaTri(row, 4));
    }

    private String giaTri(int row, int col) {
        Object value = model.getValueAt(row, col);
        return value == null ? "" : value.toString();
    }

    private TaiXe docForm() {
        String ma = txtMa.getText().trim();
        String ten = txtTen.getText().trim();
        String bangLai = String.valueOf(cboBangLai.getSelectedItem()).trim();
        String dienThoai = txtPhone.getText().trim();
        String trangThai = String.valueOf(cboTrangThai.getSelectedItem()).trim();
        if (ma.isEmpty() || ma.length() > 10) {
            loi("Mã tài xế phải có từ 1 đến 10 ký tự."); return null;
        }
        if (ten.isEmpty() || ten.length() > 100) {
            loi("Họ tên phải có từ 1 đến 100 ký tự."); return null;
        }
        if (bangLai.length() > 30 || dienThoai.length() > 15 || trangThai.length() > 50) {
            loi("Bằng lái tối đa 30, số điện thoại tối đa 15 và trạng thái tối đa 50 ký tự.");
            return null;
        }
        if (!dienThoai.isEmpty() && !dienThoai.matches("[0-9+(). -]{7,15}")) {
            loi("Số điện thoại chỉ gồm 7–15 chữ số hoặc ký tự + ( ) . -."); return null;
        }
        return new TaiXe(ma, ten, bangLai, dienThoai, trangThai);
    }

    private void luu(boolean sua) {
        if (sua && txtMa.isEditable()) { loi("Chọn tài xế cần sửa trong bảng."); return; }
        if (!sua && !txtMa.isEditable()) { loi("Bấm Làm mới để nhập tài xế mới."); return; }
        TaiXe tx = docForm();
        if (tx == null) return;
        try {
            boolean ok = sua ? dao.sua(tx) : dao.them(tx);
            if (ok) {
                lamMoi(false);
                napBang();
                JOptionPane.showMessageDialog(this, sua ? "Đã cập nhật tài xế." : "Đã thêm tài xế.");
            } else loi("Không có dữ liệu thay đổi hoặc tài xế không còn tồn tại.");
        } catch (SQLException e) {
            loi(e.getErrorCode() == 1062 ? "Mã tài xế đã tồn tại."
                    : "Lỗi cơ sở dữ liệu.\n" + e.getMessage());
        }
    }

    private void xoa() {
        if (txtMa.isEditable()) { loi("Chọn tài xế cần xóa trong bảng."); return; }
        String ma = txtMa.getText().trim();
        if (JOptionPane.showConfirmDialog(this, "Xóa tài xế " + ma + "?", "Xác nhận",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        try {
            if (dao.xoa(ma)) {
                lamMoi(false);
                napBang();
                JOptionPane.showMessageDialog(this, "Đã xóa tài xế.");
            } else loi("Tài xế không còn tồn tại.");
        } catch (SQLException e) {
            loi(e.getErrorCode() == 1451 ? "Không thể xóa vì tài xế đã được gán cho chuyến xe."
                    : "Lỗi cơ sở dữ liệu.\n" + e.getMessage());
        }
    }

    private void lamMoi(boolean xoaTuKhoa) {
        bang.clearSelection();
        txtMa.setEditable(true);
        txtMa.setText("");
        txtTen.setText("");
        txtPhone.setText("");
        cboBangLai.setSelectedItem("FC");
        cboTrangThai.setSelectedIndex(0);
        if (xoaTuKhoa) txtTim.setText("");
        txtMa.requestFocusInWindow();
    }

    private void veTrangChu() {
        new TrangChu(hoTenTaiKhoan).setVisible(true);
        dispose();
    }

    private void loi(String noiDung) {
        JOptionPane.showMessageDialog(this, noiDung, "Thông báo", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new QuanLyTaiXe().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblAccount;
    private javax.swing.JButton btnBack;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblMa;
    private javax.swing.JLabel lblTen;
    private javax.swing.JLabel lblBangLai;
    private javax.swing.JTextField txtMa;
    private javax.swing.JTextField txtTen;
    private javax.swing.JComboBox<String> cboBangLai;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JTextField txtPhone;
    private javax.swing.JComboBox<String> cboTrangThai;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnXoa;
    private javax.swing.JButton btnMoi;
    private javax.swing.JLabel lblList;
    private javax.swing.JTextField txtTim;
    private javax.swing.JButton btnTim;
    private javax.swing.JTable bang;
    private javax.swing.JScrollPane scrollBang;
    private javax.swing.JLabel tong;
    // End of variables declaration//GEN-END:variables
}
