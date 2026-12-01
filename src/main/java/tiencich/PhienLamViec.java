package tiencich;

import entity.NguoiDung;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

/**
 * Lớp tiện ích quản lý phiên đăng nhập (Session)
 */
public class PhienLamViec {

    private static final String KHOA_PHIEN = "NGUOI_DUNG_DANG_NHAP";

    /** Lưu thông tin người dùng vào session sau khi đăng nhập thành công */
    public static void luuNguoiDung(HttpServletRequest request, NguoiDung nguoiDung) {
        request.getSession().setAttribute(KHOA_PHIEN, nguoiDung);
    }

    /** Lấy thông tin người dùng đang đăng nhập từ session */
    public static NguoiDung layNguoiDung(HttpServletRequest request) {
        HttpSession phien = request.getSession(false);
        if (phien == null) return null;
        return (NguoiDung) phien.getAttribute(KHOA_PHIEN);
    }

    /** Kiểm tra người dùng đã đăng nhập chưa */
    public static boolean daDangNhap(HttpServletRequest request) {
        return layNguoiDung(request) != null;
    }

    /** Kiểm tra người dùng có quyền Admin không */
    public static boolean laAdmin(HttpServletRequest request) {
        NguoiDung nd = layNguoiDung(request);
        return nd != null && nd.isAdmin();
    }

    /** Xóa phiên đăng nhập (đăng xuất) */
    public static void xoaPhien(HttpServletRequest request) {
        HttpSession phien = request.getSession(false);
        if (phien != null) {
            phien.removeAttribute(KHOA_PHIEN);
        }
    }
}
