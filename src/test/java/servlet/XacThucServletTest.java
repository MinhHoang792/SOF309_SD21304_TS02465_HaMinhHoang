package servlet;

import dao.NguoiDungDAO;
import entity.NguoiDung;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

import java.io.IOException;
import static org.mockito.Mockito.doThrow;

/**
 * Unit tests cho XacThucServlet.
 * Các test dùng Mockito để không cần chạy Tomcat hoặc kết nối SQL Server.
 */
class XacThucServletTest {

    private NguoiDungDAO nguoiDungDAO;
    private XacThucServlet servlet;
    private HttpServletRequest request;
    private HttpServletResponse response;
    private HttpSession session;
    private RequestDispatcher dispatcher;

    @BeforeEach
    void setUp() {
        nguoiDungDAO = mock(NguoiDungDAO.class);
        servlet = new XacThucServlet(nguoiDungDAO);

        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);
        session = mock(HttpSession.class);
        dispatcher = mock(RequestDispatcher.class);

        when(request.getRequestDispatcher(
                "/WEB-INF/views/xacthuc/dangnhap.jsp"))
                .thenReturn(dispatcher);
    }

    // ---------- GET ----------

    @Test
    void doGet_KhiChuaDangNhap_HienThiTrangDangNhap() throws Exception {
        when(request.getParameter("hanh_dong")).thenReturn(null);
        when(request.getSession(false)).thenReturn(null);

        servlet.doGet(request, response);

        verify(dispatcher).forward(request, response);
        verify(response, never()).sendRedirect(anyString());
    }

    @Test
    void doGet_KhiDaDangNhap_ChuyenDenTrangBanHang() throws Exception {
        when(request.getParameter("hanh_dong")).thenReturn(null);
        when(request.getSession(false)).thenReturn(session);
        when(session.getAttribute("NGUOI_DUNG_DANG_NHAP"))
                .thenReturn(taoNguoiDung());

        when(request.getContextPath()).thenReturn("/ungdung");

        servlet.doGet(request, response);

        verify(response).sendRedirect("/ungdung/banhang/hoadon");
        verify(dispatcher, never()).forward(request, response);
    }

    @Test
    void doGet_KhiDangXuat_XoaPhienVaChuyenVeDangNhap() throws Exception {
        when(request.getParameter("hanh_dong")).thenReturn("dangxuat");
        when(request.getSession(false)).thenReturn(session);
        when(request.getContextPath()).thenReturn("/ungdung");

        servlet.doGet(request, response);

        verify(session).removeAttribute("NGUOI_DUNG_DANG_NHAP");
        verify(response).sendRedirect(
                "/ungdung/xacthuc?hanh_dong=dangnhap&thong_bao=dangxuat");
    }

    // ---------- POST ----------

    @ParameterizedTest
    @CsvSource({
        "'',matkhau",
        "ten_dang_nhap,''",
        "'   ',matkhau",
        "ten_dang_nhap,'   '"
    })
    void doPost_ThieuThongTin_HienThiLoiVaKhongGoiDAO(
            String tenDangNhap, String matKhau) throws Exception {
             when(request.getParameter("ten_dang_nhap")).thenReturn(tenDangNhap);
        when(request.getParameter("mat_khau")).thenReturn(matKhau);

        servlet.doPost(request, response);

        verify(request).setAttribute(
                "loi", "Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu!");
        verify(dispatcher).forward(request, response);
        verifyNoInteractions(nguoiDungDAO);
        verify(response, never()).sendRedirect(anyString());
    }

    @Test
    void doPost_TaiKhoanKhongTonTai_HienThiLoiDangNhap() throws Exception {
        when(request.getParameter("ten_dang_nhap")).thenReturn("nhanvien");
        when(request.getParameter("mat_khau")).thenReturn("MatKhau123");
        when(nguoiDungDAO.layTheoTenDangNhap("nhanvien")).thenReturn(null);

        servlet.doPost(request, response);

        verify(request).setAttribute(
                "loi", "Tên đăng nhập hoặc mật khẩu không đúng!");
        verify(dispatcher).forward(request, response);
        verify(response, never()).sendRedirect(anyString());
    }

    @Test
    void doPost_SaiMatKhau_HienThiLoiDangNhap() throws Exception {
        NguoiDung nguoiDung = taoNguoiDung();
        nguoiDung.setMatKhau(tiencich.BaoMat.maHoaMD5("MatKhauDung"));

        when(request.getParameter("ten_dang_nhap")).thenReturn("nhanvien");
        when(request.getParameter("mat_khau")).thenReturn("MatKhauSai");
        when(nguoiDungDAO.layTheoTenDangNhap("nhanvien"))
                .thenReturn(nguoiDung);

        servlet.doPost(request, response);

        verify(request).setAttribute(
                "loi", "Tên đăng nhập hoặc mật khẩu không đúng!");
        verify(dispatcher).forward(request, response);
        verify(response, never()).sendRedirect(anyString());
    }

    @Test
    void doPost_DangNhapThanhCong_LuuNguoiDungVaoSessionVaChuyenTrang()
            throws Exception {
        NguoiDung nguoiDung = taoNguoiDung();
        nguoiDung.setMatKhau(tiencich.BaoMat.maHoaMD5("MatKhau123"));

        when(request.getParameter("ten_dang_nhap")).thenReturn("nhanvien");
        when(request.getParameter("mat_khau")).thenReturn("MatKhau123");
        when(nguoiDungDAO.layTheoTenDangNhap("nhanvien"))
                .thenReturn(nguoiDung);
        when(request.getSession()).thenReturn(session);
        when(request.getContextPath()).thenReturn("/ungdung");

        servlet.doPost(request, response);

        verify(session).setAttribute("NGUOI_DUNG_DANG_NHAP", nguoiDung);
        verify(response).sendRedirect("/ungdung/banhang/hoadon");
        verify(dispatcher, never()).forward(request, response);
    }

@Test
void doPost_KhiForwardPhatSinhIOException_NemNgoaiLe() throws Exception {
    // Arrange: thông tin đăng nhập bị bỏ trống
    when(request.getParameter("ten_dang_nhap")).thenReturn("");
    when(request.getParameter("mat_khau")).thenReturn("");

    // Giả lập lỗi IOException khi chuyển tiếp đến trang đăng nhập
    doThrow(new IOException("Loi forward"))
            .when(dispatcher)
            .forward(request, response);

    // Act & Assert
    assertThrows(IOException.class, () -> {
        servlet.doPost(request, response);
    });
}
    private NguoiDung taoNguoiDung() {
        return new NguoiDung(
                1,
                "nhanvien",
                tiencich.BaoMat.maHoaMD5("MatKhau123"),
                "Nhân viên kiểm thử",
                "0900000000",
                "STAFF",
                true,
                new java.util.Date()
        );
    }
}
