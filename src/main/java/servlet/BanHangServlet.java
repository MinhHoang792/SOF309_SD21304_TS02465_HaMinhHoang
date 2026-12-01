package servlet;

import dao.*;
import entity.*;
import tiencich.PhienLamViec;
import tiencich.ThamSoRequest;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Servlet chính cho màn hình POS bán hàng
 */
@WebServlet("/banhang/hoadon")
public class BanHangServlet extends HttpServlet {

    private final DanhMucDAO       danhMucDAO   = new DanhMucDAO();
    private final SanPhamDAO       sanPhamDAO   = new SanPhamDAO();
    private final ToppingDAO       toppingDAO   = new ToppingDAO();
    private final HoaDonDAO        hoaDonDAO    = new HoaDonDAO();
    private final ChiTietHoaDonDAO chiTietDAO   = new ChiTietHoaDonDAO();
    private final ChiTietToppingDAO chiTietTpDAO = new ChiTietToppingDAO();

    private static final String KHOA_GIO_HANG = "GIO_HANG";

    /** GET: hiển thị màn hình POS */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int maDanhMuc = ThamSoRequest.layInt(request, "ma_danh_muc");
        request.setAttribute("danhSachDanhMuc", danhMucDAO.layDangHoatDong());

        List<SanPham> danhSachSanPham = maDanhMuc > 0
            ? sanPhamDAO.layDangBanTheoDanhMuc(maDanhMuc)
            : sanPhamDAO.layTatCaDangBan();
        request.setAttribute("danhSachSanPham",  danhSachSanPham);
        request.setAttribute("danhSachTopping",  toppingDAO.layDangPhucVu());

        List<MonHangGioHang> gioHang = layGioHang(request);
        request.setAttribute("gioHang",           gioHang);
        request.setAttribute("tongTienGio",        tinhTongTien(gioHang));
        request.setAttribute("maDanhMucDangChon",  maDanhMuc);

