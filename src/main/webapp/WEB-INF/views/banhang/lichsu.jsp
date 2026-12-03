<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8"/>
    <title>Lịch sử hóa đơn — MilkteaShop</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tailieu/css/giao_dien.css"/>
</head>
<body>
<%@ include file="/WEB-INF/views/chung/dieu_huong.jsp" %>
<div class="bo-cuc-quan-tri">
    <div class="tieu-de-trang">
        <div class="ten-trang">📋 Lịch sử hóa đơn</div>
    </div>

    <c:if test="${param.thanh_cong eq 'true'}">
        <div class="thong-bao thong-bao-thanh-cong">✅ Cập nhật trạng thái thành công!</div>
    </c:if>

    <div style="display:grid;grid-template-columns:1fr ${not empty hoaDonDangXem ? '380px' : ''};gap:16px">

        <%-- Danh sách hóa đơn --%>
        <div class="the">
            <div class="tieu-de-the">
                🧾 Tất cả hóa đơn
                <span style="color:#6b7280;font-size:12px;font-weight:400">${danhSachHoaDon.size()} đơn</span>
            </div>
            <div class="noi-dung-the" style="padding:0">
                <table class="bang-du-lieu">
                    <thead>
                        <tr>
                            <th>#Mã</th>
                            <th>Ngày tạo</th>
                            <th>Tổng tiền</th>
                            <th>Trạng thái</th>
                            <th>Ghi chú</th>
                            <th>Xem</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="hd" items="${danhSachHoaDon}">
                            <tr style="${hoaDonDangXem.maHoaDon eq hd.maHoaDon ? 'background:var(--xanh-nen)' : ''}">
                                <td><strong>#${hd.maHoaDon}</strong></td>
                                <td><fmt:formatDate value="${hd.ngayTao}" pattern="dd/MM/yyyy HH:mm"/></td>
                                <td style="font-weight:700;color:var(--xanh-dam)">
                                    <fmt:formatNumber value="${hd.tongTien}" type="number"/>đ
                                </td>
                                <td>
                                    <c:choose>
                                        <c:when test="${hd.trangThai eq 'Đã thanh toán'}">
                                            <span class="nhan nhan-xanh">${hd.trangThai}</span>
                                        </c:when>
                                        <c:when test="${hd.trangThai eq 'Đã hủy'}">
                                            <span class="nhan nhan-do">${hd.trangThai}</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="nhan nhan-vang">${hd.trangThai}</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td style="color:#6b7280;font-size:12px">${hd.ghiChu}</td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/banhang/lichsu?ma_hoa_don=${hd.maHoaDon}"
                                       class="nut nut-chinh nut-nho">👁 Xem</a>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty danhSachHoaDon}">
                            <tr><td colspan="6" style="text-align:center;color:#9ca3af;padding:30px">
                                Chưa có hóa đơn nào
                            </td></tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>

        <%-- Chi tiết hóa đơn đang xem --%>
        <c:if test="${not empty hoaDonDangXem}">
            <div class="the">
                <div class="tieu-de-the">🧾 Chi tiết #${hoaDonDangXem.maHoaDon}</div>
                <div class="noi-dung-the">
                    <div style="margin-bottom:12px;font-size:12px;color:#6b7280">
                        <fmt:formatDate value="${hoaDonDangXem.ngayTao}" pattern="dd/MM/yyyy HH:mm"/>
                    </div>

                    <%-- Danh sách sản phẩm trong đơn --%>
                    <c:forEach var="ct" items="${danhSachChiTiet}">
                        <c:set var="sp" value="${sanPhamDAO.layTheoMa(ct.maSanPham)}"/>
                        <div style="padding:8px 0;border-bottom:1px solid var(--vien)">
                            <div style="display:flex;justify-content:space-between">
                                <strong>${sp.tenSanPham}</strong>
                                <span style="color:var(--xanh-dam);font-weight:700">
                                    <fmt:formatNumber value="${ct.thanhTien}" type="number"/>đ
                                </span>
                            </div>
                            <div style="font-size:12px;color:#6b7280">
                                Size: ${ct.size} | SL: ${ct.soLuong} |
                                Đơn giá: <fmt:formatNumber value="${ct.donGia}" type="number"/>đ
                            </div>
                            <%-- Danh sách topping của món --%>
                            <c:set var="dsTp" value="${chiTietToppingDAO.layTheoChiTiet(ct.maChiTiet)}"/>
                            <c:if test="${not empty dsTp}">
                                <div style="font-size:11px;color:var(--xanh-dam);margin-top:3px">
                                    <c:forEach var="odt" items="${dsTp}" varStatus="s">
                                        +<fmt:formatNumber value="${odt.giaTopping}" type="number"/>đ
                                        <c:if test="${!s.last}">, </c:if>
                                    </c:forEach>
                                </div>
                            </c:if>
                        </div>
                    </c:forEach>

                    <%-- Tổng tiền --%>
                    <div style="display:flex;justify-content:space-between;padding:12px 0;
                                font-weight:700;font-size:16px;border-top:2px solid var(--xanh-dam)">
                        <span>Tổng cộng:</span>
                        <span style="color:var(--xanh-dam)">
                            <fmt:formatNumber value="${hoaDonDangXem.tongTien}" type="number"/>đ
                        </span>
                    </div>

                    <%-- Cập nhật trạng thái --%>
                    <form method="post" action="${pageContext.request.contextPath}/banhang/lichsu">
                        <input type="hidden" name="ma_hoa_don" value="${hoaDonDangXem.maHoaDon}"/>
                        <div class="nhom-form">
                            <label class="nhan-form">Cập nhật trạng thái</label>
                            <select name="trang_thai" class="o-nhap">
                                <option value="Chờ thanh toán" ${'Chờ thanh toán' eq hoaDonDangXem.trangThai ? 'selected':''}>Chờ thanh toán</option>
                                <option value="Đã thanh toán"  ${'Đã thanh toán'  eq hoaDonDangXem.trangThai ? 'selected':''}>Đã thanh toán</option>
                                <option value="Đã hủy"         ${'Đã hủy'         eq hoaDonDangXem.trangThai ? 'selected':''}>Đã hủy</option>
                            </select>
                        </div>
                        <button type="submit" class="nut nut-chinh nut-rong">💾 Lưu trạng thái</button>
                    </form>
                </div>
            </div>
        </c:if>
    </div>
</div>
</body>
</html>
