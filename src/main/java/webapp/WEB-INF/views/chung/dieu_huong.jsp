<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Thanh điều hướng — có tích hợp badge thông báo chưa đọc --%>
<%@ page import="dao.ThongBaoDAO" %>
<%
    dao.ThongBaoDAO tbDAO = new dao.ThongBaoDAO();
    int soThongBaoChuaDoc = tbDAO.demChuaDoc();
    request.setAttribute("soThongBaoChuaDoc", soThongBaoChuaDoc);
%>
<style>
.badge-thong-bao {
    position: absolute; top: -6px; right: -6px;
    background: #ef4444; color: #fff;
    font-size: 10px; font-weight: 700;
    min-width: 18px; height: 18px;
    border-radius: 9px; display: flex;
    align-items: center; justify-content: center;
    padding: 0 4px;
    animation: nhap-nhay 1s infinite;
}
@keyframes nhap-nhay {
    0%,100% { opacity: 1; transform: scale(1); }
    50%      { opacity: 0.5; transform: scale(1.2); }
}
.nut-thong-bao { position: relative; display: inline-flex; }
</style>

<nav class="thanh-dieu-huong">
    <div class="ten-he-thong">🧋 MilkteaShop POS</div>
    <div class="menu-dieu-huong">

        <%-- Menu bán hàng --%>
        <a href="${pageContext.request.contextPath}/banhang/hoadon"
           class="${pageContext.request.servletPath.contains('/banhang/hoadon') ? 'dang-chon' : ''}">
            🛒 Bán hàng
        </a>
        <a href="${pageContext.request.contextPath}/banhang/lichsu"
           class="${pageContext.request.servletPath.contains('/lichsu') ? 'dang-chon' : ''}">
            📋 Lịch sử
        </a>

        <%-- Thông báo cho NHÂN VIÊN (có badge chớp đỏ) --%>
        <c:if test="${!sessionScope.NGUOI_DUNG_DANG_NHAP.admin}">
            <a href="${pageContext.request.contextPath}/banhang/thongbao"
               class="nut-thong-bao ${pageContext.request.servletPath.contains('/banhang/thongbao') ? 'dang-chon' : ''}">
                🔔 Thông báo
                <c:if test="${soThongBaoChuaDoc > 0}">
                    <span class="badge-thong-bao">${soThongBaoChuaDoc}</span>
                </c:if>
            </a>
        </c:if>

        <%-- Menu quản trị chỉ hiện với Admin --%>
        <c:if test="${sessionScope.NGUOI_DUNG_DANG_NHAP.admin}">
            <div class="menu-con">
                <a href="#" class="menu-dieu-huong">⚙️ Quản lý ▾</a>
                <div class="noi-dung-con">
                    <a href="${pageContext.request.contextPath}/quantri/danhmuc">📂 Danh mục</a>
                    <a href="${pageContext.request.contextPath}/quantri/sanpham">🧋 Sản phẩm</a>
                    <a href="${pageContext.request.contextPath}/quantri/topping">🧁 Topping</a>
                    <a href="${pageContext.request.contextPath}/quantri/nhanvien">👤 Nhân viên</a>
                    <a href="${pageContext.request.contextPath}/quantri/thongke">📊 Thống kê</a>
                    <%-- Thông báo cho Admin (quản lý) --%>
                    <a href="${pageContext.request.contextPath}/quantri/thongbao"
                       style="display:flex;align-items:center;justify-content:space-between">
                        🔔 Thông báo
                        <c:if test="${soThongBaoChuaDoc > 0}">
                            <span style="background:#ef4444;color:#fff;font-size:10px;
                                         padding:2px 7px;border-radius:10px;font-weight:700">
                                ${soThongBaoChuaDoc} mới
                            </span>
                        </c:if>
                    </a>
                </div>
            </div>
        </c:if>

        <%-- Thông tin người dùng --%>
        <div class="thong-tin-nguoi-dung">
            👤 ${sessionScope.NGUOI_DUNG_DANG_NHAP.hoTen}
            <span class="nhan ${sessionScope.NGUOI_DUNG_DANG_NHAP.admin ? 'nhan-admin' : 'nhan-staff'}">
                ${sessionScope.NGUOI_DUNG_DANG_NHAP.vaiTro}
            </span>
        </div>
        <a href="${pageContext.request.contextPath}/xacthuc?hanh_dong=dangxuat"
           class="nut nut-phu nut-nho nut-dang-xuat">Đăng xuất</a>
    </div>
</nav>
