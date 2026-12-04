package tiencich;

import java.sql.*;

/**
 * Lớp tiện ích kết nối và thao tác với Cơ sở dữ liệu SQL Server
 */
public class KetNoiCSDL {

    // ── Thông tin kết nối ──────────────────────────────────────
private static final String URL = System.getenv().getOrDefault(
    "DB_URL",
    "jdbc:sqlserver://localhost:1433;databaseName=MilkteaShop;encrypt=false"
);

private static final String TAI_KHOAN = System.getenv().getOrDefault(
    "DB_USERNAME",
    "sa"
);

private static final String MAT_KHAU = System.getenv().getOrDefault(
    "DB_PASSWORD",
    "12345"
);

    // Nạp driver khi class được load
    static {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Không tìm thấy JDBC Driver SQL Server!", e);
        }
    }

    /** Lấy kết nối đến CSDL */
    public static Connection layKetNoi() throws SQLException {
        return DriverManager.getConnection(URL, TAI_KHOAN, MAT_KHAU);
    }

    /** Đặt tham số cho PreparedStatement */
    private static void datThamSo(PreparedStatement ps, Object... thamSo) throws SQLException {
        if (thamSo != null) {
            for (int i = 0; i < thamSo.length; i++) {
                ps.setObject(i + 1, thamSo[i]);
            }
        }
    }

    /**
     * Thực thi câu lệnh INSERT, UPDATE, DELETE
     * @return số dòng bị ảnh hưởng
     */
    public static int thucThiCapNhat(String sql, Object... thamSo) {
        try (Connection conn = layKetNoi();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            datThamSo(ps, thamSo);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * Thực thi INSERT và trả về khóa chính tự sinh
     * @return mã tự tăng vừa insert, -1 nếu lỗi
     */
    public static int themMoiLayMa(String sql, Object... thamSo) {
        try (Connection conn = layKetNoi();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            datThamSo(ps, thamSo);
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    /**
     * Thực thi câu lệnh SELECT
     * Lưu ý: Người gọi phải tự đóng ResultSet sau khi dùng xong
     */
    public static ResultSet thucThiTrayCau(String sql, Object... thamSo) {
        try {
            Connection conn = layKetNoi();
            PreparedStatement ps = conn.prepareStatement(sql);
            datThamSo(ps, thamSo);
            return ps.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    /** Đóng các tài nguyên JDBC */
    public static void dong(AutoCloseable... taiNguyen) {
        for (AutoCloseable tn : taiNguyen) {
            if (tn != null) {
                try { tn.close(); } catch (Exception e) { e.printStackTrace(); }
            }
        }
    }
}
