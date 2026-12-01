<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8"/>
    <title>Quản lý danh mục — MilkteaShop</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tailieu/css/giao_dien.css"/>
</head>
<body>
<%@ include file="/WEB-INF/views/chung/dieu_huong.jsp" %>
<div class="bo-cuc-quan-tri">
    <div class="tieu-de-trang">
        <div class="ten-trang">📂 Quản lý danh mục</div>
    </div>

    <%-- Thông báo --%>
    <c:if test="${param.thanh_cong eq 'them'}"><div class="thong-bao thong-bao-thanh-cong">✅ Thêm danh mục thành công!</div></c:if>
    <c:if test="${param.thanh_cong eq 'sua'}"><div class="thong-bao thong-bao-thanh-cong">✅ Cập nhật danh mục thành công!</div></c:if>
    <c:if test="${param.thanh_cong eq 'xoa'}"><div class="thong-bao thong-bao-thanh-cong">✅ Xóa danh mục thành công!</div></c:if>
    <c:if test="${param.loi eq 'co_san_pham'}"><div class="thong-bao thong-bao-loi">❌ Không thể xóa! Danh mục đang có sản phẩm.</div></c:if>
    <c:if test="${not empty loi}"><div class="thong-bao thong-bao-loi">${loi}</div></c:if>

    <div style="display:grid;grid-template-columns:340px 1fr;gap:16px">

        <%-- FORM THÊM / SỬA --%>
        <div class="the">
            <div class="tieu-de-the">
                <c:choose>
                    <c:when test="${not empty danhMucDangSua}">✏️ Sửa danh mục</c:when>
                    <c:otherwise>➕ Thêm danh mục mới</c:otherwise>
                </c:choose>
            </div>
            <div class="noi-dung-the">
                <form method="post" action="${pageContext.request.contextPath}/quantri/danhmuc">
                    <c:choose>
                        <c:when test="${not empty danhMucDangSua}">
                            <input type="hidden" name="hanh_dong" value="sua"/>
                            <input type="hidden" name="ma_danh_muc" value="${danhMucDangSua.maDanhMuc}"/>
                        </c:when>
                        <c:otherwise>
                            <input type="hidden" name="hanh_dong" value="them"/>
                        </c:otherwise>
                    </c:choose>

                    <div class="nhom-form">
                        <label class="nhan-form">Tên danh mục <span style="color:red">*</span></label>
                        <input type="text" name="ten_danh_muc" class="o-nhap"
                               value="${danhMucDangSua.tenDanhMuc}"
                               placeholder="VD: Trà sữa, Trà trái cây..." required/>
                    </div>
                    <div class="nhom-form">
                        <label class="nhan-form">Mô tả</label>
                        <textarea name="mo_ta" class="o-nhap" rows="3"
                                  placeholder="Mô tả ngắn về danh mục...">${danhMucDangSua.moTa}</textarea>
                    </div>
                    <div class="nhom-form">
                        <label class="nhan-form">Trạng thái</label>
                        <select name="trang_thai" class="o-nhap">
                            <option value="true"  ${danhMucDangSua.trangThai  ? 'selected' : ''}>✅ Đang hoạt động</option>
                            <option value="false" ${!danhMucDangSua.trangThai ? 'selected' : ''}>❌ Ngừng hoạt động</option>
                        </select>
                    </div>
                    <div style="display:flex;gap:8px">
                        <button type="submit" class="nut nut-chinh">
                            <c:choose>
                                <c:when test="${not empty danhMucDangSua}">💾 Cập nhật</c:when>
                                <c:otherwise>➕ Thêm mới</c:otherwise>
                            </c:choose>
                        </button>
                        <c:if test="${not empty danhMucDangSua}">
                            <a href="${pageContext.request.contextPath}/quantri/danhmuc" class="nut nut-phu">Hủy</a>
                        </c:if>
                    </div>
                </form>
            </div>
        </div>

        <%-- DANH SÁCH DANH MỤC --%>
        <div class="the">
            <div class="tieu-de-the">
                📋 Danh sách danh mục
                <span style="color:#6b7280;font-size:12px;font-weight:400">${danhSachDanhMuc.size()} danh mục</span>
            </div>
            <div class="noi-dung-the" style="padding:0">
                <table class="bang-du-lieu">
                    <thead>
                        <tr><th>#</th><th>Tên danh mục</th><th>Mô tả</th><th>Trạng thái</th><th>Thao tác</th></tr>
                    </thead>
                    <tbody>
                        <c:forEach var="dm" items="${danhSachDanhMuc}" varStatus="tt">
                            <tr>
                                <td>${tt.count}</td>
                                <td><strong>${dm.tenDanhMuc}</strong></td>
                                <td style="color:#6b7280">${dm.moTa}</td>
                                <td>
                                    <span class="nhan ${dm.trangThai ? 'nhan-xanh' : 'nhan-do'}">
                                        ${dm.trangThai ? 'Hoạt động' : 'Ngừng'}
                                    </span>
                                </td>
                                <td>
                                    <div class="nhom-hanh-dong">
                                        <a href="${pageContext.request.contextPath}/quantri/danhmuc?hanh_dong=sua&ma=${dm.maDanhMuc}"
                                           class="nut nut-canh-bao nut-nho">✏️ Sửa</a>
                                        <form method="post" action="${pageContext.request.contextPath}/quantri/danhmuc"
                                              onsubmit="return confirm('Xóa danh mục ${dm.tenDanhMuc}?')">
                                            <input type="hidden" name="hanh_dong" value="xoa"/>
                                            <input type="hidden" name="ma_danh_muc" value="${dm.maDanhMuc}"/>
                                            <button type="submit" class="nut nut-nguy-hiem nut-nho">🗑 Xóa</button>
                                        </form>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty danhSachDanhMuc}">
                            <tr><td colspan="5" style="text-align:center;color:#9ca3af;padding:30px">Chưa có danh mục nào</td></tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>
</body>
</html>
