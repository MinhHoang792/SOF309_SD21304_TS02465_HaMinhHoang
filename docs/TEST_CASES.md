# BỘ KỊCH BẢN KIỂM THỬ (TEST CASES)

Các ca dưới đây được thiết kế theo đặc tả trong [TEST_PLAN.md](./TEST_PLAN.md). `Controller` bao gồm Controller/Servlet và lớp nghiệp vụ nhận request; `UI` là kiểm thử trình duyệt. Endpoint đăng ký và tên các field chưa được đặc tả nên dùng tên logic tương ứng, sau đó ánh xạ sang route/selector thật trước khi viết automation. Các ca đều ở trạng thái **Not Run** cho đến khi được thực thi.

## 1. Dữ liệu và quy ước

- Tài khoản hợp lệ: username `qaUser05`, email `qa.user05@example.test`, password `Abcdef1!`; tạo fixture trước mỗi ca đăng nhập.
- Username biên: 4 ký tự `user`, 5 ký tự `user5`, 20 ký tự `user1234567890123456`, 21 ký tự `user12345678901234567`.
- Password biên: 7 ký tự `Abcde1!`; 8 ký tự `Abcdef1!`. Password hợp lệ luôn có ít nhất một ký tự đặc biệt.
- Sản phẩm hợp lệ: tên duy nhất `QA Tra sua <runId>`, giá `1`, số lượng `1`. Mọi giá trị/sản phẩm nhập trong test phải được dọn sau khi chạy.
- Email bắt buộc/định dạng thông dụng, dữ liệu trùng phải bị từ chối, tên chỉ có khoảng trắng là rỗng là các giả định chờ xác nhận. “Giá dương nhỏ nhất” dùng `1` theo đơn vị tiền tệ của ứng dụng do đặc tả không nêu độ chính xác thập phân.
- Với test Controller, gửi request trực tiếp để không phụ thuộc validation HTML. Với test UI, kiểm tra nội dung phản hồi/hiển thị và dữ liệu tồn tại qua danh sách hoặc DB test.

## 2. Đăng ký

