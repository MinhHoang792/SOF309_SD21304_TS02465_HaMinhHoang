<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8"/>
    <title>Quản lý thông báo — MilkteaShop</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tailieu/css/giao_dien.css"/>
</head>
<body>
<%@ include file="/WEB-INF/views/chung/dieu_huong.jsp" %>
<div class="bo-cuc-quan-tri">
    <div class="tieu-de-trang">
        <div class="ten-trang">🔔 Quản lý thông báo</div>
    </div>

    <c:if test="${param.thanh_cong eq 'them'}"><div class="thong-bao thong-bao-thanh-cong">✅ Đã thêm thông báo!</div></c:if>
    <c:if test="${param.thanh_cong eq 'sua'}"><div class="thong-bao thong-bao-thanh-cong">✅ Đã cập nhật thông báo!</div></c:if>
    <c:if test="${param.thanh_cong eq 'xoa'}"><div class="thong-bao thong-bao-thanh-cong">✅ Đã xóa thông báo!</div></c:if>

    <div style="display:grid;grid-template-columns:380px 1fr;gap:16px">

        <%-- FORM THÊM / SỬA --%>
        <div class="the">
            <div class="tieu-de-the">
                <c:choose>
                    <c:when test="${not empty thongBaoDangSua}">✏️ Sửa thông báo</c:when>
                    <c:otherwise>➕ Thêm thông báo mới</c:otherwise>
                </c:choose>
            </div>
            <div class="noi-dung-the">
                <form method="post" action="${pageContext.request.contextPath}/quantri/thongbao">
                    <c:choose>
                        <c:when test="${not empty thongBaoDangSua}">
                            <input type="hidden" name="hanh_dong" value="sua"/>
                            <input type="hidden" name="ma_thong_bao" value="${thongBaoDangSua.maThongBao}"/>
                        </c:when>
                        <c:otherwise>
                            <input type="hidden" name="hanh_dong" value="them"/>
                        </c:otherwise>
                    </c:choose>

                    <div class="nhom-form">
                        <label class="nhan-form">Tiêu đề <span style="color:red">*</span></label>
                        <input type="text" name="tieu_de" class="o-nhap"
                               value="${thongBaoDangSua.tieuDe}"
                               placeholder="Nhập tiêu đề thông báo..." required/>
                    </div>
                    <div class="nhom-form">
                        <label class="nhan-form">Nội dung <span style="color:red">*</span></label>
                        <textarea name="noi_dung" class="o-nhap" rows="5"
                                  placeholder="Nhập nội dung thông báo..." required>${thongBaoDangSua.noiDung}</textarea>
                    </div>
                    <div style="display:flex;gap:8px">
                        <button type="submit" class="nut nut-chinh">
                            <c:choose>
                                <c:when test="${not empty thongBaoDangSua}">💾 Cập nhật</c:when>
                                <c:otherwise>📢 Đăng thông báo</c:otherwise>
                            </c:choose>
                        </button>
                        <c:if test="${not empty thongBaoDangSua}">
                            <a href="${pageContext.request.contextPath}/quantri/thongbao" class="nut nut-phu">Hủy</a>
                        </c:if>
                    </div>
                </form>
            </div>
        </div>

        <%-- DANH SÁCH THÔNG BÁO --%>
        <div class="the">
            <div class="tieu-de-the">
                📋 Danh sách thông báo
                <span style="color:#6b7280;font-size:12px;font-weight:400">${danhSachThongBao.size()} thông báo</span>
            </div>
            <div class="noi-dung-the" style="padding:0">
                <c:choose>
                    <c:when test="${empty danhSachThongBao}">
                        <p style="text-align:center;color:#9ca3af;padding:30px">Chưa có thông báo nào</p>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="tb" items="${danhSachThongBao}">
                            <div style="padding:16px;border-bottom:1px solid var(--vien);
                                        ${!tb.daDoc ? 'background:#f0fdf4;border-left:4px solid var(--xanh-dam)' : ''}">
                                <div style="display:flex;justify-content:space-between;align-items:flex-start">
                                    <div style="flex:1">
                                        <div style="font-weight:700;font-size:14px;margin-bottom:6px">
                                            <c:if test="${!tb.daDoc}">
                                                <span style="background:#ef4444;color:#fff;font-size:10px;
                                                             padding:2px 6px;border-radius:10px;margin-right:6px">MỚI</span>
                                            </c:if>
                                            ${tb.tieuDe}
                                        </div>
                                        <div style="color:#374151;font-size:13px;margin-bottom:8px;
                                                    white-space:pre-wrap">${tb.noiDung}</div>
                                        <div style="color:#9ca3af;font-size:11px">
                                            🕐 <fmt:formatDate value="${tb.ngayTao}" pattern="dd/MM/yyyy HH:mm"/>
                                        </div>
                                    </div>
                                    <div style="display:flex;gap:6px;margin-left:12px;flex-shrink:0">
                                        <a href="${pageContext.request.contextPath}/quantri/thongbao?hanh_dong=sua&ma=${tb.maThongBao}"
                                           class="nut nut-canh-bao nut-nho">✏️</a>
                                        <form method="post" action="${pageContext.request.contextPath}/quantri/thongbao"
                                              onsubmit="return confirm('Xóa thông báo này?')">
                                            <input type="hidden" name="hanh_dong" value="xoa"/>
                                            <input type="hidden" name="ma_thong_bao" value="${tb.maThongBao}"/>
                                            <button type="submit" class="nut nut-nguy-hiem nut-nho">🗑</button>
                                        </form>
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
</div>
</body>
</html>
