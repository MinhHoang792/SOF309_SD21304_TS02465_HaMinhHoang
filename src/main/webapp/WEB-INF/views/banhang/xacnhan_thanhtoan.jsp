<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8"/>
    <title>Xác nhận thanh toán — MilkteaShop</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tailieu/css/giao_dien.css"/>
    <style>
        .trang-thanh-toan {
            max-width: 680px; margin: 30px auto; padding: 0 16px;
        }
        .hoa-don-in {
            background: #fff; border-radius: 12px;
            border: 1px solid var(--vien); overflow: hidden;
        }
        .dau-hoa-don {
            background: var(--xanh-dam); color: #fff;
            padding: 24px; text-align: center;
        }
        .dau-hoa-don h2 { font-size: 20px; margin-bottom: 4px; }
        .dau-hoa-don p  { opacity: .8; font-size: 13px; }
        .than-hoa-don   { padding: 20px 24px; }
        .dong-tt {
            display: flex; justify-content: space-between;
            padding: 10px 0; border-bottom: 1px solid var(--vien);
            font-size: 13px;
        }
        .dong-tt:last-child { border-bottom: none; }
        .dong-tt .nhan-dong { color: var(--xam); }
        .dong-tt .gia-tri   { font-weight: 600; }
        .phan-cach { border: none; border-top: 2px dashed var(--vien); margin: 16px 0; }
        .tong-cuoi {
            display: flex; justify-content: space-between;
            padding: 14px 0; font-size: 18px; font-weight: 700;
        }
        .tong-cuoi .so-tien { color: var(--xanh-dam); font-size: 22px; }
        .phuong-thuc-grid {
            display: grid; grid-template-columns: repeat(3,1fr); gap: 10px;
            margin-top: 8px;
        }
        .phuong-thuc-item {
            border: 2px solid var(--vien); border-radius: 10px;
            padding: 14px 8px; text-align: center; cursor: pointer;
            transition: .15s; font-size: 13px; font-weight: 600;
        }
        .phuong-thuc-item:has(input:checked) {
            border-color: var(--xanh-dam);
            background: var(--xanh-nen); color: var(--xanh-dam);
        }
        .phuong-thuc-item input { display: none; }
        .phuong-thuc-item .bieu-tuong { font-size: 28px; display: block; margin-bottom: 6px; }
        .mon-trong-don {
            display: flex; justify-content: space-between;
            padding: 8px 0; font-size: 13px;
        }
        .mon-trong-don .mo-ta { color: var(--xam); font-size: 11px; margin-top: 2px; }
    </style>
</head>
<body>
<%@ include file="/WEB-INF/views/chung/dieu_huong.jsp" %>

