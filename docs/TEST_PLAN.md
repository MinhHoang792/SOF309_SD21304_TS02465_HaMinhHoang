# KẾ HOẠCH KIỂM THỬ (TEST PLAN)

## 1. Mục tiêu

Xác minh các quy tắc đăng ký, đăng nhập và CRUD sản phẩm ở hai lớp:

- **Controller/Servlet:** kiểm tra dữ liệu đầu vào, kết quả nghiệp vụ, phản hồi/điều hướng và trạng thái lưu trữ.
- **UI:** kiểm tra biểu mẫu, ràng buộc phía trình duyệt, thông báo, xác nhận thao tác và dữ liệu được hiển thị sau khi gửi.
- Áp dụng **phân vùng tương đương (EP)** cho nhóm dữ liệu hợp lệ/không hợp lệ và **phân tích giá trị biên (BVA)** tại ranh giới username 5–20 ký tự, password tối thiểu 8 ký tự, giá > 0 và số lượng >= 0.

## 2. Cơ sở kiểm thử và giả định

Nguồn yêu cầu là `SPECIFICATIONS.md` và đặc tả được cung cấp trong yêu cầu:

- Username đăng ký dài 5–20 ký tự; email; password tối thiểu 8 ký tự và có ký tự đặc biệt; confirmPassword phải khớp password.
- Đăng nhập đúng thì vào trang chính; sai thì hiển thị lỗi.
- Sản phẩm có tên bắt buộc và không trùng, giá > 0, số lượng >= 0; sửa cập nhật dữ liệu; xóa cần xác nhận.

Các chi tiết chưa được đặc tả được giả định cho mục đích thiết kế test: email bắt buộc và phải đúng định dạng thông dụng; username/email trùng đã tồn tại phải bị từ chối; tên chỉ chứa khoảng trắng được xem là rỗng; mật khẩu phân biệt chữ hoa/thường; form UI có thể gửi yêu cầu dù validation phía client bị bỏ qua. Không tự đặt giới hạn độ dài tối đa cho email, password, tên sản phẩm, giá hoặc số lượng. Cần xác nhận các giả định này với chủ sản phẩm trước khi coi chúng là tiêu chí nghiệm thu.

**Lưu ý hiện trạng repo:** mã nguồn hiện tại là Servlet/JSP, không phải Spring Boot; đăng nhập có servlet `/xacthuc` và sản phẩm có servlet `/quantri/sanpham`. Chưa thấy chức năng đăng ký và trường số lượng trong entity/form sản phẩm. Vì vậy test case bên dưới là bộ kiểm thử mục tiêu theo đặc tả đã cung cấp; luồng đăng ký và trường tồn kho cần được triển khai hoặc ánh xạ endpoint trước khi tự động hóa. Đối với sản phẩm, không được đánh đồng `giá_bán` với số lượng.

## 3. Phạm vi

### Trong phạm vi

- Đăng ký: trường bắt buộc, phân vùng định dạng, biên độ dài username/password, xác nhận mật khẩu, trùng tài khoản/email theo giả định.
- Đăng nhập: dữ liệu hợp lệ, sai thông tin, dữ liệu thiếu; phản hồi và điều hướng.
- CRUD sản phẩm: tên rỗng/trùng/duy nhất; giá âm, 0, dương; số lượng âm, 0, dương; thêm, sửa, xóa và hủy xác nhận.
- UI desktop trình duyệt Chromium; kiểm tra chức năng và validation hiển thị.

### Ngoài phạm vi

- Kiểm thử tải/hiệu năng, kiểm thử bảo mật chuyên sâu, khả năng tương thích toàn bộ trình duyệt/thiết bị, kiểm thử email thật và tích hợp cổng thanh toán.
- Quy tắc chưa nêu trong đặc tả như độ dài tối đa/định dạng phức tạp của tên, giá trị tiền tệ tối đa, chính sách khóa tài khoản.

## 4. Chiến lược và mức kiểm thử

| Lớp | Cách kiểm thử | Trọng tâm |
|---|---|---|
| Controller/Servlet | JUnit 5; gọi trực tiếp handler hoặc lớp nghiệp vụ; giả lập request/response và DAO khi khả thi | EP/BVA, không ghi dữ liệu khi invalid, phản hồi/forward/redirect, DAO chỉ được gọi đúng nhánh |
| Tích hợp lưu trữ | Dùng DB kiểm thử cô lập hoặc repository/DAO test doubles | Kiểm tra dữ liệu được tạo/cập nhật/xóa; không để dữ liệu test ảnh hưởng lần chạy sau |
| UI | Selenium WebDriver theo Page Object Model | Form, nhập liệu, submit, lỗi/thành công, điều hướng, xác nhận xóa, dữ liệu hiển thị |

Ưu tiên kiểm tra validation ở server/controller độc lập với validation HTML để bảo đảm yêu cầu không bị vượt qua khi gửi request trực tiếp. Mỗi test tạo dữ liệu riêng, xóa/reset sau khi chạy; không sử dụng tài khoản hay dữ liệu production.

## 5. Môi trường và dữ liệu

- Java/Maven theo cấu hình dự án, trình duyệt Chromium và Selenium 4.
- URL hiện có trong ứng dụng: `http://localhost:8080`; đường dẫn/field thực tế phải được ánh xạ theo trang triển khai. Đường dẫn đăng nhập hiện có là `/xacthuc`; trang quản lý sản phẩm là `/quantri/sanpham`.
- Dùng DB/schema test; chuẩn bị tài khoản hợp lệ, tài khoản không tồn tại và sản phẩm có tên duy nhất. Xóa dữ liệu test sau mỗi test hoặc dùng transaction/fixture.
- Với test đăng ký, mỗi lần chạy dùng username/email duy nhất, ngoại trừ ca kiểm tra trùng.

## 6. Tiêu chí bắt đầu và hoàn tất

**Bắt đầu:** yêu cầu/giả định được duyệt; ứng dụng và DB test khởi động được; có dữ liệu fixture; các route và selector UI được xác định.

**Hoàn tất:** tất cả test case trong phạm vi được thực thi hoặc được ghi rõ lý do blocked; các ca bắt buộc về biên và phân vùng tương đương đều có kết quả; không còn lỗi nghiêm trọng/cao chưa xử lý; dữ liệu test được dọn. Báo cáo pass/fail theo kết quả thực tế, không dùng “100% pass” làm tiêu chí thay cho đánh giá lỗi.

## 7. Rủi ro và điểm cần xác nhận

- Thiếu đăng ký và số lượng tồn kho trong mã hiện tại có thể khiến nhóm test tương ứng chưa chạy được.
- Đặc tả chưa xác định cách chuẩn hóa khoảng trắng/chữ hoa-thường, email trùng, thông báo lỗi chính xác, tiền tệ/thang làm tròn và hành vi khi tên sản phẩm trùng sau khi trim.
- UI hiện tại cần bảo đảm thông báo lỗi có thể nhận diện được và thao tác xóa thực sự yêu cầu xác nhận; đây là tiêu chí cần kiểm chứng, không phải giả định rằng đã được đáp ứng.

## 8. Tài liệu liên quan

- Đặc tả: [SPECIFICATIONS.md](./SPECIFICATIONS.md)
- Bộ test case và dữ liệu cụ thể: [TEST_CASES.md](./TEST_CASES.md)
