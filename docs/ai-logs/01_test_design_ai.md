# 01 - TEST DESIGN AI

## 1. Thông tin chung

- **Tên dự án:** SOF309 - Kiểm thử nâng cao cùng AI
- **Ngôn ngữ:** Java
- **Công cụ quản lý:** Maven
- **Framework kiểm thử:** JUnit 5
- **Thư viện Mock:** Mockito
- **Công cụ kiểm thử giao diện:** Selenium WebDriver
- **IDE:** Visual Studio Code
- **Đối tượng kiểm thử:** Chức năng đăng nhập, xử lý Servlet và tiện ích kiểm tra sản phẩm.

## 2. Mục tiêu kiểm thử

- Kiểm tra khả năng hiển thị trang đăng nhập.
- Kiểm tra xử lý thông tin đăng nhập không hợp lệ.
- Kiểm tra luồng đăng nhập thành công.
- Kiểm tra trạng thái phiên đăng nhập và đăng xuất.
- Kiểm tra dữ liệu đầu vào không hợp lệ.
- Kiểm tra khả năng xử lý ngoại lệ IOException.
- Kiểm tra các trường hợp xử lý dữ liệu sản phẩm.

## 3. Công cụ và thư viện

| Công cụ | Mục đích |
|---|---|
| Java | Ngôn ngữ lập trình |
| Maven | Quản lý dependency và thực thi kiểm thử |
| JUnit 5 | Viết và thực thi Unit Test |
| Mockito | Mock đối tượng và giả lập hành vi |
| Selenium WebDriver | Kiểm thử giao diện trình duyệt |
| Visual Studio Code | Môi trường phát triển |

## 4. Phương pháp thiết kế kiểm thử

### 4.1. Kiểm thử giao diện đăng nhập

Sử dụng Selenium WebDriver để kiểm tra:

- Trang đăng nhập được hiển thị.
- Tiêu đề trang đăng nhập tồn tại.
- Trường tên đăng nhập và mật khẩu hoạt động.
- Nút đăng nhập tồn tại.
- Hệ thống hiển thị thông báo khi đăng nhập sai.

Lớp kiểm thử: `LoginTest`.

### 4.2. Kiểm thử Servlet đăng nhập

Sử dụng JUnit 5 kết hợp Mockito để kiểm tra:

- Người dùng chưa đăng nhập.
- Người dùng đã đăng nhập.
- Đăng xuất và xóa phiên đăng nhập.
- Thiếu tên đăng nhập hoặc mật khẩu.
- Tài khoản không tồn tại.
- Sai mật khẩu.
- Đăng nhập thành công.
- Chuyển tiếp đến trang đăng nhập khi dữ liệu không hợp lệ.

Lớp kiểm thử: `XacThucServletTest`.

### 4.3. Kiểm thử tham số hóa

Sử dụng `@ParameterizedTest` kết hợp `@CsvSource` để kiểm tra nhiều trường hợp dữ liệu đầu vào trong cùng một phương thức.

Các trường hợp được kiểm tra bao gồm tên đăng nhập hoặc mật khẩu bị bỏ trống, chỉ chứa khoảng trắng.

### 4.4. Kiểm thử ngoại lệ

Sử dụng `assertThrows()` để xác nhận Servlet truyền ngoại lệ `IOException` khi thao tác `RequestDispatcher.forward()` phát sinh lỗi.

Phương pháp này giúp xác minh hành vi xử lý ngoại lệ của Servlet.

### 4.5. Kiểm thử tiện ích sản phẩm

Sử dụng JUnit 5 để kiểm tra các trường hợp xử lý dữ liệu sản phẩm trong lớp `KiemTraSanPhamTest`.

### 4.6. Phương pháp tổ chức test

Các bài kiểm thử được tổ chức theo mô hình:

- **Arrange:** Chuẩn bị dữ liệu và đối tượng giả lập.
- **Act:** Thực hiện phương thức cần kiểm thử.
- **Assert:** Kiểm tra kết quả mong đợi.

Mockito được sử dụng để cô lập các phụ thuộc trong những bài kiểm thử phù hợp, hạn chế phụ thuộc vào cơ sở dữ liệu thật.

## 5. Kết quả thực thi kiểm thử

Kết quả chạy Maven gần nhất:

| Bộ kiểm thử | Số lượt |
|---|---:|
| LoginTest | 2 |
| XacThucServletTest | 11 |
| KiemTraSanPhamTest | 11 |
| **Tổng cộng** | **24** |

Kết quả:

- Tests run: 24
- Failures: 0
- Errors: 0
- Skipped: 0
- Build status: BUILD SUCCESS

## 6. Phạm vi và giới hạn

- Các bài kiểm thử hiện tại tập trung vào đăng nhập, xử lý Servlet và tiện ích kiểm tra sản phẩm.
- Selenium kiểm tra giao diện đăng nhập thông qua trình duyệt.
- Mockito được sử dụng để giả lập các phụ thuộc trong Unit Test.
- Kết quả kiểm thử không đồng nghĩa với việc toàn bộ ứng dụng đã được kiểm thử hết mọi tình huống.
- Các chức năng chưa có trong phạm vi kiểm thử không được xem là đã xác minh.

## 7. Kết luận

Dự án hiện có 24 lượt kiểm thử được thực thi thành công, không có lỗi và không có trường hợp bị bỏ qua.

JUnit 5, Mockito và Selenium WebDriver được sử dụng để kiểm thử các thành phần của ứng dụng. Các kỹ thuật kiểm thử tham số hóa với `@ParameterizedTest`, `@CsvSource` và kiểm thử ngoại lệ bằng `assertThrows()` đã được áp dụng.