<div class="trang-thanh-toan">

    <%-- Tiêu đề --%>
    <div style="display:flex;align-items:center;gap:12px;margin-bottom:20px">
        <a href="${pageContext.request.contextPath}/banhang/hoadon"
           class="nut nut-phu nut-nho">← Quay lại</a>
        <h1 style="font-size:20px;font-weight:700">💳 Xác nhận thanh toán</h1>
    </div>

    <form method="post" action="${pageContext.request.contextPath}/banhang/hoadon">
        <input type="hidden" name="hanh_dong" value="thanh_toan"/>

        <div class="hoa-don-in">

            <%-- Đầu hóa đơn --%>
            <div class="dau-hoa-don">
                <h2>🧋 MilkteaShop</h2>
                <p>Hệ thống quản lý bán hàng tại quán</p>
                <p style="margin-top:8px;font-size:12px">
                    📅 <fmt:formatDate value="<%= new java.util.Date() %>"
                                       pattern="dd/MM/yyyy HH:mm"/>
                    &nbsp;|&nbsp; 👤 ${sessionScope.NGUOI_DUNG_DANG_NHAP.hoTen}
                </p>
            </div>

            <div class="than-hoa-don">

                <%-- Danh sách món đã chọn --%>
                <div style="font-weight:700;margin-bottom:10px">📋 Chi tiết đơn hàng</div>
                <c:choose>
                    <c:when test="${empty gioHang}">
                        <p style="text-align:center;color:#9ca3af;padding:20px">
                            Giỏ hàng trống!
                        </p>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="mon" items="${gioHang}">
                            <div class="mon-trong-don">
                                <div>
                                    <div style="font-weight:600">${mon.sanPham.tenSanPham}</div>
                                    <div class="mo-ta">
                                        Size: ${mon.size} &nbsp;|&nbsp; SL: ${mon.soLuong}
                                        <c:if test="${not empty mon.danhSachTopping}">
                                            &nbsp;|&nbsp;
                                            <c:forEach var="tp" items="${mon.danhSachTopping}" varStatus="s">
                                                +${tp.tenTopping}<c:if test="${!s.last}">, </c:if>
                                            </c:forEach>
                                        </c:if>
                                    </div>
                                </div>
                                <div style="font-weight:700;color:var(--xanh-dam)">
                                    <fmt:formatNumber value="${mon.thanhTien}" type="number"/>đ
                                </div>
                            </div>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>

                <hr class="phan-cach"/>

                <%-- Tổng tiền --%>
                <div class="tong-cuoi">
                    <span>Tổng cộng:</span>
                    <span class="so-tien">
                        <fmt:formatNumber value="${tongTienGio}" type="number"/>đ
                    </span>
                </div>

                <hr class="phan-cach"/>

                <%-- Phương thức thanh toán --%>
                <div style="font-weight:700;margin-bottom:12px">💳 Phương thức thanh toán</div>
                <div class="phuong-thuc-grid">
                    <label class="phuong-thuc-item">
                        <input type="radio" name="phuong_thuc" value="Tiền mặt" checked/>
                        <span class="bieu-tuong">💵</span>
                        Tiền mặt
                    </label>
                    <label class="phuong-thuc-item">
                        <input type="radio" name="phuong_thuc" value="Chuyển khoản"/>
                        <span class="bieu-tuong">🏦</span>
                        Chuyển khoản
                    </label>
                    <label class="phuong-thuc-item">
                        <input type="radio" name="phuong_thuc" value="Ví điện tử"/>
                        <span class="bieu-tuong">📱</span>
                        Ví điện tử
                    </label>
                </div>

                <hr class="phan-cach"/>

                <%-- Ghi chú --%>
                <div style="font-weight:700;margin-bottom:8px">📝 Ghi chú đơn hàng</div>
                <textarea name="ghi_chu" class="o-nhap" rows="3"
                          placeholder="VD: Ít đường, mang đi, giao bàn số 5..."></textarea>

                <hr class="phan-cach"/>

                <%-- Thông tin thêm --%>
                <div class="dong-tt">
                    <span class="nhan-dong">📅 Ngày đặt đơn</span>
                    <span class="gia-tri">
                        <fmt:formatDate value="<%= new java.util.Date() %>"
                                        pattern="dd/MM/yyyy HH:mm"/>
                    </span>
                </div>
                <div class="dong-tt">
                    <span class="nhan-dong">👤 Nhân viên tạo đơn</span>
                    <span class="gia-tri">${sessionScope.NGUOI_DUNG_DANG_NHAP.hoTen}</span>
                </div>
                <div class="dong-tt">
                    <span class="nhan-dong">🛍️ Số món</span>
                    <span class="gia-tri">${gioHang.size()} món</span>
                </div>
            </div>
        </div>

        <%-- Nút hành động --%>
        <div style="display:flex;gap:10px;margin-top:16px">
            <a href="${pageContext.request.contextPath}/banhang/hoadon"
               class="nut nut-phu" style="flex:1;justify-content:center">
                ← Quay lại chỉnh sửa
            </a>
            <button type="submit" class="nut nut-thanh-cong" style="flex:2;justify-content:center;font-size:15px">
                ✅ Xác nhận thanh toán
                &nbsp;—&nbsp;
                <fmt:formatNumber value="${tongTienGio}" type="number"/>đ
            </button>
        </div>
    </form>
</div>
</body>
</html>
