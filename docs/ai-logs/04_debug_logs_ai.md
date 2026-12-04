# Y6 – AI DEBUG LOGS

## 1. Mục tiêu
Sử dụng AI để phân tích lỗi phát sinh trong quá trình kiểm thử tự động Selenium và đề xuất giải pháp khắc phục.

## 2. Thông tin dự án
- Dự án: SOF309 – AI Driven Test Automation
- Framework: Selenium WebDriver
- Ngôn ngữ: Java
- Build Tool: Maven
- Test Framework: JUnit 5
- Môi trường: GitHub Actions – Ubuntu

## 3. Mô tả lỗi

Trong quá trình kiểm thử chức năng đăng nhập, Selenium gặp lỗi liên quan đến phần tử DOM không còn thuộc tài liệu hiện tại.

Thông báo lỗi:

`StaleElementReferenceException`

Lỗi xảy ra khi trang đăng nhập thay đổi hoặc tải lại, nhưng chương trình vẫn sử dụng tham chiếu đến phần tử HTML cũ.

## 4. Phân tích của AI

AI xác định các nguyên nhân có thể gồm:
- Trang web tải lại sau khi gửi biểu mẫu.
- DOM bị thay đổi khiến tham chiếu phần tử cũ không còn hợp lệ.
- Selenium thao tác trước khi phần tử mới xuất hiện.

## 5. Giải pháp khắc phục

- Sử dụng WebDriverWait để chờ trang tải.
- Tìm lại phần tử bằng locator thay vì sử dụng tham chiếu cũ.
- Chờ phần tử hiển thị trước khi tiếp tục thao tác.
- Đồng bộ các bước kiểm thử với trạng thái thực tế của trang.

Ví dụ:

```java
WebDriverWait wait = new WebDriverWait(
    driver, Duration.ofSeconds(10)
);

WebElement username = wait.until(
    ExpectedConditions.visibilityOfElementLocated(
        By.name("ten_dang_nhap")
    )
);
```

## 6. Kết quả sau khi sửa lỗi

- LoginTest: 5 tests passed.
- CrudTest: 6 tests passed.
- Tổng cộng: 11 tests passed.
- Failures: 0.
- Errors: 0.
- Skipped: 0.
- Maven: BUILD SUCCESS.

## 7. Kết luận

AI hỗ trợ xác định nguyên nhân lỗi Selenium liên quan đến DOM thay đổi và đề xuất sử dụng WebDriverWait kết hợp tìm lại phần tử theo locator.

Sau khi áp dụng giải pháp, các bài kiểm thử Login và CRUD chạy thành công trên GitHub Actions Ubuntu.