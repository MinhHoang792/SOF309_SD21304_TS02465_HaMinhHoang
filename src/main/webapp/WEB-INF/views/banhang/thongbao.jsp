<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8"/>
    <title>Thông báo — MilkteaShop</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tailieu/css/giao_dien.css"/>
</head>
<body>
<%@ include file="/WEB-INF/views/chung/dieu_huong.jsp" %>
<div class="bo-cuc-quan-tri">
    <div class="tieu-de-trang">
        <div class="ten-trang">🔔 Thông báo</div>
    </div>

    <div class="the">
        <div class="tieu-de-the">
            📢 Thông báo từ quản lý
            <span style="color:#6b7280;font-size:12px;font-weight:400">
                ${danhSachThongBao.size()} thông báo
            </span>
        </div>
        <div class="noi-dung-the" style="padding:0">
            <c:choose>
                <c:when test="${empty danhSachThongBao}">
                    <p style="text-align:center;color:#9ca3af;padding:40px">
                        Không có thông báo nào 🎉
                    </p>
                </c:when>
                <c:otherwise>
                    <c:forEach var="tb" items="${danhSachThongBao}">
                        <div style="padding:20px 24px;border-bottom:1px solid var(--vien);
                                    ${!tb.daDoc ? 'background:#f0fdf4;border-left:4px solid var(--xanh-dam)' : ''}">
                            <div style="display:flex;align-items:center;gap:10px;margin-bottom:8px">
                                <c:if test="${!tb.daDoc}">
                                    <span style="background:#ef4444;color:#fff;font-size:10px;
                                                 padding:3px 8px;border-radius:10px;font-weight:700">
                                        🔴 MỚI
                                    </span>
                                </c:if>
                                <span style="font-weight:700;font-size:15px">${tb.tieuDe}</span>
                            </div>
                            <div style="color:#374151;font-size:14px;line-height:1.6;
                                        white-space:pre-wrap;margin-bottom:10px">
                                ${tb.noiDung}
                            </div>
                            <div style="color:#9ca3af;font-size:12px">
                                🕐 <fmt:formatDate value="${tb.ngayTao}" pattern="dd/MM/yyyy HH:mm"/>
                            </div>
                        </div>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</div>
</body>
</html>
