<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8"/>
    <title>Quản lý sản phẩm — MilkteaShop</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tailieu/css/giao_dien.css"/>
</head>
<body>
<%@ include file="/WEB-INF/views/chung/dieu_huong.jsp" %>
<div class="bo-cuc-quan-tri">
    <div class="tieu-de-trang">
        <div class="ten-trang">🧋 Quản lý sản phẩm</div>
    </div>

    <c:if test="${param.thanh_cong eq 'them'}"><div class="thong-bao thong-bao-thanh-cong">✅ Thêm sản phẩm thành công!</div></c:if>
    <c:if test="${param.thanh_cong eq 'sua'}"><div class="thong-bao thong-bao-thanh-cong">✅ Cập nhật thành công!</div></c:if>
    <c:if test="${param.thanh_cong eq 'xoa'}"><div class="thong-bao thong-bao-thanh-cong">✅ Xóa thành công!</div></c:if>

    <div style="display:grid;grid-template-columns:360px 1fr;gap:16px">

        <%-- FORM THÊM / SỬA --%>
        <div class="the">
            <div class="tieu-de-the">
                <c:choose>
                    <c:when test="${not empty sanPhamDangSua}">✏️ Sửa sản phẩm</c:when>
                    <c:otherwise>➕ Thêm sản phẩm mới</c:otherwise>
                </c:choose>
            </div>
            <div class="noi-dung-the">
                <form method="post" action="${pageContext.request.contextPath}/quantri/sanpham">
                    <c:choose>
                        <c:when test="${not empty sanPhamDangSua}">
                            <input type="hidden" name="hanh_dong" value="sua"/>
                            <input type="hidden" name="ma_san_pham" value="${sanPhamDangSua.maSanPham}"/>
                        </c:when>
                        <c:otherwise><input type="hidden" name="hanh_dong" value="them"/></c:otherwise>
                    </c:choose>

                    <div class="nhom-form">
                        <label class="nhan-form">Danh mục <span style="color:red">*</span></label>
                        <select name="ma_danh_muc" class="o-nhap" required>
                            <option value="">-- Chọn danh mục --</option>
                            <c:forEach var="dm" items="${danhSachDanhMuc}">
                                <option value="${dm.maDanhMuc}"
                                    ${sanPhamDangSua.maDanhMuc eq dm.maDanhMuc ? 'selected' : ''}>
                                    ${dm.tenDanhMuc}
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="nhom-form">
                        <label class="nhan-form">Tên sản phẩm <span style="color:red">*</span></label>
                        <input type="text" name="ten_san_pham" class="o-nhap"
                               value="${sanPhamDangSua.tenSanPham}" required
                               placeholder="VD: Trà sữa truyền thống"/>
                    </div>
                    <div class="nhom-form">
                        <label class="nhan-form">Giá bán (VNĐ) <span style="color:red">*</span></label>
                        <input type="number" name="gia_ban" class="o-nhap"
                               value="${sanPhamDangSua.giaBan}" required min="0" step="500"
                               placeholder="VD: 35000"/>
                    </div>
                    <div class="nhom-form">
                        <label class="nhan-form">Tên file hình ảnh</label>
                        <input type="text" name="hinh_anh" class="o-nhap"
                               value="${sanPhamDangSua.hinhAnh}"
                               placeholder="VD: tra_sua.png"/>
                    </div>
                    <div class="nhom-form">
                        <label class="nhan-form">Mô tả</label>
                        <textarea name="mo_ta" class="o-nhap" rows="2"
                                  placeholder="Mô tả sản phẩm...">${sanPhamDangSua.moTa}</textarea>
                    </div>
                    <div class="nhom-form">
                        <label class="nhan-form">Trạng thái</label>
                        <select name="trang_thai" class="o-nhap">
                            <option value="true"  ${sanPhamDangSua.trangThai  ? 'selected':'  '}>✅ Đang bán</option>
                            <option value="false" ${!sanPhamDangSua.trangThai ? 'selected':''}>❌ Ngừng bán</option>
                        </select>
                    </div>
                    <div style="display:flex;gap:8px">
                        <button type="submit" class="nut nut-chinh">
                            <c:choose>
                                <c:when test="${not empty sanPhamDangSua}">💾 Cập nhật</c:when>
                                <c:otherwise>➕ Thêm mới</c:otherwise>
                            </c:choose>
                        </button>
                        <c:if test="${not empty sanPhamDangSua}">
                            <a href="${pageContext.request.contextPath}/quantri/sanpham" class="nut nut-phu">Hủy</a>
                        </c:if>
                    </div>
                </form>
            </div>
        </div>

        <%-- DANH SÁCH SẢN PHẨM --%>
        <div class="the">
            <div class="tieu-de-the">
                📋 Danh sách sản phẩm
                <span style="color:#6b7280;font-size:12px;font-weight:400">${danhSachSanPham.size()} sản phẩm</span>
            </div>
            <div class="noi-dung-the" style="padding:0">
                <table class="bang-du-lieu">
                    <thead>
                        <tr><th>#</th><th>Tên sản phẩm</th><th>Danh mục</th><th>Giá</th><th>Trạng thái</th><th>Thao tác</th></tr>
                    </thead>
                    <tbody>
                        <c:forEach var="sp" items="${danhSachSanPham}" varStatus="tt">
                            <tr>
                                <td>${tt.count}</td>
                                <td><strong>${sp.tenSanPham}</strong></td>
                                <td>
                                    <c:forEach var="dm" items="${danhSachDanhMuc}">
                                        <c:if test="${dm.maDanhMuc eq sp.maDanhMuc}">${dm.tenDanhMuc}</c:if>
                                    </c:forEach>
                                </td>
                                <td style="font-weight:700;color:var(--xanh-dam)">
                                    <fmt:formatNumber value="${sp.giaBan}" type="number"/>đ
                                </td>
                                <td>
                                    <span class="nhan ${sp.trangThai ? 'nhan-xanh' : 'nhan-do'}">
                                        ${sp.trangThai ? 'Đang bán' : 'Ngừng bán'}
                                    </span>
                                </td>
                                <td>
                                    <div class="nhom-hanh-dong">
                                        <a href="${pageContext.request.contextPath}/quantri/sanpham?hanh_dong=sua&ma=${sp.maSanPham}"
                                           class="nut nut-canh-bao nut-nho">✏️</a>
                                        <form method="post" action="${pageContext.request.contextPath}/quantri/sanpham"
                                              onsubmit="return confirm('Xóa sản phẩm ${sp.tenSanPham}?')">
                                            <input type="hidden" name="hanh_dong" value="xoa"/>
                                            <input type="hidden" name="ma_san_pham" value="${sp.maSanPham}"/>
                                            <button type="submit" class="nut nut-nguy-hiem nut-nho">🗑</button>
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
