package servlet;

import dao.*;
import entity.*;
import tiencich.BaoMat;
import tiencich.KiemTraSanPham;
import tiencich.ThamSoRequest;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/** Servlet quản lý danh mục, sản phẩm, topping, nhân viên (Admin) */
@WebServlet({"/quantri/danhmuc", "/quantri/sanpham", "/quantri/topping", "/quantri/nhanvien"})
public class QuanTriServlet extends HttpServlet {

    private final DanhMucDAO  danhMucDAO  = new DanhMucDAO();
    private final SanPhamDAO  sanPhamDAO  = new SanPhamDAO();
    private final ToppingDAO  toppingDAO  = new ToppingDAO();
    private final NguoiDungDAO nguoiDungDAO = new NguoiDungDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String duongDan  = request.getServletPath();
        String hanhDong  = ThamSoRequest.layString(request, "hanh_dong");

        switch (duongDan) {
            case "/quantri/danhmuc" -> {
                if ("sua".equals(hanhDong))
                    request.setAttribute("danhMucDangSua", danhMucDAO.layTheoMa(ThamSoRequest.layInt(request, "ma")));
                request.setAttribute("danhSachDanhMuc", danhMucDAO.layTatCa());
                request.getRequestDispatcher("/WEB-INF/views/quantri/danhmuc.jsp").forward(request, response);
            }
            case "/quantri/sanpham" -> {
                if ("sua".equals(hanhDong))
                    request.setAttribute("sanPhamDangSua", sanPhamDAO.layTheoMa(ThamSoRequest.layInt(request, "ma")));
                request.setAttribute("danhSachSanPham", sanPhamDAO.layTatCa());
                request.setAttribute("danhSachDanhMuc", danhMucDAO.layTatCa());
                request.getRequestDispatcher("/WEB-INF/views/quantri/sanpham.jsp").forward(request, response);
            }
            case "/quantri/topping" -> {
                if ("sua".equals(hanhDong))
                    request.setAttribute("toppingDangSua", toppingDAO.layTheoMa(ThamSoRequest.layInt(request, "ma")));
                request.setAttribute("danhSachTopping", toppingDAO.layTatCa());
                request.getRequestDispatcher("/WEB-INF/views/quantri/topping.jsp").forward(request, response);
            }
            case "/quantri/nhanvien" -> {
                if ("sua".equals(hanhDong))
                    request.setAttribute("nhanVienDangSua", nguoiDungDAO.layTheoMa(ThamSoRequest.layInt(request, "ma")));
                request.setAttribute("danhSachNhanVien", nguoiDungDAO.layTatCa());
                request.getRequestDispatcher("/WEB-INF/views/quantri/nhanvien.jsp").forward(request, response);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String duongDan = request.getServletPath();
        String hanhDong = ThamSoRequest.layString(request, "hanh_dong");

        switch (duongDan) {
            case "/quantri/danhmuc"  -> xuLyDanhMuc(hanhDong, request, response);
            case "/quantri/sanpham"  -> xuLySanPham(hanhDong, request, response);
            case "/quantri/topping"  -> xuLyTopping(hanhDong, request, response);
            case "/quantri/nhanvien" -> xuLyNhanVien(hanhDong, request, response);
        }
    }

    private void xuLyDanhMuc(String hanhDong, HttpServletRequest req, HttpServletResponse res) throws IOException {
        switch (hanhDong) {
            case "them" -> {
                danhMucDAO.them(new DanhMuc(0,
                    ThamSoRequest.layString(req, "ten_danh_muc"),
                    ThamSoRequest.layString(req, "mo_ta"),
                    ThamSoRequest.layBoolean(req, "trang_thai")));
                res.sendRedirect(req.getContextPath() + "/quantri/danhmuc?thanh_cong=them");
            }
            case "sua" -> {
                danhMucDAO.sua(new DanhMuc(
                    ThamSoRequest.layInt(req, "ma_danh_muc"),
                    ThamSoRequest.layString(req, "ten_danh_muc"),
                    ThamSoRequest.layString(req, "mo_ta"),
                    ThamSoRequest.layBoolean(req, "trang_thai")));
                res.sendRedirect(req.getContextPath() + "/quantri/danhmuc?thanh_cong=sua");
            }
            case "xoa" -> {
                int ma = ThamSoRequest.layInt(req, "ma_danh_muc");
                if (danhMucDAO.demSanPhamTheoDanhMuc(ma) > 0) {
                    res.sendRedirect(req.getContextPath() + "/quantri/danhmuc?loi=co_san_pham");
                } else {
                    danhMucDAO.xoa(ma);
                    res.sendRedirect(req.getContextPath() + "/quantri/danhmuc?thanh_cong=xoa");
                }
            }
        }
    }

    private void xuLySanPham(String hanhDong, HttpServletRequest req, HttpServletResponse res) throws IOException {
        switch (hanhDong) {
            case "them" -> {
                SanPham sanPham = new SanPham(0,
                    ThamSoRequest.layInt(req, "ma_danh_muc"),
                    ThamSoRequest.layString(req, "ten_san_pham"),
                    ThamSoRequest.layDouble(req, "gia_ban"),
                    ThamSoRequest.layString(req, "hinh_anh"),
                    ThamSoRequest.layString(req, "mo_ta"),
                    ThamSoRequest.layBoolean(req, "trang_thai"));
                try {
                    KiemTraSanPham.kiemTra(sanPham.getTenSanPham(), sanPham.getGiaBan());
                } catch (IllegalArgumentException e) {
                    res.sendRedirect(req.getContextPath() + "/quantri/sanpham?loi=du_lieu_khong_hop_le");
                    return;
                }
                sanPhamDAO.them(sanPham);
                res.sendRedirect(req.getContextPath() + "/quantri/sanpham?thanh_cong=them");
            }
            case "sua" -> {
                SanPham sanPham = new SanPham(
                    ThamSoRequest.layInt(req, "ma_san_pham"),
                    ThamSoRequest.layInt(req, "ma_danh_muc"),
                    ThamSoRequest.layString(req, "ten_san_pham"),
                    ThamSoRequest.layDouble(req, "gia_ban"),
                    ThamSoRequest.layString(req, "hinh_anh"),
                    ThamSoRequest.layString(req, "mo_ta"),
                    ThamSoRequest.layBoolean(req, "trang_thai"));
                try {
                    KiemTraSanPham.kiemTra(sanPham.getTenSanPham(), sanPham.getGiaBan());
                } catch (IllegalArgumentException e) {
                    res.sendRedirect(req.getContextPath() + "/quantri/sanpham?loi=du_lieu_khong_hop_le");
                    return;
                }
                sanPhamDAO.sua(sanPham);
                res.sendRedirect(req.getContextPath() + "/quantri/sanpham?thanh_cong=sua");
            }
            case "xoa" -> {
                sanPhamDAO.xoa(ThamSoRequest.layInt(req, "ma_san_pham"));
                res.sendRedirect(req.getContextPath() + "/quantri/sanpham?thanh_cong=xoa");
            }
        }
    }

    private void xuLyTopping(String hanhDong, HttpServletRequest req, HttpServletResponse res) throws IOException {
        switch (hanhDong) {
            case "them" -> {
                toppingDAO.them(new Topping(0,
                    ThamSoRequest.layString(req, "ten_topping"),
                    ThamSoRequest.layDouble(req, "gia"),
                    ThamSoRequest.layBoolean(req, "trang_thai")));
                res.sendRedirect(req.getContextPath() + "/quantri/topping?thanh_cong=them");
            }
            case "sua" -> {
                toppingDAO.sua(new Topping(
                    ThamSoRequest.layInt(req, "ma_topping"),
                    ThamSoRequest.layString(req, "ten_topping"),
                    ThamSoRequest.layDouble(req, "gia"),
                    ThamSoRequest.layBoolean(req, "trang_thai")));
                res.sendRedirect(req.getContextPath() + "/quantri/topping?thanh_cong=sua");
            }
            case "xoa" -> {
                toppingDAO.xoa(ThamSoRequest.layInt(req, "ma_topping"));
                res.sendRedirect(req.getContextPath() + "/quantri/topping?thanh_cong=xoa");
            }
        }
    }

    private void xuLyNhanVien(String hanhDong, HttpServletRequest req, HttpServletResponse res) throws IOException {
        switch (hanhDong) {
            case "them" -> {
                String matKhau = BaoMat.maHoaMD5(ThamSoRequest.layString(req, "mat_khau"));
                nguoiDungDAO.them(new NguoiDung(0,
                    ThamSoRequest.layString(req, "ten_dang_nhap"),
                    matKhau,
                    ThamSoRequest.layString(req, "ho_ten"),
                    ThamSoRequest.layString(req, "so_dien_thoai"),
                    ThamSoRequest.layString(req, "vai_tro"),
                    true, null));
                res.sendRedirect(req.getContextPath() + "/quantri/nhanvien?thanh_cong=them");
            }
            case "sua" -> {
                NguoiDung nd = nguoiDungDAO.layTheoMa(ThamSoRequest.layInt(req, "ma_nguoi_dung"));
                String matKhauMoi = ThamSoRequest.layString(req, "mat_khau");
                nd.setHoTen(ThamSoRequest.layString(req, "ho_ten"));
                nd.setSoDienThoai(ThamSoRequest.layString(req, "so_dien_thoai"));
                nd.setVaiTro(ThamSoRequest.layString(req, "vai_tro"));
                nd.setTrangThai(ThamSoRequest.layBoolean(req, "trang_thai"));
                if (!matKhauMoi.isEmpty()) nd.setMatKhau(BaoMat.maHoaMD5(matKhauMoi));
                nguoiDungDAO.sua(nd);
                res.sendRedirect(req.getContextPath() + "/quantri/nhanvien?thanh_cong=sua");
            }
            case "khoa" -> {
                nguoiDungDAO.capNhatTrangThai(ThamSoRequest.layInt(req, "ma_nguoi_dung"), false);
                res.sendRedirect(req.getContextPath() + "/quantri/nhanvien?thanh_cong=khoa");
            }
            case "mo_khoa" -> {
                nguoiDungDAO.capNhatTrangThai(ThamSoRequest.layInt(req, "ma_nguoi_dung"), true);
                res.sendRedirect(req.getContextPath() + "/quantri/nhanvien?thanh_cong=mo_khoa");
            }
        }
    }
}
