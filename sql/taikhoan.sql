-- Chạy sau khi đã tạo cơ sở dữ liệu quanlyxekhach.
USE quanlyxekhach;
CREATE TABLE IF NOT EXISTS taikhoan (
    ten_dn VARCHAR(30) PRIMARY KEY,
    salt VARCHAR(32) NOT NULL,
    mat_khau CHAR(64) NOT NULL,
    ho_ten VARCHAR(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tài khoản demo: admin / admin@2026
-- Không ghi đè tài khoản đã có.
INSERT IGNORE INTO taikhoan (ten_dn, salt, mat_khau, ho_ten)
VALUES ('admin', 'a1b2c3d4e5f6', SHA2(CONCAT('a1b2c3d4e5f6', 'admin@2026'), 256), 'Quản trị viên');
