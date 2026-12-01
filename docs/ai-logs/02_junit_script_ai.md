# 02 - MINH CHỨNG AI — UNIT TEST

## 1. Prompt sử dụng AI

> Đọc cấu trúc dự án Java và hỗ trợ xây dựng các bài kiểm thử bằng JUnit 5 cho chức năng đăng nhập Servlet và tiện ích kiểm tra sản phẩm. Sử dụng Mockito để giả lập các đối tượng phụ thuộc, áp dụng `@ParameterizedTest`, `@CsvSource` để kiểm tra nhiều trường hợp dữ liệu đầu vào và `assertThrows()` để xác minh ngoại lệ. Các bài kiểm thử cần hạn chế phụ thuộc vào cơ sở dữ liệu SQL Server.

## 2. Kết quả áp dụng

AI hỗ trợ phân tích mã nguồn và xây dựng các bài kiểm thử sau:

### 2.1. Kiểm thử giao diện đăng nhập

- Lớp kiểm thử: `LoginTest`.
- Sử dụng Selenium WebDriver.
- Kiểm tra trang đăng nhập hiển thị.
- Kiểm tra trường nhập tên đăng nhập và mật khẩu.
- Kiểm tra phản hồi khi nhập thông tin đăng nhập không hợp lệ.

### 2.2. Kiểm thử Servlet đăng nhập

- Lớp kiểm thử: `XacThucServletTest`.
- Sử dụng JUnit 5 và Mockito.
- Kiểm tra trạng thái phiên đăng nhập.
- Kiểm tra đăng xuất và xóa phiên.
- Kiểm tra trường hợp thiếu tên đăng nhập hoặc mật khẩu.
- Kiểm tra tài khoản không tồn tại và sai mật khẩu.
- Kiểm tra luồng đăng nhập thành công.
- Kiểm tra ngoại lệ `IOException` khi thực hiện forward.

### 2.3. Kiểm thử tham số hóa và ngoại lệ

- Sử dụng `@ParameterizedTest` kết hợp `@CsvSource` để kiểm tra nhiều trường hợp dữ liệu đầu vào.
- Sử dụng `assertThrows()` để xác minh Servlet truyền ngoại lệ `IOException` khi thao tác forward phát sinh lỗi.

### 2.4. Kiểm thử tiện ích sản phẩm

- Lớp kiểm thử: `KiemTraSanPhamTest`.
- Sử dụng JUnit 5 để kiểm tra các trường hợp xử lý dữ liệu sản phẩm.

## 3. Công cụ sử dụng

| Công cụ | Vai trò |
|---|---|
| JUnit 5 | Viết và chạy Unit Test |
| Mockito | Giả lập đối tượng phụ thuộc |
| Selenium WebDriver | Kiểm thử giao diện |
| Maven | Quản lý và thực thi kiểm thử |
| Visual Studio Code | Môi trường phát triển |

## 4. Kết quả xác minh

Kết quả chạy Maven gần nhất:

| Lớp kiểm thử | Số lượt |
|---|---:|
| `LoginTest` | 2 |
| `XacThucServletTest` | 11 |
| `KiemTraSanPhamTest` | 11 |
| **Tổng cộng** | **24** |

Kết quả:

- Tests run: 24
- Failures: 0
- Errors: 0
- Skipped: 0
- BUILD SUCCESS

## 5. Giới hạn kiểm thử

- Các bài kiểm thử hiện tại tập trung vào chức năng đăng nhập, xử lý Servlet và tiện ích sản phẩm.
- Các trường hợp cần truy cập cơ sở dữ liệu thật không được xem là đã kiểm thử đầy đủ nếu chưa có cấu hình hoặc đối tượng giả lập phù hợp.
- Chưa xác nhận việc áp dụng `@Timeout` trong bộ kiểm thử hiện tại.
- Không khẳng định các chức năng chưa được triển khai là đã được kiểm thử.

## 6. Kết luận

AI đã hỗ trợ phân tích mã nguồn, đề xuất trường hợp kiểm thử và xây dựng các bài kiểm thử JUnit 5, Mockito và Selenium.

Kết quả xác minh gần nhất ghi nhận 24 lượt kiểm thử thành công, không có lỗi và không có trường hợp bị bỏ qua.