<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8"/>
    <title>Bán hàng — MilkteaShop</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tailieu/css/giao_dien.css"/>
</head>
<body>
<%@ include file="/WEB-INF/views/chung/dieu_huong.jsp" %>

<div class="bo-cuc-pos">

    <%-- ===== CỘT TRÁI: Menu sản phẩm ===== --%>
    <div class="cot-trai">
        <c:if test="${not empty param.thanh_cong}">
            <div class="thong-bao thong-bao-thanh-cong">
                ✅ Thanh toán thành công! Mã hóa đơn: #${param.thanh_cong}
            </div>
        </c:if>
        <c:if test="${param.loi eq 'gio_trong'}">
            <div class="thong-bao thong-bao-loi">⚠️ Giỏ hàng đang trống!</div>
        </c:if>

        <%-- Tab danh mục --%>
        <div class="the">
            <div class="noi-dung-the" style="padding:12px">
                <div class="nhom-tab-danh-muc">
                    <a href="${pageContext.request.contextPath}/banhang/hoadon"
                       class="tab-danh-muc ${empty param.ma_danh_muc ? 'dang-chon' : ''}">
                        🧋 Tất cả
                    </a>
                    <c:forEach var="dm" items="${danhSachDanhMuc}">
                        <a href="${pageContext.request.contextPath}/banhang/hoadon?ma_danh_muc=${dm.maDanhMuc}"
                           class="tab-danh-muc ${param.ma_danh_muc eq dm.maDanhMuc ? 'dang-chon' : ''}">
                            ${dm.tenDanhMuc}
                        </a>
                    </c:forEach>
                </div>
            </div>
        </div>

        <%-- Lưới sản phẩm --%>
        <div class="the" style="flex:1">
            <div class="tieu-de-the">
                🛍️ Chọn sản phẩm
                <span style="color:#6b7280;font-size:12px;font-weight:400">
                    ${danhSachSanPham.size()} sản phẩm
                </span>
            </div>
            <div class="noi-dung-the">
                <c:choose>
                    <c:when test="${empty danhSachSanPham}">
                        <p style="text-align:center;color:#9ca3af;padding:40px">
                            Không có sản phẩm nào
                        </p>
                    </c:when>
                    <c:otherwise>
                        <div class="luoi-san-pham">
                            <c:forEach var="sp" items="${danhSachSanPham}">
                                <div class="the-san-pham"
                                     onclick="moModalSanPham(${sp.maSanPham},'${sp.tenSanPham}',${sp.giaBan})">
                                    <div class="anh-san-pham">🧋</div>
                                    <div class="ten-san-pham">${sp.tenSanPham}</div>
                                    <div class="gia-san-pham">
                                        <fmt:formatNumber value="${sp.giaBan}" type="number"/>đ
                                    </div>
                                </div>
                            </c:forEach>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>

    <%-- ===== CỘT PHẢI: Giỏ hàng ===== --%>
    <div class="cot-phai">
        <div class="the" style="flex:1;display:flex;flex-direction:column">
            <div class="tieu-de-the">
                🛒 Giỏ hàng
                <span class="nhan nhan-xanh">${gioHang.size()} món</span>
            </div>
            <div class="noi-dung-the" style="flex:1;display:flex;flex-direction:column;gap:10px">

                <%-- Danh sách món --%>
                <div class="danh-sach-gio">
                    <c:choose>
                        <c:when test="${empty gioHang}">
                            <p style="text-align:center;color:#9ca3af;padding:40px 0">
                                Chưa có món nào<br/>
                                <span style="font-size:32px">🧋</span>
                            </p>
                        </c:when>
                        <c:otherwise>
                            <c:forEach var="mon" items="${gioHang}" varStatus="tt">
                                <div class="mon-trong-gio">
                                    <div style="flex:1">
                                        <div class="ten-mon-gio">${mon.sanPham.tenSanPham}</div>
                                        <div class="mo-ta-mon">
                                            Size: ${mon.size} &nbsp;|&nbsp; SL: ${mon.soLuong}
                                            <c:if test="${not empty mon.danhSachTopping}">
                                                <br/>
                                                <c:forEach var="tp" items="${mon.danhSachTopping}" varStatus="s">
                                                    +${tp.tenTopping}<c:if test="${!s.last}">, </c:if>
                                                </c:forEach>
                                            </c:if>
                                        </div>
                                    </div>
                                    <div style="display:flex;flex-direction:column;align-items:flex-end;gap:4px">
                                        <div class="gia-mon-gio">
                                            <fmt:formatNumber value="${mon.thanhTien}" type="number"/>đ
                                        </div>
                                        <form method="post"
                                              action="${pageContext.request.contextPath}/banhang/hoadon">
                                            <input type="hidden" name="hanh_dong" value="xoa_mon"/>
                                            <input type="hidden" name="vi_tri" value="${tt.index}"/>
                                            <button type="submit" class="nut nut-nguy-hiem nut-nho">🗑</button>
                                        </form>
                                    </div>
                                </div>
                            </c:forEach>
                        </c:otherwise>
                    </c:choose>
                </div>

                <%-- Tổng tiền --%>
                <div class="tong-tien-gio">
                    <span>Tổng cộng:</span>
                    <span style="color:var(--xanh-dam)">
                        <fmt:formatNumber value="${tongTienGio}" type="number"/>đ
                    </span>
                </div>

                <%-- Nút hành động --%>
                <div style="display:flex;flex-direction:column;gap:8px">
                    <%-- Nút THANH TOÁN → chuyển sang trang xác nhận --%>
                    <form method="post" action="${pageContext.request.contextPath}/banhang/hoadon">
                        <input type="hidden" name="hanh_dong" value="xem_xac_nhan"/>
                        <button type="submit" class="nut nut-thanh-cong nut-rong"
                                ${empty gioHang ? 'disabled' : ''}>
                            💳 Thanh toán
                        </button>
                    </form>

                    <form method="post" action="${pageContext.request.contextPath}/banhang/hoadon">
                        <input type="hidden" name="hanh_dong" value="xoa_het"/>
                        <button type="submit" class="nut nut-phu nut-rong"
                                ${empty gioHang ? 'disabled' : ''}
                                onclick="return confirm('Xóa toàn bộ giỏ hàng?')">
                            🗑 Xóa giỏ hàng
                        </button>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

