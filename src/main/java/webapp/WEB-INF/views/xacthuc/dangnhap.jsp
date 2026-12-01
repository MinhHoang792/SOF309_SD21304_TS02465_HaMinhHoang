<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <title>Đăng nhập — MilkteaShop</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tailieu/css/giao_dien.css"/>
</head>
<body>
<div class="nen-dang-nhap">
    <div class="hop-dang-nhap">

        <%-- Logo và tiêu đề --%>
        <div class="logo-dang-nhap">🧋</div>
        <div class="tieu-de-dang-nhap">MilkteaShop POS</div>
        <div class="phu-de-dang-nhap">Hệ thống quản lý bán hàng tại quán</div>

        <%-- Thông báo lỗi --%>
        <c:if test="${not empty loi}">
            <div class="thong-bao thong-bao-loi">${loi}</div>
        </c:if>

        <%-- Thông báo đăng xuất thành công --%>
        <c:if test="${param.thong_bao eq 'dangxuat'}">
            <div class="thong-bao thong-bao-thanh-cong">✅ Đã đăng xuất thành công!</div>
        </c:if>

        <%-- Form đăng nhập --%>
        <form method="post" action="${pageContext.request.contextPath}/xacthuc">
            <input type="hidden" name="hanh_dong" value="dangnhap"/>

            <div class="nhom-form">
                <label class="nhan-form">Tên đăng nhập</label>
                <input type="text" name="ten_dang_nhap" class="o-nhap"
                       placeholder="Nhập tên đăng nhập..."
                       value="${param.ten_dang_nhap}"
                       required autofocus/>
            </div>

            <div class="nhom-form">
                <label class="nhan-form">Mật khẩu</label>
                <input type="password" name="mat_khau" class="o-nhap"
                       placeholder="Nhập mật khẩu..."
                       required/>
            </div>

            <button type="submit" class="nut nut-chinh nut-rong"
                    style="margin-top:10px;padding:11px">
                🔐 Đăng nhập
            </button>
        </form>

        <p style="text-align:center;color:#9ca3af;font-size:11px;margin-top:24px">
            MilkteaShop POS v2.0 — Xanh lá tươi mát 🍃
        </p>
    </div>
</div>
</body>
</html>
