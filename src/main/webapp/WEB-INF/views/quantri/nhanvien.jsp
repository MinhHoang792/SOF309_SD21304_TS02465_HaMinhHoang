<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8"/>
    <title>Quản lý nhân viên — MilkteaShop</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tailieu/css/giao_dien.css"/>
</head>
<body>
<%@ include file="/WEB-INF/views/chung/dieu_huong.jsp" %>
<div class="bo-cuc-quan-tri">
    <div class="tieu-de-trang">
        <div class="ten-trang">👤 Quản lý nhân viên</div>
    </div>

    <c:if test="${param.thanh_cong eq 'them'}"><div class="thong-bao thong-bao-thanh-cong">✅ Thêm nhân viên thành công!</div></c:if>
    <c:if test="${param.thanh_cong eq 'sua'}"><div class="thong-bao thong-bao-thanh-cong">✅ Cập nhật thành công!</div></c:if>
    <c:if test="${param.thanh_cong eq 'khoa'}"><div class="thong-bao thong-bao-canh-bao">🔒 Đã khóa tài khoản!</div></c:if>
    <c:if test="${param.thanh_cong eq 'mo_khoa'}"><div class="thong-bao thong-bao-thanh-cong">🔓 Đã mở khóa tài khoản!</div></c:if>

    <div style="display:grid;grid-template-columns:360px 1fr;gap:16px">

        <%-- FORM THÊM / SỬA --%>
        <div class="the">
            <div class="tieu-de-the">
                <c:choose>
                    <c:when test="${not empty nhanVienDangSua}">✏️ Sửa nhân viên</c:when>
                    <c:otherwise>➕ Thêm nhân viên</c:otherwise>
                </c:choose>
            </div>
            <div class="noi-dung-the">
                <form method="post" action="${pageContext.request.contextPath}/quantri/nhanvien">
                    <c:choose>
                        <c:when test="${not empty nhanVienDangSua}">
                            <input type="hidden" name="hanh_dong" value="sua"/>
                            <input type="hidden" name="ma_nguoi_dung" value="${nhanVienDangSua.maNguoiDung}"/>
                        </c:when>
                        <c:otherwise><input type="hidden" name="hanh_dong" value="them"/></c:otherwise>
                    </c:choose>

                    <c:if test="${empty nhanVienDangSua}">
                        <div class="nhom-form">
                            <label class="nhan-form">Tên đăng nhập <span style="color:red">*</span></label>
                            <input type="text" name="ten_dang_nhap" class="o-nhap" required
                                   placeholder="Chỉ dùng chữ và số"/>
                        </div>
                    </c:if>

                    <div class="nhom-form">
                        <label class="nhan-form">
                            Mật khẩu
                            <c:if test="${not empty nhanVienDangSua}">
                                <span style="color:#6b7280;font-weight:400">(để trống = giữ nguyên)</span>
                            </c:if>
                            <c:if test="${empty nhanVienDangSua}"><span style="color:red">*</span></c:if>
                        </label>
                        <input type="password" name="mat_khau" class="o-nhap"
                               ${empty nhanVienDangSua ? 'required' : ''}
                               placeholder="Nhập mật khẩu..."/>
                    </div>
                    <div class="nhom-form">
                        <label class="nhan-form">Họ tên <span style="color:red">*</span></label>
                        <input type="text" name="ho_ten" class="o-nhap"
                               value="${nhanVienDangSua.hoTen}" required
                               placeholder="Họ và tên đầy đủ"/>
                    </div>
                    <div class="nhom-form">
                        <label class="nhan-form">Số điện thoại</label>
                        <input type="text" name="so_dien_thoai" class="o-nhap"
                               value="${nhanVienDangSua.soDienThoai}"
                               placeholder="0xxxxxxxxx"/>
                    </div>
                    <div class="nhom-form">
                        <label class="nhan-form">Vai trò <span style="color:red">*</span></label>
                        <select name="vai_tro" class="o-nhap">
                            <option value="STAFF" ${'STAFF' eq nhanVienDangSua.vaiTro ? 'selected':''}>Nhân viên (STAFF)</option>
                            <option value="ADMIN" ${'ADMIN' eq nhanVienDangSua.vaiTro ? 'selected':''}>Quản lý (ADMIN)</option>
                        </select>
                    </div>
                    <c:if test="${not empty nhanVienDangSua}">
                        <div class="nhom-form">
                            <label class="nhan-form">Trạng thái</label>
                            <select name="trang_thai" class="o-nhap">
                                <option value="true"  ${nhanVienDangSua.trangThai  ? 'selected':''}>✅ Đang hoạt động</option>
                                <option value="false" ${!nhanVienDangSua.trangThai ? 'selected':''}>❌ Đã khóa</option>
                            </select>
                        </div>
                    </c:if>
                    <div style="display:flex;gap:8px">
                        <button type="submit" class="nut nut-chinh">
                            <c:choose>
                                <c:when test="${not empty nhanVienDangSua}">💾 Cập nhật</c:when>
                                <c:otherwise>➕ Thêm mới</c:otherwise>
                            </c:choose>
                        </button>
                        <c:if test="${not empty nhanVienDangSua}">
                            <a href="${pageContext.request.contextPath}/quantri/nhanvien" class="nut nut-phu">Hủy</a>
                        </c:if>
                    </div>
                </form>
            </div>
        </div>

        <%-- DANH SÁCH NHÂN VIÊN --%>
        <div class="the">
            <div class="tieu-de-the">📋 Danh sách nhân viên</div>
            <div class="noi-dung-the" style="padding:0">
                <table class="bang-du-lieu">
                    <thead>
                        <tr><th>#</th><th>Tên đăng nhập</th><th>Họ tên</th><th>SĐT</th><th>Vai trò</th><th>Trạng thái</th><th>Thao tác</th></tr>
                    </thead>
                    <tbody>
                        <c:forEach var="nv" items="${danhSachNhanVien}" varStatus="tt">
                            <tr>
                                <td>${tt.count}</td>
                                <td><strong>${nv.tenDangNhap}</strong></td>
                                <td>${nv.hoTen}</td>
                                <td>${nv.soDienThoai}</td>
                                <td><span class="nhan ${nv.admin ? 'nhan-admin' : 'nhan-staff'}">${nv.vaiTro}</span></td>
                                <td><span class="nhan ${nv.trangThai ? 'nhan-xanh' : 'nhan-do'}">${nv.trangThai ? 'Hoạt động' : 'Đã khóa'}</span></td>
                                <td>
                                    <div class="nhom-hanh-dong">
                                        <a href="${pageContext.request.contextPath}/quantri/nhanvien?hanh_dong=sua&ma=${nv.maNguoiDung}"
                                           class="nut nut-canh-bao nut-nho">✏️</a>
                                        <form method="post" action="${pageContext.request.contextPath}/quantri/nhanvien">
                                            <input type="hidden" name="ma_nguoi_dung" value="${nv.maNguoiDung}"/>
                                            <c:choose>
                                                <c:when test="${nv.trangThai}">
                                                    <input type="hidden" name="hanh_dong" value="khoa"/>
                                                    <button type="submit" class="nut nut-nguy-hiem nut-nho"
                                                            onclick="return confirm('Khóa tài khoản ${nv.hoTen}?')">🔒</button>
                                                </c:when>
                                                <c:otherwise>
                                                    <input type="hidden" name="hanh_dong" value="mo_khoa"/>
                                                    <button type="submit" class="nut nut-thanh-cong nut-nho">🔓</button>
                                                </c:otherwise>
                                            </c:choose>
                                        </form>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>
</body>
</html>
