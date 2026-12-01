package servlet;

import dao.ThongBaoDAO;
import entity.ThongBao;
import tiencich.ThamSoRequest;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * Servlet quản lý thông báo
 * Admin: /quantri/thongbao  → thêm/sửa/xóa
 * Staff: /banhang/thongbao  → xem danh sách + đánh dấu đã đọc
 */
@WebServlet({"/quantri/thongbao", "/banhang/thongbao"})
public class ThongBaoServlet extends HttpServlet {

    private final ThongBaoDAO thongBaoDAO = new ThongBaoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String hanhDong = ThamSoRequest.layString(request, "hanh_dong");
        String duongDan = request.getServletPath();

        // Đánh dấu tất cả là đã đọc khi mở trang xem
        thongBaoDAO.danhDauDaDoc();

        if ("sua".equals(hanhDong)) {
            int ma = ThamSoRequest.layInt(request, "ma");
            request.setAttribute("thongBaoDangSua", thongBaoDAO.layTheoMa(ma));
        }

        request.setAttribute("danhSachThongBao", thongBaoDAO.layTatCa());

        // Admin vào trang quản lý, Staff vào trang xem
        if (duongDan.contains("/quantri/")) {
            request.getRequestDispatcher(
                "/WEB-INF/views/quantri/thongbao.jsp").forward(request, response);
        } else {
            request.getRequestDispatcher(
                "/WEB-INF/views/banhang/thongbao.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String hanhDong = ThamSoRequest.layString(request, "hanh_dong");

        switch (hanhDong) {
            case "them" -> {
                ThongBao tb = new ThongBao(0,
                    ThamSoRequest.layString(request, "tieu_de"),
                    ThamSoRequest.layString(request, "noi_dung"),
                    null, false);
                thongBaoDAO.them(tb);
                response.sendRedirect(request.getContextPath() +
                    "/quantri/thongbao?thanh_cong=them");
            }
            case "sua" -> {
                ThongBao tb = new ThongBao(
                    ThamSoRequest.layInt(request, "ma_thong_bao"),
                    ThamSoRequest.layString(request, "tieu_de"),
                    ThamSoRequest.layString(request, "noi_dung"),
                    null, false);
                thongBaoDAO.sua(tb);
                response.sendRedirect(request.getContextPath() +
                    "/quantri/thongbao?thanh_cong=sua");
            }
            case "xoa" -> {
                thongBaoDAO.xoa(ThamSoRequest.layInt(request, "ma_thong_bao"));
                response.sendRedirect(request.getContextPath() +
                    "/quantri/thongbao?thanh_cong=xoa");
            }
        }
    }
}
