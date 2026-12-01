package servlet;

import dao.NguoiDungDAO;
import entity.NguoiDung;
import tiencich.BaoMat;
import tiencich.PhienLamViec;
import tiencich.ThamSoRequest;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet xử lý đăng nhập và đăng xuất
 */
@WebServlet("/xacthuc")
public class XacThucServlet extends HttpServlet {

private final NguoiDungDAO nguoiDungDAO;

// Constructor mặc định dùng khi chạy ứng dụng trên Tomcat
public XacThucServlet() {
    this(new NguoiDungDAO());
}

// Constructor hỗ trợ Unit Test
XacThucServlet(NguoiDungDAO nguoiDungDAO) {
    this.nguoiDungDAO = nguoiDungDAO;
}

    /** GET: hiển thị trang đăng nhập hoặc xử lý đăng xuất */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String hanhDong = ThamSoRequest.layString(request, "hanh_dong");

        // Xử lý đăng xuất
        if ("dangxuat".equals(hanhDong)) {
            PhienLamViec.xoaPhien(request);
            response.sendRedirect(request.getContextPath() + "/xacthuc?hanh_dong=dangnhap&thong_bao=dangxuat");
            return;
        }

        // Nếu đã đăng nhập rồi thì vào thẳng trang bán hàng
        if (PhienLamViec.daDangNhap(request)) {
            response.sendRedirect(request.getContextPath() + "/banhang/hoadon");
            return;
        }

        // Hiển thị trang đăng nhập
        request.getRequestDispatcher("/WEB-INF/views/xacthuc/dangnhap.jsp")
               .forward(request, response);
    }

    /** POST: xử lý form đăng nhập */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String tenDangNhap = ThamSoRequest.layString(request, "ten_dang_nhap");
        String matKhau     = ThamSoRequest.layString(request, "mat_khau");

        // Kiểm tra dữ liệu đầu vào
        if (tenDangNhap.isEmpty() || matKhau.isEmpty()) {
            request.setAttribute("loi", "Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu!");
            request.getRequestDispatcher("/WEB-INF/views/xacthuc/dangnhap.jsp")
                   .forward(request, response);
            return;
        }

        // Tìm người dùng theo tên đăng nhập
        NguoiDung nguoiDung = nguoiDungDAO.layTheoTenDangNhap(tenDangNhap);

        // Kiểm tra mật khẩu (so sánh với MD5)
        if (nguoiDung == null || !BaoMat.xacMinhMatKhau(matKhau, nguoiDung.getMatKhau())) {
            request.setAttribute("loi", "Tên đăng nhập hoặc mật khẩu không đúng!");
            request.getRequestDispatcher("/WEB-INF/views/xacthuc/dangnhap.jsp")
                   .forward(request, response);
            return;
        }

        // Đăng nhập thành công → lưu vào phiên
        PhienLamViec.luuNguoiDung(request, nguoiDung);
        response.sendRedirect(request.getContextPath() + "/banhang/hoadon");
    }
}
