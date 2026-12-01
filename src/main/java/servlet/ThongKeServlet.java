package servlet;

import tiencich.KetNoiCSDL;
import tiencich.ThamSoRequest;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.ResultSet;
import java.util.*;

/** Servlet thống kê doanh thu (Admin) */
@WebServlet("/quantri/thongke")
public class ThongKeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Calendar lich = Calendar.getInstance();
        int thang = ThamSoRequest.layInt(request, "thang");
        int nam   = ThamSoRequest.layInt(request, "nam");
        String ngayLoc = ThamSoRequest.layString(request, "ngay");

        if (thang == 0) thang = lich.get(Calendar.MONTH) + 1;
        if (nam   == 0) nam   = lich.get(Calendar.YEAR);

        // ── Thống kê theo NGÀY cụ thể ─────────────────────────────
        List<Map<String,Object>> doanhThuTheoGio = new ArrayList<>();
        double tongDoanhThuNgay = 0; int tongDonNgay = 0;

        if (!ngayLoc.isEmpty()) {
            String sqlGio =
                "SELECT DATEPART(HOUR, OrderDate) AS Gio, " +
                "COUNT(*) AS SoDon, SUM(TotalAmount) AS DoanhThu " +
                "FROM ORDER_TABLE WHERE Status=N'Đã thanh toán' " +
                "AND CONVERT(DATE, OrderDate) = ? " +
                "GROUP BY DATEPART(HOUR, OrderDate) ORDER BY Gio";

            ResultSet rs = KetNoiCSDL.thucThiTrayCau(sqlGio, ngayLoc);
            try {
                while (rs != null && rs.next()) {
                    Map<String,Object> dong = new LinkedHashMap<>();
                    int gio = rs.getInt("Gio");
                    dong.put("gio",       String.format("%02d:00 - %02d:00", gio, gio+1));
                    dong.put("so_don",    rs.getInt("SoDon"));
                    dong.put("doanh_thu", rs.getDouble("DoanhThu"));
                    doanhThuTheoGio.add(dong);
                    tongDoanhThuNgay += rs.getDouble("DoanhThu");
                    tongDonNgay      += rs.getInt("SoDon");
                }
            } catch (Exception e) { e.printStackTrace(); }
            finally { KetNoiCSDL.dong(rs); }
        }

        // ── Thống kê theo NGÀY trong tháng ────────────────────────
        String sqlTheoNgay =
            "SELECT CONVERT(DATE,OrderDate) AS Ngay, " +
            "COUNT(*) AS SoDon, SUM(TotalAmount) AS DoanhThu " +
            "FROM ORDER_TABLE WHERE Status=N'Đã thanh toán' " +
            "AND MONTH(OrderDate)=? AND YEAR(OrderDate)=? " +
            "GROUP BY CONVERT(DATE,OrderDate) ORDER BY Ngay";

        List<Map<String,Object>> doanhThuTheoNgay = new ArrayList<>();
        double tongDoanhThu = 0; int tongSoDon = 0;

        ResultSet rs1 = KetNoiCSDL.thucThiTrayCau(sqlTheoNgay, thang, nam);
        try {
            while (rs1 != null && rs1.next()) {
                Map<String,Object> dong = new LinkedHashMap<>();
                dong.put("ngay",      rs1.getString("Ngay"));
                dong.put("so_don",    rs1.getInt("SoDon"));
                dong.put("doanh_thu", rs1.getDouble("DoanhThu"));
                doanhThuTheoNgay.add(dong);
                tongDoanhThu += rs1.getDouble("DoanhThu");
                tongSoDon    += rs1.getInt("SoDon");
            }
        } catch (Exception e) { e.printStackTrace(); }
        finally { KetNoiCSDL.dong(rs1); }

        // ── Top 5 sản phẩm bán chạy ───────────────────────────────
        String sqlTop =
            "SELECT TOP 5 p.ProductName AS TenSP, SUM(od.Quantity) AS SoLuong, " +
            "SUM(od.SubTotal) AS DoanhThu " +
            "FROM ORDER_DETAIL od JOIN PRODUCT p ON od.ProductID=p.ProductID " +
            "JOIN ORDER_TABLE o ON od.OrderID=o.OrderID " +
            "WHERE o.Status=N'Đã thanh toán' " +
            "AND MONTH(o.OrderDate)=? AND YEAR(o.OrderDate)=? " +
            "GROUP BY p.ProductName ORDER BY SoLuong DESC";

        List<Map<String,Object>> topSanPham = new ArrayList<>();
        ResultSet rs2 = KetNoiCSDL.thucThiTrayCau(sqlTop, thang, nam);
        try {
            while (rs2 != null && rs2.next()) {
                Map<String,Object> dong = new LinkedHashMap<>();
                dong.put("ten_san_pham", rs2.getString("TenSP"));
                dong.put("so_luong",     rs2.getInt("SoLuong"));
                dong.put("doanh_thu",    rs2.getDouble("DoanhThu"));
                topSanPham.add(dong);
            }
        } catch (Exception e) { e.printStackTrace(); }
        finally { KetNoiCSDL.dong(rs2); }

        // ── Doanh thu theo nhân viên ──────────────────────────────
        String sqlNV =
            "SELECT u.FullName AS HoTen, COUNT(*) AS SoDon, SUM(o.TotalAmount) AS DoanhThu " +
            "FROM ORDER_TABLE o JOIN USERS u ON o.UserID=u.UserID " +
            "WHERE o.Status=N'Đã thanh toán' " +
            "AND MONTH(o.OrderDate)=? AND YEAR(o.OrderDate)=? " +
            "GROUP BY u.FullName ORDER BY DoanhThu DESC";

        List<Map<String,Object>> doanhThuNV = new ArrayList<>();
        ResultSet rs3 = KetNoiCSDL.thucThiTrayCau(sqlNV, thang, nam);
        try {
            while (rs3 != null && rs3.next()) {
                Map<String,Object> dong = new LinkedHashMap<>();
                dong.put("ho_ten",    rs3.getString("HoTen"));
                dong.put("so_don",    rs3.getInt("SoDon"));
                dong.put("doanh_thu", rs3.getDouble("DoanhThu"));
                doanhThuNV.add(dong);
            }
        } catch (Exception e) { e.printStackTrace(); }
        finally { KetNoiCSDL.dong(rs3); }

        // Truyền sang JSP
        request.setAttribute("doanhThuTheoGio",   doanhThuTheoGio);
        request.setAttribute("tongDoanhThuNgay",   tongDoanhThuNgay);
        request.setAttribute("tongDonNgay",        tongDonNgay);
        request.setAttribute("ngayLoc",            ngayLoc);
        request.setAttribute("doanhThuTheoNgay",   doanhThuTheoNgay);
        request.setAttribute("topSanPham",         topSanPham);
        request.setAttribute("doanhThuNhanVien",   doanhThuNV);
        request.setAttribute("tongDoanhThu",       tongDoanhThu);
        request.setAttribute("tongSoDon",          tongSoDon);
        request.setAttribute("thang",              thang);
        request.setAttribute("nam",                nam);

        request.getRequestDispatcher("/WEB-INF/views/quantri/thongke.jsp")
               .forward(request, response);
    }
}
