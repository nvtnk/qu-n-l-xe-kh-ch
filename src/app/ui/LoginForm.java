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

public class LoginForm extends javax.swing.JFrame {

    private final TaiKhoanDAO dao = new TaiKhoanDAO();
    public LoginForm() {
        initComponents();
        setTitle("Đăng nhập | Quản lý xe khách");
        setLocationRelativeTo(null);
        thongBao.setForeground(new Color(176, 48, 48));
        char echo = pwdPass.getEchoChar();
        chkShow.addActionListener(e -> pwdPass.setEchoChar(chkShow.isSelected() ? (char) 0 : echo));
        btnLogin.addActionListener(e -> dangNhap());
        getRootPane().setDefaultButton(btnLogin);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        lblUser = new javax.swing.JLabel();
        txtUser = new javax.swing.JTextField();
        lblPass = new javax.swing.JLabel();
        pwdPass = new javax.swing.JPasswordField();
        chkShow = new javax.swing.JCheckBox();
        thongBao = new javax.swing.JLabel();
        btnLogin = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(20, 48, 75));
        lblTitle.setText("Quản lý xe khách");

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(87, 105, 126));
        lblSubtitle.setText("Đăng nhập vào hệ thống");

        lblUser.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblUser.setText("Tên đăng nhập");

        txtUser.addActionListener(this::txtUserActionPerformed);

        lblPass.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblPass.setText("Mật khẩu");

        pwdPass.addActionListener(this::pwdPassActionPerformed);

        chkShow.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        chkShow.setText("Hiện mật khẩu");

        thongBao.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        thongBao.setForeground(new java.awt.Color(176, 48, 48));
        thongBao.setText(" ");

        btnLogin.setBackground(new java.awt.Color(18, 105, 151));
        btnLogin.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnLogin.setForeground(new java.awt.Color(255, 255, 255));
        btnLogin.setText("Đăng nhập");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle, 440, 440, 440)
                    .addComponent(lblSubtitle, 440, 440, 440)
                    .addComponent(lblUser, 440, 440, 440)
                    .addComponent(txtUser, 440, 440, 440)
                    .addComponent(lblPass, 440, 440, 440)
                    .addComponent(pwdPass, 440, 440, 440)
                    .addComponent(chkShow, 200, 200, 200)
                    .addComponent(thongBao, 440, 440, 440)
                    .addComponent(btnLogin, 440, 440, 440))
                .addContainerGap(49, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(lblTitle, 42, 42, 42))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(68, 68, 68)
                        .addComponent(lblSubtitle, 26, 26, 26))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(110, 110, 110)
                        .addComponent(lblUser, 22, 22, 22))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(136, 136, 136)
                        .addComponent(txtUser, 36, 36, 36))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(185, 185, 185)
                        .addComponent(lblPass, 22, 22, 22))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(211, 211, 211)
                        .addComponent(pwdPass, 36, 36, 36))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(252, 252, 252)
                        .addComponent(chkShow, 28, 28, 28))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(283, 283, 283)
                        .addComponent(thongBao, 26, 26, 26))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(320, 320, 320)
                        .addComponent(btnLogin, 42, 42, 42)))
                .addContainerGap(45, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUserActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUserActionPerformed

    private void pwdPassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pwdPassActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pwdPassActionPerformed

    private void dangNhap() {
        String user = txtUser.getText().trim();
        char[] pass = pwdPass.getPassword();
        try {
            if (user.isEmpty() || pass.length == 0) {
                thongBao.setText("Vui lòng nhập tên đăng nhập và mật khẩu.");
                return;
            }
            String hoTen = dao.dangNhap(user, pass);
            if (hoTen == null) {
                thongBao.setText("Tên đăng nhập hoặc mật khẩu không đúng.");
                pwdPass.setText("");
                return;
            }
            new TrangChu(hoTen).setVisible(true);
            dispose();
        } catch (SQLException e) {
            thongBao.setText("Không kết nối hoặc đọc được cơ sở dữ liệu.");
            JOptionPane.showMessageDialog(this, "Kiểm tra MySQL trong XAMPP và DBConnect.java.\n"
                    + e.getMessage(), "Lỗi cơ sở dữ liệu", JOptionPane.ERROR_MESSAGE);
        } finally {
            Arrays.fill(pass, (char) 0);
        }
    }
    public static void main(String[] args) {
        GiaoDien.caiDat();
        SwingUtilities.invokeLater(() -> new LoginForm().setVisible(true));
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JCheckBox chkShow;
    private javax.swing.JLabel lblPass;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblUser;
    private javax.swing.JPasswordField pwdPass;
    private javax.swing.JLabel thongBao;
    private javax.swing.JTextField txtUser;
    // End of variables declaration//GEN-END:variables
}
