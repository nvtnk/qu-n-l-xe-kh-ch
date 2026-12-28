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

public class TrangChu extends javax.swing.JFrame {

    private final String hoTen;
    public TrangChu() {
        this("Quản trị viên");
    }

    public TrangChu(String hoTen) {
        this.hoTen = hoTen;
        initComponents();
        setTitle("Trang chính | Quản lý xe khách");
        setLocationRelativeTo(null);
        lblAccount.setText(hoTen);
        btnLogout.addActionListener(e -> dangXuat());
        btnCN1.addActionListener(e -> moChucNang(0, "Quản lý xe"));
        btnCN2.addActionListener(e -> moChucNang(1, "Quản lý tài xế"));
        btnCN3.addActionListener(e -> moChucNang(2, "Quản lý trạm xe"));
        btnCN4.addActionListener(e -> moChucNang(3, "Quản lý chuyến xe"));
        btnCN5.addActionListener(e -> moChucNang(4, "Quản lý vé xe"));
        btnCN6.addActionListener(e -> moChucNang(5, "Quản lý bảo dưỡng và sửa chữa"));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lblTitle = new javax.swing.JLabel();
        lblTitle.setForeground(new java.awt.Color(20, 48, 75));
        lblTitle.setText("Quản lý xe khách");
        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 26));
        lblAccount = new javax.swing.JLabel();
        lblAccount.setForeground(new java.awt.Color(87, 105, 126));
        lblAccount.setText("");
        lblAccount.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnLogout = new javax.swing.JButton();
        btnLogout.setBackground(new java.awt.Color(87, 105, 126));
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("Đăng xuất");
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 15));
        lblChoose = new javax.swing.JLabel();
        lblChoose.setForeground(new java.awt.Color(20, 48, 75));
        lblChoose.setText("Chọn chức năng");
        lblChoose.setFont(new java.awt.Font("Segoe UI", 1, 20));
        btnCN1 = new javax.swing.JButton();
        btnCN1.setBackground(new java.awt.Color(18, 105, 151));
        btnCN1.setForeground(new java.awt.Color(255, 255, 255));
        btnCN1.setText("1. Quản lý xe");
        btnCN1.setFont(new java.awt.Font("Segoe UI", 1, 15));
        btnCN2 = new javax.swing.JButton();
        btnCN2.setBackground(new java.awt.Color(229, 238, 245));
        btnCN2.setForeground(new java.awt.Color(20, 48, 75));
        btnCN2.setText("2. Quản lý tài xế");
        btnCN2.setFont(new java.awt.Font("Segoe UI", 1, 15));
        btnCN3 = new javax.swing.JButton();
        btnCN3.setBackground(new java.awt.Color(229, 238, 245));
        btnCN3.setForeground(new java.awt.Color(20, 48, 75));
        btnCN3.setText("3. Quản lý trạm xe");
        btnCN3.setFont(new java.awt.Font("Segoe UI", 1, 15));
        btnCN4 = new javax.swing.JButton();
        btnCN4.setBackground(new java.awt.Color(229, 238, 245));
        btnCN4.setForeground(new java.awt.Color(20, 48, 75));
        btnCN4.setText("4. Quản lý chuyến xe");
        btnCN4.setFont(new java.awt.Font("Segoe UI", 1, 15));
        btnCN5 = new javax.swing.JButton();
        btnCN5.setBackground(new java.awt.Color(229, 238, 245));
        btnCN5.setForeground(new java.awt.Color(20, 48, 75));
        btnCN5.setText("5. Quản lý vé xe");
        btnCN5.setFont(new java.awt.Font("Segoe UI", 1, 15));
        btnCN6 = new javax.swing.JButton();
        btnCN6.setBackground(new java.awt.Color(229, 238, 245));
        btnCN6.setForeground(new java.awt.Color(20, 48, 75));
        btnCN6.setText("6. Quản lý bảo dưỡng và sửa chữa");
        btnCN6.setFont(new java.awt.Font("Segoe UI", 1, 15));
        setDefaultCloseOperation(3);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createSequentialGroup()
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblTitle, 580, 580, 580))
                .addGroup(layout.createSequentialGroup().addGap(630).addComponent(lblAccount, 170, 170, 170))
                .addGroup(layout.createSequentialGroup().addGap(808).addComponent(btnLogout, 130, 130, 130))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(lblChoose, 700, 700, 700))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(btnCN1, 290, 290, 290))
                .addGroup(layout.createSequentialGroup().addGap(334).addComponent(btnCN2, 290, 290, 290))
                .addGroup(layout.createSequentialGroup().addGap(644).addComponent(btnCN3, 290, 290, 290))
                .addGroup(layout.createSequentialGroup().addGap(24).addComponent(btnCN4, 290, 290, 290))
                .addGroup(layout.createSequentialGroup().addGap(334).addComponent(btnCN5, 290, 290, 290))
                .addGroup(layout.createSequentialGroup().addGap(644).addComponent(btnCN6, 290, 290, 290)))
            .addGap(24));
        layout.setVerticalGroup(
            layout.createSequentialGroup()
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(18).addComponent(lblTitle, 40, 40, 40))
                .addGroup(layout.createSequentialGroup().addGap(20).addComponent(lblAccount, 34, 34, 34))
                .addGroup(layout.createSequentialGroup().addGap(18).addComponent(btnLogout, 38, 38, 38))
                .addGroup(layout.createSequentialGroup().addGap(70).addComponent(lblChoose, 32, 32, 32))
                .addGroup(layout.createSequentialGroup().addGap(120).addComponent(btnCN1, 125, 125, 125))
                .addGroup(layout.createSequentialGroup().addGap(120).addComponent(btnCN2, 125, 125, 125))
                .addGroup(layout.createSequentialGroup().addGap(120).addComponent(btnCN3, 125, 125, 125))
                .addGroup(layout.createSequentialGroup().addGap(270).addComponent(btnCN4, 125, 125, 125))
                .addGroup(layout.createSequentialGroup().addGap(270).addComponent(btnCN5, 125, 125, 125))
                .addGroup(layout.createSequentialGroup().addGap(270).addComponent(btnCN6, 125, 125, 125)))
            .addGap(40));
        pack();
    }
    // </editor-fold>//GEN-END:initComponents

    private void moChucNang(int so, String ten) {
        if (so == 0) {
            new QuanLyXe(hoTen).setVisible(true);
            dispose();
        } else if (so == 1) {
            new QuanLyTaiXe(hoTen).setVisible(true);
            dispose();
        } else if (so == 2) {
            new QuanLyTramXe(hoTen).setVisible(true);
            dispose();
        } else if (so == 4) {
            new QuanLyVeXe(hoTen).setVisible(true);
            dispose();
        } else if (so == 5) {
            new QuanLyBaoDuong(hoTen).setVisible(true);
            dispose();
        }
        else {
            JOptionPane.showMessageDialog(this, ten + " chưa được triển khai trong dự án này.",
                    "Chức năng " + (so + 1), JOptionPane.INFORMATION_MESSAGE);
        }}
        private void dangXuat() {
        if (JOptionPane.showConfirmDialog(this, "Bạn muốn đăng xuất?", "Xác nhận",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            new LoginForm().setVisible(true);
            dispose();
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblAccount;
    private javax.swing.JButton btnLogout;
    private javax.swing.JLabel lblChoose;
    private javax.swing.JButton btnCN1;
    private javax.swing.JButton btnCN2;
    private javax.swing.JButton btnCN3;
    private javax.swing.JButton btnCN4;
    private javax.swing.JButton btnCN5;
    private javax.swing.JButton btnCN6;
    // End of variables declaration//GEN-END:variables
}
