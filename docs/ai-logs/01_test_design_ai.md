# Y3 – Unit Test Controller cho MilkTeaShop

## 1. Mục tiêu
Xây dựng Unit Test cho hai Controller:
- AuthController: kiểm thử chức năng đăng nhập.
- ProductController: kiểm thử chức năng thêm sản phẩm.

## 2. Công cụ
- Java 21
- JUnit 5.10.2
- Maven
- Visual Studio Code

## 3. Kỹ thuật kiểm thử
- @Test
- @ParameterizedTest
- @CsvSource
- assertThrows()
- assertTrue()
- assertFalse()

## 4. Kết quả kiểm thử

| Test Class | Tests run | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|
| ControllerTest1 | 6 | 0 | 0 | 0 |
| ControllerTest2 | 8 | 0 | 0 | 0 |
| **Total** | **14** | **0** | **0** | **0** |

Trạng thái: BUILD SUCCESS.

## 5. Kết luận
Hai lớp kiểm thử ControllerTest1 và ControllerTest2 đã chạy thành công với 14 lượt kiểm thử. Không có test thất bại hoặc lỗi.

Các trường hợp kiểm thử bao gồm dữ liệu hợp lệ, dữ liệu không hợp lệ và ngoại lệ nghiệp vụ.
