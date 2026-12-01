# ĐẶC TẢ NGHIỆP VỤ — MILKTEASHOP POS

> Đặc tả mục tiêu dùng làm cơ sở thiết kế Test Plan và Test Case. Các quy tắc dưới đây được giữ theo yêu cầu đã cung cấp; phần “Hiện trạng mã nguồn” phân biệt rõ yêu cầu mục tiêu với chức năng đã có trong repository.

## 1. Thông tin dự án

| Thuộc tính | Thông tin |
|---|---|
| Tên dự án | MilkteaShop POS |
| URL chạy local | `http://localhost:8080` |
| Công nghệ hiện có trong repository | Java Servlet/JSP, Maven, JDBC, SQL Server |
| Cấu hình Java trong Maven | Source/target 21 |
| Đường dẫn đăng nhập hiện có | `/xacthuc` |
| Đường dẫn quản lý sản phẩm hiện có | `/quantri/sanpham` |

**Lưu ý:** Mẫu ban đầu nêu Java 17, Spring Boot, MySQL/H2; các công nghệ đó không khớp mã nguồn hiện tại. Repository hiện cấu hình Servlet/JSP và SQL Server. Cần cập nhật bảng này nếu kiến trúc triển khai mục tiêu thay đổi.

## 2. Quy tắc nghiệp vụ mục tiêu

### 2.1. Đăng ký tài khoản

- Form đăng ký gồm: `username`, `email`, `password`, `confirmPassword`.
- `username` phải có độ dài từ **5 đến 20 ký tự**, tính cả hai đầu.
- `password` phải có ít nhất **8 ký tự** và chứa ít nhất một ký tự đặc biệt.
- `confirmPassword` phải khớp với `password`.
- Quy tắc định dạng/bắt buộc của email, tập ký tự hợp lệ của username, xử lý khoảng trắng và điều kiện trùng username/email chưa được quy định; cần được chủ sản phẩm xác nhận trước nghiệm thu.

### 2.2. Đăng nhập

- Người dùng nhập tài khoản và mật khẩu.
- Khi thông tin xác thực đúng, hệ thống tạo trạng thái đăng nhập và chuyển người dùng đến trang chính.
- Khi thông tin sai, hệ thống từ chối đăng nhập và hiển thị thông báo lỗi.
- Nội dung thông báo cụ thể, xử lý trường bỏ trống và điều hướng chính xác cần được xác nhận theo giao diện triển khai.

### 2.3. Quản lý sản phẩm (CRUD)

- **Thêm mới:**
  - Tên sản phẩm là bắt buộc và không được trùng.
  - Giá bán phải lớn hơn `0`.
  - Số lượng phải lớn hơn hoặc bằng `0`.
- **Sửa:** cập nhật sản phẩm hiện có và lưu dữ liệu hợp lệ vào cơ sở dữ liệu.
- **Xóa:** hỏi xác nhận trước khi xóa. Nếu người dùng hủy, dữ liệu phải được giữ nguyên; nếu xác nhận, sản phẩm được xóa khỏi cơ sở dữ liệu.
- Cách so sánh tên trùng (phân biệt hoa/thường, chuẩn hóa khoảng trắng), đơn vị/độ chính xác giá, kiểu số lượng và phản hồi lỗi chưa được quy định; cần xác nhận trước khi nghiệm thu.

## 3. Hiện trạng mã nguồn và khoảng cách yêu cầu

- Ứng dụng hiện dùng Servlet/JSP; đăng nhập được xử lý tại `/xacthuc` và thành công chuyển đến `/banhang/hoadon`.
- Có trang quản lý sản phẩm tại `/quantri/sanpham`, nhưng entity sản phẩm hiện có giá bán và không có trường số lượng.
- Chưa thấy luồng đăng ký trong mã nguồn hiện tại.
- Vì vậy, các quy tắc đăng ký và số lượng ở trên là **yêu cầu mục tiêu**, chưa phải khẳng định về hành vi hiện được hỗ trợ. Cần triển khai hoặc ánh xạ các chức năng/field này trước khi chạy đầy đủ test tương ứng.

## 4. Tài liệu kiểm thử liên quan

- [Kế hoạch kiểm thử](./TEST_PLAN.md)
- [Bộ test case](./TEST_CASES.md)
