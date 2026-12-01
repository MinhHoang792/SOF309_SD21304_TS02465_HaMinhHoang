package servlet;

import dao.*;
import entity.*;
import tiencich.ThamSoRequest;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

/** Servlet lịch sử hóa đơn */
@WebServlet("/banhang/lichsu")
public class LichSuServlet extends HttpServlet {

    private final HoaDonDAO       hoaDonDAO  = new HoaDonDAO();
    private final ChiTietHoaDonDAO chiTietDAO = new ChiTietHoaDonDAO();
    private final ChiTietToppingDAO toppingDAO = new ChiTietToppingDAO();
    private final SanPhamDAO      sanPhamDAO  = new SanPhamDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<HoaDon> danhSachHoaDon = hoaDonDAO.layTatCa();
        request.setAttribute("danhSachHoaDon", danhSachHoaDon);

        int maHoaDon = ThamSoRequest.layInt(request, "ma_hoa_don");
        if (maHoaDon > 0) {
            request.setAttribute("hoaDonDangXem",  hoaDonDAO.layTheoMa(maHoaDon));
            request.setAttribute("danhSachChiTiet", chiTietDAO.layTheoHoaDon(maHoaDon));
            request.setAttribute("sanPhamDAO",      sanPhamDAO);
            request.setAttribute("chiTietToppingDAO", toppingDAO);
        }

        request.getRequestDispatcher("/WEB-INF/views/banhang/lichsu.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int maHoaDon  = ThamSoRequest.layInt(request, "ma_hoa_don");
        String trangThai = ThamSoRequest.layString(request, "trang_thai");
        hoaDonDAO.capNhatTrangThai(maHoaDon, trangThai);
        response.sendRedirect(request.getContextPath() + "/banhang/lichsu?ma_hoa_don=" + maHoaDon + "&thanh_cong=true");
    }
}
