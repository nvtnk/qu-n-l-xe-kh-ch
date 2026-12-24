-- Chỉ dùng khi cài mới vào cơ sở dữ liệu chưa có bảng.
CREATE DATABASE IF NOT EXISTS quanlyxekhach CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE quanlyxekhach;
-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 24, 2026 at 08:36 AM
-- Server version: 10.11.20-MariaDB
-- PHP Version: 8.2.37

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `quanlyxekhach`
--

-- --------------------------------------------------------

--
-- Table structure for table `baoduong`
--

CREATE TABLE `baoduong` (
  `MaBaoDuong` varchar(10) NOT NULL,
  `MaXe` varchar(10) DEFAULT NULL,
  `LichBaoDuong` date DEFAULT NULL,
  `GhiNhanSuCo` text DEFAULT NULL,
  `LichSuSuaChua` text DEFAULT NULL,
  `TinhTrangXe` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `baoduong`
--

INSERT INTO `baoduong` (`MaBaoDuong`, `MaXe`, `LichBaoDuong`, `GhiNhanSuCo`, `LichSuSuaChua`, `TinhTrangXe`) VALUES
('BD002', 'XE001', '2026-11-20', 'Kiểm tra động cơ', 'Thay dầu động cơ', 'Tốt'),
('BD009', 'XE005', '2026-11-22', 'Kiểm tra hệ thống phanh', 'Bảo dưỡng phanh', 'Tốt'),
('BD016', 'XE012', '2026-12-20', 'Điều hòa không hoạt động', 'Đang sửa chữa', 'Đang bảo dưỡng'),
('BD024', 'XE020', '2026-12-10', 'Kiểm tra lốp xe', 'Thay lốp mới', 'Tốt'),
('BD038', 'XE035', '2026-12-15', 'Động cơ có tiếng ồn', 'Chưa sửa chữa', 'Cần sửa chữa');

-- --------------------------------------------------------

--
-- Table structure for table `chuyenxe`
--

CREATE TABLE `chuyenxe` (
  `MaChuyen` varchar(10) NOT NULL,
  `MaXe` varchar(10) DEFAULT NULL,
  `MaTaiXe` varchar(10) DEFAULT NULL,
  `MaTramXuatPhat` varchar(10) DEFAULT NULL,
  `MaTramDen` varchar(10) DEFAULT NULL,
  `GioKhoiHanh` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `chuyenxe`
--

INSERT INTO `chuyenxe` (`MaChuyen`, `MaXe`, `MaTaiXe`, `MaTramXuatPhat`, `MaTramDen`, `GioKhoiHanh`) VALUES
('CX003', 'XE001', 'TX002', 'TR001', 'TR020', '2026-12-25 07:00:00'),
('CX010', 'XE005', 'TX008', 'TR006', 'TR028', '2026-12-25 08:30:00'),
('CX018', 'XE020', 'TX023', 'TR001', 'TR028', '2026-12-25 09:00:00'),
('CX025', 'XE048', 'TX031', 'TR012', 'TR035', '2026-12-26 06:30:00'),
('CX032', 'XE001', 'TX045', 'TR006', 'TR020', '2026-12-26 14:00:00');

-- --------------------------------------------------------

--
-- Table structure for table `taixe`
--

CREATE TABLE `taixe` (
  `MaTaiXe` varchar(10) NOT NULL,
  `HoTen` varchar(100) NOT NULL,
  `BangLai` varchar(30) DEFAULT NULL,
  `SoDienThoai` varchar(15) DEFAULT NULL,
  `TrangThaiLamViec` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `taixe`
--

INSERT INTO `taixe` (`MaTaiXe`, `HoTen`, `BangLai`, `SoDienThoai`, `TrangThaiLamViec`) VALUES
('TX002', 'Nguyễn Văn Nam', 'FC', '0987654321', 'Đang làm việc'),
('TX008', 'Trần Văn Hùng', 'FC', '0978123456', 'Đang làm việc'),
('TX015', 'Lê Văn Tuấn', 'FC', '0965123456', 'Nghỉ phép'),
('TX023', 'Phạm Văn Minh', 'FC', '0912345678', 'Đang làm việc'),
('TX031', 'Hoàng Văn Đức', 'FC', '0934567890', 'Đang làm việc'),
('TX045', 'Đỗ Văn Thành', 'FC', '0901234567', 'Đang làm việc');

-- --------------------------------------------------------

--
-- Table structure for table `tramxe`
--

CREATE TABLE `tramxe` (
  `MaTram` varchar(10) NOT NULL,
  `TenTram` varchar(100) DEFAULT NULL,
  `DiaChi` varchar(255) DEFAULT NULL,
  `SoDienThoai` varchar(15) DEFAULT NULL,
  `LoaiTram` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `tramxe`
--

INSERT INTO `tramxe` (`MaTram`, `TenTram`, `DiaChi`, `SoDienThoai`, `LoaiTram`) VALUES
('TR001', 'Bến xe Mỹ Đình', 'Nam Từ Liêm, Hà Nội', '02437685566', 'Xuất phát'),
('TR006', 'Bến xe Giáp Bát', 'Hoàng Mai, Hà Nội', '02438641467', 'Xuất phát'),
('TR012', 'Bến xe Nước Ngầm', 'Hoàng Mai, Hà Nội', '02438612121', 'Đón trả'),
('TR020', 'Bến xe Nam Định', 'TP. Nam Định', '02283641234', 'Đón trả'),
('TR028', 'Bến xe phía Bắc', 'TP. Thanh Hóa', '02373851234', 'Đón trả'),
('TR035', 'Bến xe Vinh', 'TP. Vinh, Nghệ An', '02383851234', 'Đón trả');

-- --------------------------------------------------------

--
-- Table structure for table `vexe`
--

CREATE TABLE `vexe` (
  `MaVe` varchar(10) NOT NULL,
  `MaChuyen` varchar(10) DEFAULT NULL,
  `MaGhe` varchar(10) DEFAULT NULL,
  `ThongTinKhachHang` varchar(255) DEFAULT NULL,
  `TrangThaiVe` varchar(30) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `vexe`
--

INSERT INTO `vexe` (`MaVe`, `MaChuyen`, `MaGhe`, `ThongTinKhachHang`, `TrangThaiVe`) VALUES
('VE001', 'CX003', 'A01', 'Nguyễn Văn An - 0911111111', 'Đã đặt'),
('VE007', 'CX003', 'A02', 'Trần Thị Hoa - 0922222222', 'Đã thanh toán'),
('VE015', 'CX010', 'B01', 'Lê Văn Bình - 0933333333', 'Đã đặt'),
('VE023', 'CX018', 'C01', 'Phạm Thị Lan - 0944444444', 'Đã thanh toán'),
('VE031', 'CX025', 'D01', 'Hoàng Văn Long - 0955555555', 'Đã đặt'),
('VE042', 'CX032', 'A03', 'Đỗ Văn Huy - 0966666666', 'Đã hủy');

-- --------------------------------------------------------

--
-- Table structure for table `xe`
--

CREATE TABLE `xe` (
  `MaXe` varchar(10) NOT NULL,
  `BienSo` varchar(20) NOT NULL,
  `LoaiXe` varchar(100) DEFAULT NULL,
  `SoGhe` int(11) DEFAULT NULL,
  `TinhTrangXe` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `xe`
--

INSERT INTO `xe` (`MaXe`, `BienSo`, `LoaiXe`, `SoGhe`, `TinhTrangXe`) VALUES
('XE001', '29B-12345', 'Xe giường nằm', 40, 'Đang hoạt động'),
('XE005', '30F-67890', 'Xe ghế ngồi', 45, 'Đang hoạt động'),
('XE012', '29B-55555', 'Xe limousine', 16, 'Đang bảo dưỡng'),
('XE020', '18B-22222', 'Xe giường nằm', 36, 'Đang hoạt động'),
('XE035', '35B-88888', 'Xe ghế ngồi', 29, 'Ngừng hoạt động'),
('XE048', '29F-99999', 'Xe limousine', 19, 'Đang hoạt động');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `baoduong`
--
ALTER TABLE `baoduong`
  ADD PRIMARY KEY (`MaBaoDuong`),
  ADD KEY `MaXe` (`MaXe`);

--
-- Indexes for table `chuyenxe`
--
ALTER TABLE `chuyenxe`
  ADD PRIMARY KEY (`MaChuyen`),
  ADD KEY `MaXe` (`MaXe`),
  ADD KEY `MaTaiXe` (`MaTaiXe`),
  ADD KEY `MaTramXuatPhat` (`MaTramXuatPhat`),
  ADD KEY `MaTramDen` (`MaTramDen`);

--
-- Indexes for table `taixe`
--
ALTER TABLE `taixe`
  ADD PRIMARY KEY (`MaTaiXe`);

--
-- Indexes for table `tramxe`
--
ALTER TABLE `tramxe`
  ADD PRIMARY KEY (`MaTram`);

--
-- Indexes for table `vexe`
--
ALTER TABLE `vexe`
  ADD PRIMARY KEY (`MaVe`),
  ADD KEY `MaChuyen` (`MaChuyen`);

--
-- Indexes for table `xe`
--
ALTER TABLE `xe`
  ADD PRIMARY KEY (`MaXe`);

--
-- Constraints for dumped tables
--

--
-- Constraints for table `baoduong`
--
ALTER TABLE `baoduong`
  ADD CONSTRAINT `baoduong_ibfk_1` FOREIGN KEY (`MaXe`) REFERENCES `xe` (`MaXe`);

--
-- Constraints for table `chuyenxe`
--
ALTER TABLE `chuyenxe`
  ADD CONSTRAINT `chuyenxe_ibfk_1` FOREIGN KEY (`MaXe`) REFERENCES `xe` (`MaXe`),
  ADD CONSTRAINT `chuyenxe_ibfk_2` FOREIGN KEY (`MaTaiXe`) REFERENCES `taixe` (`MaTaiXe`),
  ADD CONSTRAINT `chuyenxe_ibfk_3` FOREIGN KEY (`MaTramXuatPhat`) REFERENCES `tramxe` (`MaTram`),
  ADD CONSTRAINT `chuyenxe_ibfk_4` FOREIGN KEY (`MaTramDen`) REFERENCES `tramxe` (`MaTram`);

--
-- Constraints for table `vexe`
--
ALTER TABLE `vexe`
  ADD CONSTRAINT `vexe_ibfk_1` FOREIGN KEY (`MaChuyen`) REFERENCES `chuyenxe` (`MaChuyen`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;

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