| ID | Lớp | Kỹ thuật / phân vùng | Bước và dữ liệu | Kết quả mong đợi | Ưu tiên / trạng thái |
|---|---|---|---|---|---|
| REG-C-01 | Controller | EP hợp lệ | Gửi đăng ký với `user5`, email hợp lệ, password `Abcdef1!`, confirmPassword trùng | Tạo đúng một tài khoản; phản hồi thành công/điều hướng theo thiết kế; không lưu password dạng rõ | Cao / Not Run |
| REG-C-02 | Controller | BVA username = 4, dưới min | Như REG-C-01 nhưng username `user` | Validation username thất bại; không tạo tài khoản | Cao / Not Run |
| REG-C-03 | Controller | BVA username = 5, min | Như REG-C-01 với username `user5` | Username được chấp nhận; tài khoản được tạo | Cao / Not Run |
| REG-C-04 | Controller | BVA username = 20, max | Username `user1234567890123456`, dữ liệu còn lại hợp lệ | Username được chấp nhận; tài khoản được tạo | Cao / Not Run |
| REG-C-05 | Controller | BVA username = 21, trên max | Username `user12345678901234567`, dữ liệu còn lại hợp lệ | Validation username thất bại; không tạo tài khoản | Cao / Not Run |
| REG-C-06 | Controller | BVA password = 7, dưới min | Username/email hợp lệ; password và confirm đều `Abcde1!` | Validation độ dài password thất bại; không tạo tài khoản | Cao / Not Run |
| REG-C-07 | Controller | BVA password = 8, min | Password và confirm đều `Abcdef1!` | Password được chấp nhận; tài khoản được tạo | Cao / Not Run |
| REG-C-08 | Controller | EP không hợp lệ: thiếu ký tự đặc biệt | Dùng password 8+ ký tự `Abcdef12` và confirm trùng | Validation password thất bại; không tạo tài khoản | Cao / Not Run |
| REG-C-09 | Controller | EP không hợp lệ: xác nhận không khớp | Password `Abcdef1!`, confirm `Abcdef2!` | Báo lỗi xác nhận mật khẩu; không tạo tài khoản | Cao / Not Run |
| REG-C-10 | Controller | EP không hợp lệ: email sai định dạng (giả định) | Email `qa-user-at-example`, các trường khác hợp lệ | Validation email thất bại; không tạo tài khoản | Trung bình / Not Run |
| REG-C-11 | Controller | EP không hợp lệ: thiếu trường | Lần lượt bỏ trống username, email, password hoặc confirmPassword | Trường bắt buộc được báo lỗi; không tạo tài khoản | Cao / Not Run |
| REG-C-12 | Controller | EP không hợp lệ: tài khoản/email trùng (giả định) | Đăng ký lần hai với username hoặc email đã có | Từ chối trùng; không tạo bản ghi thứ hai và không thay đổi tài khoản cũ | Cao / Not Run |
| REG-U-01 | UI | Biên username 4/5/20/21 | Mở form đăng ký; lần lượt nhập bốn username biên với dữ liệu còn lại hợp lệ và submit | 4/21 bị chặn, có chỉ dẫn lỗi; 5/20 được chấp nhận; form không báo thành công cho dữ liệu biên ngoài miền | Cao / Not Run |
| REG-U-02 | UI | Biên password 7/8 và EP ký tự đặc biệt | Thử `Abcde1!`, `Abcdef1!`, `Abcdef12`; confirm khớp | 7 và không có ký tự đặc biệt bị từ chối; 8 có ký tự đặc biệt được chấp nhận | Cao / Not Run |
| REG-U-03 | UI | EP xác nhận/email | Nhập password-confirm không khớp; sau đó email sai định dạng | UI chỉ rõ trường lỗi, không báo đăng ký thành công, dữ liệu không được tạo | Cao / Not Run |
| REG-U-04 | UI | EP hợp lệ / kết quả tạo | Đăng ký với dữ liệu hợp lệ và username/email chưa tồn tại | Hiển thị phản hồi thành công/điều hướng theo thiết kế; tài khoản mới có thể đăng nhập | Cao / Not Run |
| REG-U-05 | UI | EP trùng (giả định) | Đăng ký lại username/email đã tồn tại | Hiển thị lỗi trùng dễ nhận biết; không tạo bản ghi trùng | Cao / Not Run |

## 3. Đăng nhập

| ID | Lớp | Kỹ thuật / phân vùng | Bước và dữ liệu | Kết quả mong đợi | Ưu tiên / trạng thái |
|---|---|---|---|---|---|
| AUTH-C-01 | Controller | EP hợp lệ | Gửi username/password của fixture hợp lệ | Phiên đăng nhập được thiết lập; phản hồi redirect đến trang chính đã xác định | Cao / Not Run |
| AUTH-C-02 | Controller | EP sai mật khẩu | Username hợp lệ, password `WrongPass1!` | Không tạo phiên; trả lỗi đăng nhập chung; không tiết lộ tài khoản có tồn tại hay không | Cao / Not Run |
| AUTH-C-03 | Controller | EP username không tồn tại | Username không có trong DB, password bất kỳ | Không tạo phiên; trả lỗi đăng nhập; không thay đổi DB | Cao / Not Run |
| AUTH-C-04 | Controller | EP thiếu username | Username rỗng, password bất kỳ | Từ chối request, trả lỗi phù hợp, không tạo phiên | Cao / Not Run |
| AUTH-C-05 | Controller | EP thiếu password | Username hợp lệ, password rỗng | Từ chối request, trả lỗi phù hợp, không tạo phiên | Cao / Not Run |
| AUTH-C-06 | Controller | EP khoảng trắng | Username chỉ chứa khoảng trắng hoặc password chỉ chứa khoảng trắng | Không xác thực thành công; không tạo phiên | Trung bình / Not Run |
| AUTH-U-01 | UI | Luồng hợp lệ | Mở trang đăng nhập, nhập tài khoản fixture đúng và submit | Chuyển đến trang chính; phần UI thể hiện trạng thái đã đăng nhập | Cao / Not Run |
| AUTH-U-02 | UI | EP sai thông tin | Thử sai password và username không tồn tại | Hiển thị lỗi đăng nhập; vẫn ở luồng đăng nhập; không lộ chi tiết tài khoản | Cao / Not Run |
| AUTH-U-03 | UI | EP bỏ trống | Để trống từng trường và submit; nếu browser chặn thì kiểm tra validation hiển thị | Không đăng nhập; người dùng nhận biết trường cần nhập; server cũng từ chối nếu gửi request trực tiếp | Cao / Not Run |
| AUTH-U-04 | UI | Điều hướng sau đăng nhập | Đăng nhập thành công, tải lại trang chính | Người dùng vẫn ở trạng thái đăng nhập theo thiết kế; không bị quay lại form đăng nhập bất ngờ | Trung bình / Not Run |

