<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8"/>
    <title>Thống kê — MilkteaShop</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tailieu/css/giao_dien.css"/>
    <style>
        .nhom-loc {
            display: flex; gap: 10px; align-items: flex-end;
            flex-wrap: wrap; margin-bottom: 20px;
        }
        .the-loc {
            background: #fff; border-radius: 10px; padding: 14px 16px;
            border: 1px solid var(--vien); flex: 1; min-width: 240px;
        }
        .nhan-loc { font-size: 12px; font-weight: 600; color: var(--xam); margin-bottom: 8px; }
        .luoi-thong-ke { display:grid; grid-template-columns:repeat(3,1fr); gap:14px; margin-bottom:20px; }
        .the-thong-ke  { background:#fff; border-radius:10px; padding:18px;
                          border:1px solid var(--vien); box-shadow:var(--bong); }
        .gia-tri-tk    { font-size:24px; font-weight:700; margin-bottom:4px; }
        .nhan-tk       { font-size:12px; color:var(--xam); }
        .thanh-bd      { height:20px; border-radius:4px; background:var(--xanh-dam); min-width:4px; }
        .tab-thongke   { display:flex; gap:8px; margin-bottom:16px; }
        .tab-tk-item {
            padding: 8px 18px; border-radius: 20px; cursor: pointer;
            border: 1.5px solid var(--xanh-dam); font-size: 13px;
            font-weight: 600; text-decoration: none; transition: .15s;
            color: var(--xanh-dam); background: #fff;
        }
        .tab-tk-item.active { background: var(--xanh-dam); color: #fff; }
    </style>
</head>
<body>
<%@ include file="/WEB-INF/views/chung/dieu_huong.jsp" %>
<div class="bo-cuc-quan-tri">
    <div class="tieu-de-trang">
        <div class="ten-trang">📊 Thống kê doanh thu</div>
    </div>

    <%-- BỘ LỌC --%>
    <div class="nhom-loc">

        <%-- Lọc theo NGÀY --%>
        <div class="the-loc">
            <div class="nhan-loc">📅 Thống kê theo ngày cụ thể</div>
            <form method="get" action="${pageContext.request.contextPath}/quantri/thongke"
                  style="display:flex;gap:8px;align-items:center">
                <input type="hidden" name="thang" value="${thang}"/>
                <input type="hidden" name="nam" value="${nam}"/>
                <input type="date" name="ngay" class="o-nhap" style="flex:1"
                       value="${ngayLoc}"/>
                <button type="submit" class="nut nut-chinh">🔍 Xem</button>
                <c:if test="${not empty ngayLoc}">
                    <a href="${pageContext.request.contextPath}/quantri/thongke?thang=${thang}&nam=${nam}"
                       class="nut nut-phu">✕ Bỏ lọc</a>
                </c:if>
            </form>
        </div>

        <%-- Lọc theo THÁNG --%>
        <div class="the-loc">
            <div class="nhan-loc">📆 Thống kê theo tháng</div>
            <form method="get" action="${pageContext.request.contextPath}/quantri/thongke"
                  style="display:flex;gap:8px;align-items:center">
                <select name="thang" class="o-nhap" style="width:120px">
                    <c:forEach begin="1" end="12" var="t">
                        <option value="${t}" ${t eq thang ? 'selected':''}>Tháng ${t}</option>
                    </c:forEach>
                </select>
                <select name="nam" class="o-nhap" style="width:100px">
                    <c:forEach begin="2024" end="2027" var="n">
                        <option value="${n}" ${n eq nam ? 'selected':''}>Năm ${n}</option>
                    </c:forEach>
                </select>
                <button type="submit" class="nut nut-chinh">🔍 Xem</button>
            </form>
        </div>
    </div>

    <%-- ===== THỐNG KÊ THEO NGÀY CỤ THỂ ===== --%>
    <c:if test="${not empty ngayLoc}">
        <div class="the" style="margin-bottom:20px">
            <div class="tieu-de-the" style="background:var(--xanh-nen)">
                📅 Thống kê ngày: <strong>${ngayLoc}</strong>
            </div>
            <div class="noi-dung-the">

                <%-- Tổng quan ngày --%>
                <div style="display:grid;grid-template-columns:repeat(3,1fr);gap:14px;margin-bottom:16px">
                    <div class="the-thong-ke">
                        <div class="gia-tri-tk" style="color:var(--xanh-dam)">
                            <fmt:formatNumber value="${tongDoanhThuNgay}" type="number"/>đ
                        </div>
                        <div class="nhan-tk">💰 Tổng doanh thu trong ngày</div>
                    </div>
                    <div class="the-thong-ke">
                        <div class="gia-tri-tk" style="color:#059669">${tongDonNgay}</div>
                        <div class="nhan-tk">🧾 Tổng số hóa đơn</div>
                    </div>
                    <div class="the-thong-ke">
                        <div class="gia-tri-tk" style="color:var(--cam)">
                            <c:choose>
                                <c:when test="${tongDonNgay > 0}">
                                    <fmt:formatNumber value="${tongDoanhThuNgay / tongDonNgay}"
                                                      maxFractionDigits="0" type="number"/>đ
                                </c:when>
                                <c:otherwise>0đ</c:otherwise>
                            </c:choose>
                        </div>
                        <div class="nhan-tk">📈 Trung bình / đơn</div>
                    </div>
                </div>

                <%-- Bảng theo giờ --%>
                <c:choose>
                    <c:when test="${empty doanhThuTheoGio}">
                        <p style="text-align:center;color:#9ca3af;padding:20px">
                            Không có đơn hàng nào trong ngày ${ngayLoc}
                        </p>
                    </c:when>
                    <c:otherwise>
                        <c:set var="maxGio" value="1"/>
                        <c:forEach var="g" items="${doanhThuTheoGio}">
                            <c:if test="${g.doanh_thu > maxGio}">
                                <c:set var="maxGio" value="${g.doanh_thu}"/>
                            </c:if>
                        </c:forEach>
                        <table class="bang-du-lieu">
                            <thead>
                                <tr><th>Khung giờ</th><th>Số đơn</th><th>Doanh thu</th><th>Biểu đồ</th></tr>
                            </thead>
                            <tbody>
                                <c:forEach var="g" items="${doanhThuTheoGio}">
                                    <tr>
                                        <td>🕐 ${g.gio}</td>
                                        <td>${g.so_don} đơn</td>
                                        <td style="font-weight:700;color:var(--xanh-dam)">
                                            <fmt:formatNumber value="${g.doanh_thu}" type="number"/>đ
                                        </td>
                                        <td style="min-width:120px">
                                            <div class="thanh-bd"
                                                 style="width:${g.doanh_thu/maxGio*140}px"></div>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </c:if>

    <%-- ===== THỐNG KÊ THEO THÁNG ===== --%>
    <div class="luoi-thong-ke">
        <div class="the-thong-ke">
            <div class="gia-tri-tk" style="color:var(--xanh-dam)">
                <fmt:formatNumber value="${tongDoanhThu}" type="number"/>đ
            </div>
            <div class="nhan-tk">💰 Tổng doanh thu tháng ${thang}/${nam}</div>
        </div>
        <div class="the-thong-ke">
            <div class="gia-tri-tk" style="color:#059669">${tongSoDon}</div>
            <div class="nhan-tk">🧾 Tổng số hóa đơn</div>
        </div>
        <div class="the-thong-ke">
            <div class="gia-tri-tk" style="color:var(--cam)">
                <c:choose>
                    <c:when test="${tongSoDon > 0}">
                        <fmt:formatNumber value="${tongDoanhThu/tongSoDon}"
                                          maxFractionDigits="0" type="number"/>đ
                    </c:when>
                    <c:otherwise>0đ</c:otherwise>
                </c:choose>
            </div>
            <div class="nhan-tk">📈 Doanh thu trung bình / đơn</div>
        </div>
    </div>

    <div style="display:grid;grid-template-columns:1fr 340px;gap:16px">

        <%-- BẢNG DOANH THU THEO NGÀY TRONG THÁNG --%>
        <div class="the">
            <div class="tieu-de-the">
                📅 Doanh thu từng ngày — Tháng ${thang}/${nam}
            </div>
            <div class="noi-dung-the" style="padding:0">
                <c:choose>
                    <c:when test="${empty doanhThuTheoNgay}">
                        <p style="text-align:center;color:#9ca3af;padding:30px">
                            Không có dữ liệu tháng ${thang}/${nam}
                        </p>
                    </c:when>
                    <c:otherwise>
                        <c:set var="maxRev" value="1"/>
                        <c:forEach var="d" items="${doanhThuTheoNgay}">
                            <c:if test="${d.doanh_thu > maxRev}">
                                <c:set var="maxRev" value="${d.doanh_thu}"/>
                            </c:if>
                        </c:forEach>
                        <table class="bang-du-lieu">
                            <thead>
                                <tr><th>Ngày</th><th>Số đơn</th><th>Doanh thu</th><th>Biểu đồ</th></tr>
                            </thead>
                            <tbody>
                                <c:forEach var="d" items="${doanhThuTheoNgay}">
                                    <tr>
                                        <td>
                                            <%-- Link xem chi tiết theo ngày --%>
                                            <a href="${pageContext.request.contextPath}/quantri/thongke?ngay=${d.ngay}&thang=${thang}&nam=${nam}"
                                               style="color:var(--xanh-dam);text-decoration:none;font-weight:600">
                                                🔍 ${d.ngay}
                                            </a>
                                        </td>
                                        <td>${d.so_don} đơn</td>
                                        <td style="font-weight:700;color:var(--xanh-dam)">
                                            <fmt:formatNumber value="${d.doanh_thu}" type="number"/>đ
                                        </td>
                                        <td style="min-width:120px">
                                            <div class="thanh-bd"
                                                 style="width:${d.doanh_thu/maxRev*120}px"></div>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>

        <div style="display:flex;flex-direction:column;gap:14px">
            <%-- TOP SẢN PHẨM --%>
            <div class="the">
                <div class="tieu-de-the">🏆 Top sản phẩm bán chạy</div>
                <div class="noi-dung-the">
                    <c:choose>
                        <c:when test="${empty topSanPham}">
                            <p style="text-align:center;color:#9ca3af">Chưa có dữ liệu</p>
                        </c:when>
                        <c:otherwise>
                            <c:set var="maxQty" value="1"/>
                            <c:forEach var="sp" items="${topSanPham}">
                                <c:if test="${sp.so_luong > maxQty}">
                                    <c:set var="maxQty" value="${sp.so_luong}"/>
                                </c:if>
                            </c:forEach>
                            <c:forEach var="sp" items="${topSanPham}" varStatus="tt">
                                <div style="margin-bottom:12px">
                                    <div style="display:flex;justify-content:space-between;margin-bottom:4px">
                                        <span style="font-size:13px;font-weight:600">
                                            ${tt.count}. ${sp.ten_san_pham}
                                        </span>
                                        <span style="font-size:12px;color:#059669;font-weight:600">
                                            ${sp.so_luong} ly
                                        </span>
                                    </div>
                                    <div class="thanh-bd"
                                         style="width:${sp.so_luong/maxQty*100}%;
                                                background:${tt.index==0?'var(--xanh-dam)':tt.index==1?'#16a34a':'#22c55e'}">
                                    </div>
                                </div>
                            </c:forEach>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>

            <%-- DOANH THU NHÂN VIÊN --%>
            <div class="the">
                <div class="tieu-de-the">👤 Doanh thu theo nhân viên</div>
                <div class="noi-dung-the" style="padding:0">
                    <table class="bang-du-lieu">
                        <thead>
                            <tr><th>Nhân viên</th><th>Đơn</th><th>Doanh thu</th></tr>
                        </thead>
                        <tbody>
                            <c:forEach var="nv" items="${doanhThuNhanVien}">
                                <tr>
                                    <td>${nv.ho_ten}</td>
                                    <td>${nv.so_don}</td>
                                    <td style="font-weight:700;color:var(--xanh-dam)">
                                        <fmt:formatNumber value="${nv.doanh_thu}" type="number"/>đ
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty doanhThuNhanVien}">
                                <tr><td colspan="3" style="text-align:center;color:#9ca3af;padding:20px">
                                    Chưa có dữ liệu
                                </td></tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>