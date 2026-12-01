package filter;

import tiencich.PhienLamViec;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Bộ lọc xác thực: bảo vệ các trang yêu cầu đăng nhập
 * - Chưa đăng nhập → chuyển về trang đăng nhập
 * - Truy cập /quantri/* mà không phải Admin → báo lỗi 403
 */
@WebFilter({"/banhang/*", "/quantri/*"})
public class LocXacThuc implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest  request  = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        // Bước 1: Kiểm tra đã đăng nhập chưa
        if (!PhienLamViec.daDangNhap(request)) {
            response.sendRedirect(request.getContextPath() + "/xacthuc?hanh_dong=dangnhap");
            return;
        }

        // Bước 2: Trang quản trị chỉ dành cho Admin
        String duongDan = request.getRequestURI();
        if (duongDan.contains("/quantri/") && !PhienLamViec.laAdmin(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN,
                "Bạn không có quyền truy cập trang quản trị!");
            return;
        }

        chain.doFilter(request, response);
    }
}
