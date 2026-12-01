package tiencich;

import jakarta.servlet.http.HttpServletRequest;

/**
 * Lớp tiện ích đọc tham số từ HTTP Request
 */
public class ThamSoRequest {

    /** Lấy giá trị String từ request, trả về "" nếu null */
    public static String layString(HttpServletRequest request, String ten) {
        String gia_tri = request.getParameter(ten);
        return (gia_tri != null) ? gia_tri.trim() : "";
    }

    /** Lấy giá trị int từ request, trả về 0 nếu lỗi */
    public static int layInt(HttpServletRequest request, String ten) {
        try {
            return Integer.parseInt(layString(request, ten));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /** Lấy giá trị double từ request, trả về 0 nếu lỗi */
    public static double layDouble(HttpServletRequest request, String ten) {
        try {
            return Double.parseDouble(layString(request, ten));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /** Lấy giá trị boolean từ request (dùng cho checkbox) */
    public static boolean layBoolean(HttpServletRequest request, String ten) {
        String gia_tri = request.getParameter(ten);
        return "on".equals(gia_tri) || "true".equals(gia_tri) || "1".equals(gia_tri);
    }
}
