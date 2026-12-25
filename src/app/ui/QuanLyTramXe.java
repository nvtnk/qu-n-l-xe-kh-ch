package app.ui;

import app.dao.TramXeDAO;
import app.model.TramXe;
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

public class QuanLyTramXe extends JFrame {
    private final String hoTenTaiKhoan;
    private final TramXeDAO dao = new TramXeDAO();
    private final DefaultTableModel model = new DefaultTableModel(new String[]{
        "Mã trạm", "Tên trạm", "Địa chỉ", "Số điện thoại", "Loại trạm"
    }, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private boolean dangNap;

    public QuanLyTramXe() {
        this("Quản trị viên");
    }

    public QuanLyTramXe(String hoTen) {
        this.hoTenTaiKhoan = hoTen;
        initComponents();
        setTitle("Quản lý trạm xe");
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
        cboLoc.addActionListener(e -> {
            if (!dangNap) { lamMoi(false); napBang(); }
        });
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { veTrangChu(); }
        });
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
        lblTen = new javax.swing.JLabel();
        lblLoai = new javax.swing.JLabel();
        txtMa = new javax.swing.JTextField();
        txtTen = new javax.swing.JTextField();
        cboLoai = new javax.swing.JComboBox();
        lblPhone = new javax.swing.JLabel();
        lblDiaChi = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        txtDiaChi = new javax.swing.JTextField();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnMoi = new javax.swing.JButton();
        lblList = new javax.swing.JLabel();
        cboLoc = new javax.swing.JComboBox();
        txtTim = new javax.swing.JTextField();
        btnTim = new javax.swing.JButton();
        scrollBang = new javax.swing.JScrollPane();
        bang = new javax.swing.JTable();
        tong = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(20, 48, 75));
        lblTitle.setText("Quản lý trạm xe");

        lblAccount.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblAccount.setForeground(new java.awt.Color(87, 105, 126));

        btnBack.setBackground(new java.awt.Color(87, 105, 126));
        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("Về trang chính");

        lblInfo.setFont(new java.awt.Font("Segoe UI", 1, 19)); // NOI18N
        lblInfo.setForeground(new java.awt.Color(20, 48, 75));
        lblInfo.setText("Thông tin trạm xe");

        lblMa.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblMa.setText("Mã trạm");

        lblTen.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTen.setText("Tên trạm");

        lblLoai.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblLoai.setText("Loại trạm (đi / đến)");

        cboLoai.setEditable(true);
        cboLoai.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Xuất phát", "Đón trả", "Trạm đi", "Trạm đến" }));

        lblPhone.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblPhone.setText("Số điện thoại");

        lblDiaChi.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblDiaChi.setText("Địa chỉ");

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
        lblList.setText("Danh sách trạm xe");

        cboLoc.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tất cả", "Trạm đi", "Trạm đến", "Xuất phát", "Đón trả" }));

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
                        .addComponent(lblTen, 280, 280, 280))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(644, 644, 644)
                        .addComponent(lblLoai, 294, 294, 294))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(txtMa, 280, 280, 280))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(334, 334, 334)
                        .addComponent(txtTen, 280, 280, 280))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(644, 644, 644)
                        .addComponent(cboLoai, 294, 294, 294))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lblPhone, 280, 280, 280))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(334, 334, 334)
                        .addComponent(lblDiaChi, 604, 604, 604))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(txtPhone, 280, 280, 280))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(334, 334, 334)
                        .addComponent(txtDiaChi, 604, 604, 604))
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
                        .addComponent(lblList, 320, 320, 320))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(376, 376, 376)
                        .addComponent(cboLoc, 190, 190, 190))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(576, 576, 576)
                        .addComponent(txtTim, 240, 240, 240))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(826, 826, 826)
                        .addComponent(btnTim, 112, 112, 112))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(scrollBang, 914, 914, 914))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(tong, 700, 700, 700)))
                .addGap(24, 24, 24))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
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
                        .addComponent(lblTen, 22, 22, 22))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(98, 98, 98)
                        .addComponent(lblLoai, 22, 22, 22))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(122, 122, 122)
                        .addComponent(txtMa, 34, 34, 34))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(122, 122, 122)
                        .addComponent(txtTen, 34, 34, 34))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(122, 122, 122)
                        .addComponent(cboLoai, 34, 34, 34))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(166, 166, 166)
                        .addComponent(lblPhone, 22, 22, 22))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(166, 166, 166)
                        .addComponent(lblDiaChi, 22, 22, 22))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(190, 190, 190)
                        .addComponent(txtPhone, 34, 34, 34))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(190, 190, 190)
                        .addComponent(txtDiaChi, 34, 34, 34))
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
                        .addComponent(cboLoc, 34, 34, 34))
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
                        .addComponent(tong, 26, 26, 26)))
                .addGap(18, 18, 18))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void napBang() {
        try {
            String vaiTro = String.valueOf(cboLoc.getSelectedItem());
            List<TramXe> ds = dao.timKiem(txtTim.getText().trim(), vaiTro);
            dangNap = true;
            model.setRowCount(0);
            int tramDi = 0;
            int tramDen = 0;
            for (TramXe tr : ds) {
                model.addRow(new Object[]{
                    tr.getMaTram(), tr.getTenTram(), tr.getDiaChi(),
                    tr.getSoDienThoai(), tr.getLoaiTram()
                });
                String loai = tr.getLoaiTram() == null ? "" : tr.getLoaiTram().trim();
                if ("Xuất phát".equalsIgnoreCase(loai)
                        || "Đón trả".equalsIgnoreCase(loai)
                        || "Trạm đi".equalsIgnoreCase(loai)) {
                    tramDi++;
                }
                if ("Đón trả".equalsIgnoreCase(loai)
                        || "Trạm đến".equalsIgnoreCase(loai)) {
                    tramDen++;
                }
            }
            tong.setText("Tổng số: " + ds.size() + " trạm xe (Trạm đi: " + tramDi
                    + ", Trạm đến: " + tramDen + ")");
        } catch (SQLException e) {
            loi("Không đọc được danh sách trạm xe.\n" + e.getMessage());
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
        txtDiaChi.setText(giaTri(row, 2));
        txtPhone.setText(giaTri(row, 3));
        cboLoai.setSelectedItem(giaTri(row, 4));
    }

    private String giaTri(int row, int col) {
        Object value = model.getValueAt(row, col);
        return value == null ? "" : value.toString();
    }

    private TramXe docForm() {
        String ma = txtMa.getText().trim();
        String ten = txtTen.getText().trim();
        String diaChi = txtDiaChi.getText().trim();
        String dienThoai = txtPhone.getText().trim();
        Object loaiObj = cboLoai.getSelectedItem();
        String loai = loaiObj == null ? "" : loaiObj.toString().trim();

        if (ma.isEmpty() || ma.length() > 10) {
            loi("Mã trạm phải có từ 1 đến 10 ký tự."); return null;
        }
        if (ten.isEmpty() || ten.length() > 100) {
            loi("Tên trạm phải có từ 1 đến 100 ký tự."); return null;
        }
        if (diaChi.isEmpty() || diaChi.length() > 255) {
            loi("Địa chỉ phải có từ 1 đến 255 ký tự."); return null;
        }
        if (dienThoai.length() > 15 || (!dienThoai.isEmpty() && !dienThoai.matches("[0-9+(). -]{7,15}"))) {
            loi("Số điện thoại chỉ gồm 7–15 chữ số hoặc ký tự + ( ) . -."); return null;
        }
        if (loai.isEmpty() || loai.length() > 20) {
            loi("Loại trạm phải có từ 1 đến 20 ký tự."); return null;
        }
        return new TramXe(ma, ten, diaChi, dienThoai, loai);
    }

    private void luu(boolean sua) {
        if (sua && txtMa.isEditable()) { loi("Chọn trạm xe cần sửa trong bảng."); return; }
        if (!sua && !txtMa.isEditable()) { loi("Bấm Làm mới để nhập trạm xe mới."); return; }
        TramXe tr = docForm();
        if (tr == null) return;
        try {
            boolean ok = sua ? dao.sua(tr) : dao.them(tr);
            if (ok) {
                lamMoi(false);
                napBang();
                JOptionPane.showMessageDialog(this, sua ? "Đã cập nhật trạm xe." : "Đã thêm trạm xe.");
            } else loi("Không có dữ liệu thay đổi hoặc trạm xe không còn tồn tại.");
        } catch (SQLException e) {
            loi(e.getErrorCode() == 1062 ? "Mã trạm đã tồn tại."
                    : "Lỗi cơ sở dữ liệu.\n" + e.getMessage());
        }
    }

    private void xoa() {
        if (txtMa.isEditable()) { loi("Chọn trạm xe cần xóa trong bảng."); return; }
        String ma = txtMa.getText().trim();
        if (JOptionPane.showConfirmDialog(this, "Xóa trạm xe " + ma + "?", "Xác nhận",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        try {
            if (dao.xoa(ma)) {
                lamMoi(false);
                napBang();
                JOptionPane.showMessageDialog(this, "Đã xóa trạm xe.");
            } else loi("Trạm xe không còn tồn tại.");
        } catch (SQLException e) {
            loi(e.getErrorCode() == 1451 ? "Không thể xóa vì trạm xe đã được sử dụng trong chuyến xe."
                    : "Lỗi cơ sở dữ liệu.\n" + e.getMessage());
        }
    }

    private void lamMoi(boolean xoaBoLoc) {
        bang.clearSelection();
        txtMa.setEditable(true);
        txtMa.setText("");
        txtTen.setText("");
        txtPhone.setText("");
        txtDiaChi.setText("");
        cboLoai.setSelectedIndex(0);
        if (xoaBoLoc) {
            txtTim.setText("");
            dangNap = true;
            cboLoc.setSelectedIndex(0);
            dangNap = false;
            napBang();
        }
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
        SwingUtilities.invokeLater(() -> new QuanLyTramXe().setVisible(true));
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
    private javax.swing.JComboBox cboLoc;
    private javax.swing.JLabel lblAccount;
    private javax.swing.JLabel lblDiaChi;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblList;
    private javax.swing.JLabel lblLoai;
    private javax.swing.JLabel lblMa;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JLabel lblTen;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JScrollPane scrollBang;
    private javax.swing.JLabel tong;
    private javax.swing.JTextField txtDiaChi;
    private javax.swing.JTextField txtMa;
    private javax.swing.JTextField txtPhone;
    private javax.swing.JTextField txtTen;
    private javax.swing.JTextField txtTim;
    // End of variables declaration//GEN-END:variables
}