<%-- ===== MODAL CHỌN SIZE & TOPPING ===== --%>
<div class="nen-modal" id="modalChonMon">
    <div class="hop-modal">
        <div class="tieu-de-modal">
            <span id="tieuDeModal" style="font-weight:700;font-size:15px">Chọn tuỳ chọn</span>
            <button class="nut-dong-modal" onclick="dongModal()">✕</button>
        </div>
        <form method="post" action="${pageContext.request.contextPath}/banhang/hoadon"
              id="formThemMon">
            <input type="hidden" name="hanh_dong" value="them_mon"/>
            <input type="hidden" name="ma_san_pham" id="maSanPhamAn"/>
            <div class="noi-dung-modal">
                <div style="text-align:center;margin-bottom:16px">
                    <span id="giaGocModal" style="font-size:22px;font-weight:700;color:var(--xanh-dam)"></span>
                    <span id="giaCuoiModal" style="font-size:12px;color:#6b7280;display:block;margin-top:4px"></span>
                </div>
                <div class="nhom-form">
                    <label class="nhan-form">Chọn Size <span style="color:red">*</span></label>
                    <div class="nhom-size">
                        <label class="nut-size"><input type="radio" name="size" value="M" checked/> M</label>
                        <label class="nut-size"><input type="radio" name="size" value="L"/> L</label>
                        <label class="nut-size"><input type="radio" name="size" value="XL"/> XL</label>
                    </div>
                </div>
                <div class="nhom-form">
                    <label class="nhan-form">Số lượng</label>
                    <div style="display:flex;align-items:center;gap:10px">
                        <button type="button" class="nut nut-phu nut-nho" onclick="thayDoiSoLuong(-1)">−</button>
                        <input type="number" name="so_luong" id="soLuongNhap"
                               value="1" min="1" max="99"
                               class="o-nhap" style="width:80px;text-align:center"/>
                        <button type="button" class="nut nut-phu nut-nho" onclick="thayDoiSoLuong(1)">+</button>
                    </div>
                </div>
                <c:if test="${not empty danhSachTopping}">
                    <div class="nhom-form">
                        <label class="nhan-form">Topping (có thể chọn nhiều)</label>
                        <div class="luoi-topping">
                            <c:forEach var="tp" items="${danhSachTopping}">
                                <label class="o-topping">
                                    <input type="checkbox" name="ma_topping"
                                           value="${tp.maTopping}"
                                           data-gia="${tp.gia}"
                                           onchange="capNhatGiaCuoiCung()"/>
                                    <span>
                                        <strong>${tp.tenTopping}</strong><br/>
                                        <span class="gia-topping">
                                            +<fmt:formatNumber value="${tp.gia}" type="number"/>đ
                                        </span>
                                    </span>
                                </label>
                            </c:forEach>
                        </div>
                    </div>
                </c:if>
            </div>
            <div class="chan-modal">
                <button type="button" class="nut nut-phu" onclick="dongModal()">Hủy</button>
                <button type="submit" class="nut nut-chinh">🛒 Thêm vào giỏ</button>
            </div>
        </form>
    </div>
</div>

<script src="${pageContext.request.contextPath}/tailieu/js/ban_hang.js"></script>
</body>
</html>
