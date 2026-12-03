// ============================================================
//  MilkteaShop POS — Xử lý JavaScript giao diện bán hàng
// ============================================================

let giaSanPhamHienTai = 0; // giá sản phẩm đang chọn

/**
 * Mở modal chọn size và topping cho sản phẩm
 * @param {number} maSanPham - Mã sản phẩm
 * @param {string} tenSanPham - Tên sản phẩm
 * @param {number} gia - Giá bán
 */
function moModalSanPham(maSanPham, tenSanPham, gia) {
    giaSanPhamHienTai = gia;

    // Gán thông tin vào modal
    document.getElementById('maSanPhamAn').value        = maSanPham;
    document.getElementById('tieuDeModal').textContent  = tenSanPham;
    document.getElementById('giaGocModal').textContent  =
        new Intl.NumberFormat('vi-VN').format(gia) + 'đ';

    // Đặt lại giỏ hàng về mặc định
    document.getElementById('soLuongNhap').value = 1;
    document.querySelector('input[name="size"][value="M"]').checked = true;
    document.querySelectorAll('input[name="ma_topping"]').forEach(cb => cb.checked = false);

    capNhatGiaCuoiCung();

    // Hiển thị modal
    document.getElementById('modalChonMon').classList.add('hien');
}

/** Đóng modal */
function dongModal() {
    document.getElementById('modalChonMon').classList.remove('hien');
}

// Đóng modal khi click ra ngoài vùng modal
document.getElementById('modalChonMon')?.addEventListener('click', function(e) {
    if (e.target === this) dongModal();
});

/**
 * Cập nhật giá cuối cùng khi thay đổi topping hoặc số lượng
 */
function capNhatGiaCuoiCung() {
    let tongGiaTopping = 0;
    document.querySelectorAll('input[name="ma_topping"]:checked').forEach(cb => {
        tongGiaTopping += parseFloat(cb.dataset.gia);
    });

    const soLuong  = parseInt(document.getElementById('soLuongNhap').value) || 1;
    const giaCuoi  = (giaSanPhamHienTai + tongGiaTopping) * soLuong;
    const el       = document.getElementById('giaCuoiModal');

    if (tongGiaTopping > 0 || soLuong > 1) {
        el.textContent = '→ Thành tiền: ' + new Intl.NumberFormat('vi-VN').format(giaCuoi) + 'đ';
    } else {
        el.textContent = '';
    }
}

/**
 * Thay đổi số lượng trong modal
 * @param {number} buoc - +1 hoặc -1
 */
function thayDoiSoLuong(buoc) {
    const o = document.getElementById('soLuongNhap');
    let gia_tri = parseInt(o.value) + buoc;
    if (gia_tri < 1)  gia_tri = 1;
    if (gia_tri > 99) gia_tri = 99;
    o.value = gia_tri;
    capNhatGiaCuoiCung();
}

// Lắng nghe thay đổi số lượng
document.getElementById('soLuongNhap')?.addEventListener('input', capNhatGiaCuoiCung);

/**
 * Xác nhận thanh toán
 */
function xacNhanThanhToan() {
    const ghiChu = document.getElementById('ghiChuDon')?.value || '';
    document.getElementById('ghiChuAn').value = ghiChu;
    if (confirm('Xác nhận thanh toán hóa đơn này?')) {
        document.getElementById('formThanhToan').submit();
    }
}

/**
 * Tự động ẩn thông báo sau 4 giây
 */
document.querySelectorAll('.thong-bao').forEach(el => {
    setTimeout(() => {
        el.style.transition = 'opacity .5s';
        el.style.opacity    = '0';
        setTimeout(() => el.remove(), 500);
    }, 4000);
});