## 4. CRUD sản phẩm

| ID | Lớp | Kỹ thuật / phân vùng | Bước và dữ liệu | Kết quả mong đợi | Ưu tiên / trạng thái |
|---|---|---|---|---|---|
| PROD-C-01 | Controller | EP hợp lệ | Gửi tạo sản phẩm tên duy nhất, giá `1`, số lượng `1` | Tạo đúng một sản phẩm; dữ liệu đọc lại khớp request | Cao / Not Run |
| PROD-C-02 | Controller | EP không hợp lệ: tên rỗng | Tạo sản phẩm với tên `""`, giá `1`, số lượng `1` | Validation tên thất bại; không gọi lưu/không tạo bản ghi | Cao / Not Run |
| PROD-C-03 | Controller | EP không hợp lệ: tên khoảng trắng (giả định) | Tên `"   "`, giá và số lượng hợp lệ | Xem như tên rỗng và từ chối; không tạo bản ghi | Trung bình / Not Run |
| PROD-C-04 | Controller | EP không hợp lệ: tên trùng | Tạo sản phẩm bằng tên đã có, giá/số lượng hợp lệ | Từ chối trùng theo chính sách so sánh đã xác nhận; dữ liệu cũ không đổi | Cao / Not Run |
| PROD-C-05 | Controller | BVA giá = -1, âm | Tạo sản phẩm giá `-1` | Từ chối giá; không tạo bản ghi | Cao / Not Run |
| PROD-C-06 | Controller | BVA giá = 0, biên loại | Tạo sản phẩm giá `0` | Từ chối vì yêu cầu giá phải > 0; không tạo bản ghi | Cao / Not Run |
| PROD-C-07 | Controller | BVA giá = 1, dương nhỏ nhất theo dữ liệu test | Tạo sản phẩm giá `1` | Chấp nhận; giá lưu và đọc lại chính xác theo quy tắc tiền tệ | Cao / Not Run |
| PROD-C-08 | Controller | BVA số lượng = -1, dưới min | Tạo sản phẩm số lượng `-1` | Từ chối; không tạo bản ghi | Cao / Not Run |
| PROD-C-09 | Controller | BVA số lượng = 0, min | Tạo sản phẩm số lượng `0` | Chấp nhận; số lượng đọc lại bằng 0 | Cao / Not Run |
| PROD-C-10 | Controller | BVA số lượng = 1, trên min | Tạo sản phẩm số lượng `1` | Chấp nhận; số lượng đọc lại bằng 1 | Cao / Not Run |
| PROD-C-11 | Controller | EP không hợp lệ: thiếu giá/số lượng | Lần lượt bỏ trống giá hoặc số lượng; gửi giá/số lượng không parse được nếu endpoint nhận chuỗi | Request bị từ chối với lỗi validation; không tạo bản ghi, không dùng giá trị mặc định thành công | Cao / Not Run |
| PROD-C-12 | Controller | Luồng sửa hợp lệ | Giữ nguyên tên sản phẩm fixture, đổi giá/số lượng; đọc lại bản ghi | Bản ghi hiện tại được cập nhật; tên hiện tại không bị xem là trùng với chính nó; không tạo bản ghi mới | Cao / Not Run |
| PROD-C-13 | Controller | EP sửa tên trùng | Sửa một sản phẩm thành tên của sản phẩm khác | Từ chối; dữ liệu cũ của sản phẩm được sửa vẫn nguyên vẹn | Cao / Not Run |
| PROD-C-14 | Controller | Biên sửa giá/số lượng | Sửa giá thành `0`, rồi số lượng thành `-1` | Mỗi request invalid bị từ chối; dữ liệu hợp lệ trước đó không bị ghi đè | Cao / Not Run |
| PROD-C-15 | Controller | Xóa | Gửi yêu cầu xóa ID sản phẩm test | Sản phẩm không còn trong kết quả đọc; phản hồi thành công theo thiết kế | Cao / Not Run |
| PROD-U-01 | UI | EP tên bắt buộc | Để trống tên; thử thêm tên chỉ có khoảng trắng; submit | Hiển thị lỗi/validation, không báo thành công và sản phẩm không xuất hiện trong danh sách | Cao / Not Run |
| PROD-U-02 | UI | EP tên trùng | Nhập tên sản phẩm đang tồn tại và submit | Hiển thị lỗi trùng, danh sách không có bản ghi trùng | Cao / Not Run |
| PROD-U-03 | UI | BVA giá -1/0/1 | Lần lượt nhập `-1`, `0`, `1` và submit với dữ liệu khác hợp lệ | -1 và 0 bị từ chối; 1 được chấp nhận; lỗi hiển thị cạnh form, không lưu dữ liệu invalid | Cao / Not Run |
| PROD-U-04 | UI | BVA số lượng -1/0/1 | Lần lượt nhập `-1`, `0`, `1` và submit | -1 bị từ chối; 0 và 1 được chấp nhận, hiển thị đúng trong danh sách/chi tiết | Cao / Not Run |
| PROD-U-05 | UI | EP thêm hợp lệ | Thêm sản phẩm tên mới, giá `1`, số lượng `1` | Thông báo thành công; sản phẩm xuất hiện đúng tên, giá, số lượng | Cao / Not Run |
| PROD-U-06 | UI | Luồng sửa và lưu | Mở sửa sản phẩm test, đổi tên/giá/số lượng rồi lưu | Thông báo cập nhật; danh sách thể hiện dữ liệu mới, không sinh thêm sản phẩm | Cao / Not Run |
| PROD-U-07 | UI | Sửa invalid | Thử giá `0` hoặc số lượng `-1` khi sửa | Không cập nhật; dữ liệu cũ còn nguyên; UI chỉ rõ lỗi | Cao / Not Run |
| PROD-U-08 | UI | Xác nhận xóa: đồng ý | Bấm xóa, chọn **OK/Yes** trên hộp thoại xác nhận | Sản phẩm bị xóa khỏi danh sách sau phản hồi thành công | Cao / Not Run |
| PROD-U-09 | UI | Xác nhận xóa: hủy | Bấm xóa, chọn **Cancel/No** | Không gửi thao tác xóa; sản phẩm vẫn còn trong danh sách/DB | Cao / Not Run |

## 5. Hướng dẫn ghi nhận kết quả

Khi thực thi, thay `Not Run` bằng `Pass`, `Fail` hoặc `Blocked`; ghi thêm build/commit, trình duyệt, thời gian chạy và liên kết lỗi nếu có. Với `Blocked`, nêu rõ phụ thuộc chưa có (ví dụ: chưa triển khai đăng ký hoặc trường số lượng). Khi test fail, lưu request/response hoặc ảnh màn hình, nhưng không ghi password thật hay dữ liệu nhạy cảm vào log.
