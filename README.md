# Quản lý xe khách

Ứng dụng Java Swing + JDBC, tổ chức theo model, DAO, UI và DBConnect như dự án QuanLySinhVien. Chức năng gồm đăng nhập, đăng xuất, thêm, sửa, xóa, tìm kiếm và xem danh sách xe.

## Cài đặt

1. Cài JDK 17 trở lên và mở thư mục **QuanLyXeKhach** bằng NetBeans (File → Open Project).
2. Mở XAMPP, khởi động MySQL. Có thể khởi động Apache để dùng phpMyAdmin.
3. Trong phpMyAdmin, chọn Import và nhập `sql/cai_dat_moi.sql` nếu chưa có cơ sở dữ liệu và các bảng. Tệp này tạo `quanlyxekhach`, nhập dữ liệu gốc và tạo tài khoản demo.
4. Nếu đã nhập SQL gốc vào `quanlyxekhach`, chỉ chạy `sql/taikhoan.sql` để bổ sung tài khoản. Sao lưu dữ liệu hiện có trước khi nhập SQL. Không chạy lại tệp cài mới trên các bảng đã tồn tại.
5. Kiểm tra `src/app/db/DBConnect.java`. Mặc định là `localhost:3306`, database `quanlyxekhach`, user `root`, mật khẩu rỗng. Sửa các giá trị nếu XAMPP của bạn khác.
6. Chạy dự án bằng Run Project (F6). Lớp chạy là `app.ui.LoginForm`.

## Chỉnh giao diện bằng Design trong NetBeans

1. Mở dự án bằng File → Open Project, vào Source Packages → app.ui.
2. Mở `LoginForm.java`, `TrangChu.java` hoặc `QuanLyXe.java` và chọn tab **Design** ở phía trên trình soạn thảo.
3. Kéo thả thành phần trên biểu mẫu. Chọn thành phần rồi sửa Text, Font, Background hoặc các thuộc tính khác trong cửa sổ Properties.
4. Lưu bằng Ctrl+S. Giữ các tệp `.java` và `.form` cùng tên trong cùng thư mục.

Các sự kiện đăng nhập, điều hướng và CRUD được gắn trong constructor, bên ngoài vùng Generated Code. Khi đổi tên thành phần, cập nhật các tham chiếu tương ứng trong Java. Danh sách loại xe và tình trạng có thể chỉnh qua thuộc tính model của ComboBox. Tiêu đề cột bảng dữ liệu được khai báo trong model của `QuanLyXe.java`.

Nếu chưa thấy Design, kiểm tra NetBeans đã bật hỗ trợ Java Swing GUI Builder và bạn đang mở tệp Java trong dự án có tệp `.form` đi kèm.

Tài khoản demo mặc định là **admin**, mật khẩu **admin@2026**. Nếu tài khoản admin đã tồn tại, script giữ nguyên tài khoản đó.

## Sử dụng

- Đăng nhập để mở trang chính với 6 nút chức năng.
- Chọn Chức năng 1 để mở màn hình quản lý xe. Dùng Về trang chính để quay lại.
- Chọn Chức năng 2 để mở màn hình quản lý tài xế. Dùng Về trang chính để quay lại.
- Chọn Chức năng 3 để mở màn hình quản lý trạm xe. Dùng Về trang chính để quay lại.
- Các chức năng 4–6 hiện hiển thị thông báo chưa triển khai.
- Nhập mã xe, biển số, loại xe, số ghế và tình trạng rồi bấm Thêm.
- Chọn một dòng để sửa hoặc xóa. Bấm Làm mới để nhập xe mới và xóa bộ lọc.
- Xe đã được tham chiếu bởi chuyến xe hoặc bảo dưỡng sẽ không xóa được khi khóa ngoại của SQL gốc còn hiệu lực.
- Nhập từ khóa theo mã, biển số, loại hoặc tình trạng rồi bấm Tìm.
- Màn hình quản lý tài xế hỗ trợ thêm, sửa, xóa, tìm kiếm theo mã, họ tên, bằng lái, số điện thoại hoặc trạng thái. Không thể xóa tài xế đã được gán cho chuyến xe.
- Màn hình quản lý trạm xe hỗ trợ thêm, sửa, xóa, lọc theo trạm đi/trạm đến và tìm kiếm theo mã, tên trạm, địa chỉ, số điện thoại hoặc loại trạm. Không thể xóa trạm xe đã được sử dụng trong chuyến xe.

## Cấu trúc

- `src/app/db/DBConnect.java` — kết nối MySQL
- `src/app/model/Xe.java` — dữ liệu xe
- `src/app/dao/XeDAO.java` — truy vấn và CRUD
- `src/app/model/TaiXe.java` và `src/app/dao/TaiXeDAO.java` — dữ liệu và truy vấn tài xế
- `src/app/model/TramXe.java` và `src/app/dao/TramXeDAO.java` — dữ liệu và truy vấn trạm xe
- `src/app/dao/TaiKhoanDAO.java` — kiểm tra đăng nhập
- `src/app/ui/LoginForm.java` — giao diện đăng nhập
- `src/app/ui/TrangChu.java` — trang chính và các nút chức năng
- `src/app/ui/QuanLyXe.java` — giao diện quản lý xe
- `src/app/ui/QuanLyTaiXe.java` — giao diện kéo thả và quản lý tài xế
- `src/app/ui/QuanLyTramXe.java` — giao diện quản lý trạm xe
- `lib/mysql-connector-j.jar` — JDBC driver lấy từ dự án mẫu
- `sql/quanlyxekhach_goc.sql` — SQL do bạn cung cấp

NetBeans đã được cấu hình thư viện JDBC trong project. Nếu dùng Ant, có thể chạy `ant compile` hoặc `ant run` tại thư mục dự án.

## Lưu ý

Đăng nhập dùng SHA-256 có salt theo dự án mẫu, phù hợp cho bài thực hành này. Khi triển khai thực tế, hãy dùng hàm băm mật khẩu chuyên dụng như PBKDF2 hoặc Argon2id, đổi mật khẩu demo và dùng tài khoản MySQL có quyền tối thiểu.
