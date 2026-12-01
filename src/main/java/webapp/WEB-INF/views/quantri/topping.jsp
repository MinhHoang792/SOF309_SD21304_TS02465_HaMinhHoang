<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8"/>
    <title>Quản lý topping — MilkteaShop</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tailieu/css/giao_dien.css"/>
</head>
<body>
<%@ include file="/WEB-INF/views/chung/dieu_huong.jsp" %>
<div class="bo-cuc-quan-tri">
    <div class="tieu-de-trang">
        <div class="ten-trang">🧁 Quản lý Topping</div>
    </div>

    <c:if test="${param.thanh_cong eq 'them'}"><div class="thong-bao thong-bao-thanh-cong">✅ Thêm topping thành công!</div></c:if>
    <c:if test="${param.thanh_cong eq 'sua'}"><div class="thong-bao thong-bao-thanh-cong">✅ Cập nhật thành công!</div></c:if>
    <c:if test="${param.thanh_cong eq 'xoa'}"><div class="thong-bao thong-bao-thanh-cong">✅ Xóa thành công!</div></c:if>

    <div style="display:grid;grid-template-columns:320px 1fr;gap:16px">

        <%-- FORM --%>
        <div class="the">
            <div class="tieu-de-the">
                <c:choose>
                    <c:when test="${not empty toppingDangSua}">✏️ Sửa topping</c:when>
                    <c:otherwise>➕ Thêm topping mới</c:otherwise>
                </c:choose>
            </div>
            <div class="noi-dung-the">
                <form method="post" action="${pageContext.request.contextPath}/quantri/topping">
                    <c:choose>
                        <c:when test="${not empty toppingDangSua}">
                            <input type="hidden" name="hanh_dong" value="sua"/>
                            <input type="hidden" name="ma_topping" value="${toppingDangSua.maTopping}"/>
                        </c:when>
                        <c:otherwise><input type="hidden" name="hanh_dong" value="them"/></c:otherwise>
                    </c:choose>

                    <div class="nhom-form">
                        <label class="nhan-form">Tên topping <span style="color:red">*</span></label>
                        <input type="text" name="ten_topping" class="o-nhap"
                               value="${toppingDangSua.tenTopping}" required
                               placeholder="VD: Trân châu đen"/>
                    </div>
                    <div class="nhom-form">
                        <label class="nhan-form">Giá (VNĐ) <span style="color:red">*</span></label>
                        <input type="number" name="gia" class="o-nhap"
                               value="${toppingDangSua.gia}" required min="0" step="500"/>
                    </div>
                    <div class="nhom-form">
                        <label class="nhan-form">Trạng thái</label>
                        <select name="trang_thai" class="o-nhap">
                            <option value="true"  ${toppingDangSua.trangThai  ? 'selected':''}>✅ Còn phục vụ</option>
                            <option value="false" ${!toppingDangSua.trangThai ? 'selected':''}>❌ Hết</option>
                        </select>
                    </div>
                    <div style="display:flex;gap:8px">
                        <button type="submit" class="nut nut-chinh">
                            <c:choose>
                                <c:when test="${not empty toppingDangSua}">💾 Cập nhật</c:when>
                                <c:otherwise>➕ Thêm mới</c:otherwise>
                            </c:choose>
                        </button>
                        <c:if test="${not empty toppingDangSua}">
                            <a href="${pageContext.request.contextPath}/quantri/topping" class="nut nut-phu">Hủy</a>
                        </c:if>
                    </div>
                </form>
            </div>
        </div>

        <%-- DANH SÁCH TOPPING --%>
        <div class="the">
            <div class="tieu-de-the">📋 Danh sách topping</div>
            <div class="noi-dung-the" style="padding:0">
                <table class="bang-du-lieu">
                    <thead>
                        <tr><th>#</th><th>Tên topping</th><th>Giá</th><th>Trạng thái</th><th>Thao tác</th></tr>
                    </thead>
                    <tbody>
                        <c:forEach var="tp" items="${danhSachTopping}" varStatus="tt">
                            <tr>
                                <td>${tt.count}</td>
                                <td><strong>${tp.tenTopping}</strong></td>
                                <td style="font-weight:700;color:var(--xanh-dam)">
                                    <fmt:formatNumber value="${tp.gia}" type="number"/>đ
                                </td>
                                <td>
                                    <span class="nhan ${tp.trangThai ? 'nhan-xanh' : 'nhan-do'}">
                                        ${tp.trangThai ? 'Còn' : 'Hết'}
                                    </span>
                                </td>
                                <td>
                                    <div class="nhom-hanh-dong">
                                        <a href="${pageContext.request.contextPath}/quantri/topping?hanh_dong=sua&ma=${tp.maTopping}"
                                           class="nut nut-canh-bao nut-nho">✏️</a>
                                        <form method="post" action="${pageContext.request.contextPath}/quantri/topping"
                                              onsubmit="return confirm('Xóa topping ${tp.tenTopping}?')">
                                            <input type="hidden" name="hanh_dong" value="xoa"/>
                                            <input type="hidden" name="ma_topping" value="${tp.maTopping}"/>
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