        request.getRequestDispatcher("/WEB-INF/views/banhang/hoadon.jsp")
               .forward(request, response);
    }

    /** POST: xử lý các hành động POS */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String hanhDong = ThamSoRequest.layString(request, "hanh_dong");

        switch (hanhDong) {
            case "them_mon"         -> themMonVaoGio(request, response);
            case "xoa_mon"          -> xoaMonKhoiGio(request, response);
            case "xoa_het"          -> xoaHetGioHang(request, response);
            case "xem_xac_nhan"     -> xemXacNhan(request, response);
            case "thanh_toan"       -> thanhToan(request, response);
            default                 -> response.sendRedirect(
                request.getContextPath() + "/banhang/hoadon");
        }
    }

    /** Thêm món vào giỏ hàng */
    private void themMonVaoGio(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int    maSanPham = ThamSoRequest.layInt(request, "ma_san_pham");
        String size      = ThamSoRequest.layString(request, "size");
        int    soLuong   = ThamSoRequest.layInt(request, "so_luong");

        SanPham sanPham = sanPhamDAO.layTheoMa(maSanPham);
        if (sanPham == null || soLuong < 1) {
            response.sendRedirect(request.getContextPath() + "/banhang/hoadon");
            return;
        }

        String[] maToppingArr = request.getParameterValues("ma_topping");
        List<Topping> danhSachTopping = new ArrayList<>();
        double tongGiaTopping = 0;
        if (maToppingArr != null) {
            for (String maStr : maToppingArr) {
                try {
                    Topping tp = toppingDAO.layTheoMa(Integer.parseInt(maStr));
                    if (tp != null) {
                        danhSachTopping.add(tp);
                        tongGiaTopping += tp.getGia();
                    }
                } catch (NumberFormatException ignored) {}
            }
        }

        double donGia    = sanPham.getGiaBan() + tongGiaTopping;
        double thanhTien = donGia * soLuong;

        MonHangGioHang monHang = new MonHangGioHang(
            sanPham, size, soLuong, donGia, thanhTien, danhSachTopping);
        List<MonHangGioHang> gioHang = layGioHang(request);
        gioHang.add(monHang);
        luuGioHang(request, gioHang);

        response.sendRedirect(request.getContextPath() + "/banhang/hoadon");
    }

    /** Xóa một món khỏi giỏ */
    private void xoaMonKhoiGio(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int viTri = ThamSoRequest.layInt(request, "vi_tri");
        List<MonHangGioHang> gioHang = layGioHang(request);
        if (viTri >= 0 && viTri < gioHang.size()) gioHang.remove(viTri);
        luuGioHang(request, gioHang);
        response.sendRedirect(request.getContextPath() + "/banhang/hoadon");
    }

    /** Xóa toàn bộ giỏ */
    private void xoaHetGioHang(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        luuGioHang(request, new ArrayList<>());
        response.sendRedirect(request.getContextPath() + "/banhang/hoadon");
    }

    /** Chuyển sang trang xác nhận thanh toán */
    private void xemXacNhan(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<MonHangGioHang> gioHang = layGioHang(request);
        if (gioHang.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/banhang/hoadon?loi=gio_trong");
            return;
        }
        request.setAttribute("gioHang",    gioHang);
        request.setAttribute("tongTienGio", tinhTongTien(gioHang));
        request.getRequestDispatcher(
            "/WEB-INF/views/banhang/xacnhan_thanhtoan.jsp")
            .forward(request, response);
    }

    /** Thanh toán: lưu vào CSDL */
    private void thanhToan(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        List<MonHangGioHang> gioHang = layGioHang(request);
        if (gioHang.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/banhang/hoadon?loi=gio_trong");
            return;
        }

        NguoiDung nguoiDung   = PhienLamViec.layNguoiDung(request);
        String    ghiChu      = ThamSoRequest.layString(request, "ghi_chu");
        String    phuongThuc  = ThamSoRequest.layString(request, "phuong_thuc");
        double    tongTien    = tinhTongTien(gioHang);

        // Ghép ghi chú + phương thức thanh toán
        String ghiChuDayDu = "[" + phuongThuc + "]" + (ghiChu.isEmpty() ? "" : " " + ghiChu);

        // Bước 1: Tạo hóa đơn
        HoaDon hoaDon = new HoaDon(0, nguoiDung.getMaNguoiDung(),
            null, tongTien, "Đã thanh toán", ghiChuDayDu);
        hoaDonDAO.them(hoaDon);
        int maHoaDon = hoaDon.getMaHoaDon();

        // Bước 2: Lưu chi tiết từng món
        for (MonHangGioHang mon : gioHang) {
            ChiTietHoaDon chiTiet = new ChiTietHoaDon(0, maHoaDon,
                mon.getSanPham().getMaSanPham(),
                mon.getSize(), mon.getSoLuong(),
                mon.getSanPham().getGiaBan(),
                mon.getSanPham().getGiaBan() * mon.getSoLuong());
            chiTietDAO.them(chiTiet);
            int maChiTiet = chiTiet.getMaChiTiet();

            // Bước 3: Lưu topping
            for (Topping tp : mon.getDanhSachTopping()) {
                ChiTietTopping ct = new ChiTietTopping(
                    maChiTiet, tp.getMaTopping(), 1, tp.getGia());
                chiTietTpDAO.them(ct);
            }
        }

        // Bước 4: Xóa giỏ hàng
        luuGioHang(request, new ArrayList<>());
        response.sendRedirect(request.getContextPath()
            + "/banhang/hoadon?thanh_cong=" + maHoaDon);
    }

    // ── Helpers ────────────────────────────────────────────────────
    @SuppressWarnings("unchecked")
    private List<MonHangGioHang> layGioHang(HttpServletRequest request) {
        HttpSession phien = request.getSession();
        List<MonHangGioHang> gio = (List<MonHangGioHang>)
            phien.getAttribute(KHOA_GIO_HANG);
        if (gio == null) {
            gio = new ArrayList<>();
            phien.setAttribute(KHOA_GIO_HANG, gio);
        }
        return gio;
    }

    private void luuGioHang(HttpServletRequest request, List<MonHangGioHang> gio) {
        request.getSession().setAttribute(KHOA_GIO_HANG, gio);
    }

    private double tinhTongTien(List<MonHangGioHang> gio) {
        return gio.stream().mapToDouble(MonHangGioHang::getThanhTien).sum();
    }
}
