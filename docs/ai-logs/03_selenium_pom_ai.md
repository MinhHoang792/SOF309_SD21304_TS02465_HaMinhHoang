
# Y4 P2 - Selenium POM và TestNG Framework

## 1. Mục tiêu
- Nâng cấp kiểm thử tự động từ JUnit sang TestNG.
- Áp dụng Page Object Model (POM).
- Sử dụng TestNG Groups và dependsOnMethods.
- Sử dụng DataProvider để kiểm thử nhiều tài khoản.
- Tự động chụp ảnh khi test thất bại bằng ITestListener.

## 2. Công nghệ sử dụng
- Java 27
- Maven
- Selenium 4.20.0
- TestNG 7.10.2
- ChromeDriver
- Apache Tomcat 10.1

## 3. Các chức năng đã triển khai

### 3.1. TestNG Framework
- Tạo file testng.xml.
- Cấu hình Maven Profile: testng.
- Chạy kiểm thử bằng lệnh: mvn clean test -Ptestng.

### 3.2. TestNG Groups
- Sử dụng groups = {"smoke"}.
- Phân nhóm các test đăng nhập quan trọng.

### 3.3. dependsOnMethods
- Kiểm tra form đăng nhập trước.
- Kiểm tra đăng nhập thành công sau khi test form hoàn thành.

### 3.4. DataProvider
Kiểm thử nhiều trường hợp:
- admin / 123456: đăng nhập thành công.
- user_khong_ton_tai / 123456: đăng nhập thất bại.
- admin / sai_mat_khau: đăng nhập thất bại.

### 3.5. ScreenshotListener
- Triển khai ITestListener.
- Sử dụng onTestFailure().
- Tự động chụp ảnh màn hình khi test thất bại.
- Lưu ảnh PNG vào thư mục screenshots/.

## 4. Kết quả kiểm thử

Lệnh chạy:

mvn clean test -Ptestng

Kết quả:
- Tests run: 5
- Failures: 0
- Errors: 0
- Skipped: 0
- BUILD SUCCESS

Đã kiểm tra ScreenshotListener bằng một test thất bại có chủ đích.
Listener hoạt động và tạo được ảnh PNG trong thư mục screenshots/.

## 5. Kết luận
Đã hoàn thành nâng cấp TestNG Framework, áp dụng DataProvider,
Groups, dependsOnMethods và tự động chụp ảnh khi kiểm thử thất bại.
