package dao;

import entity.HoaDon;
import tiencich.KetNoiCSDL;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO: Thao tác dữ liệu Hóa đơn bán hàng
 */
public class HoaDonDAO implements GiaoDienChung<HoaDon, Integer> {

    private HoaDon chuyenDoi(ResultSet rs) throws Exception {
        return new HoaDon(
            rs.getInt("OrderID"),
            rs.getInt("UserID"),
            rs.getTimestamp("OrderDate"),
            rs.getDouble("TotalAmount"),
            rs.getString("Status"),
            rs.getString("Note")
        );
    }

    @Override
    public HoaDon them(HoaDon hd) {
        String sql = "INSERT INTO ORDER_TABLE(UserID,TotalAmount,Status,Note) VALUES(?,?,?,?)";
        int maMoi = KetNoiCSDL.themMoiLayMa(sql,
            hd.getMaNguoiDung(), hd.getTongTien(), hd.getTrangThai(), hd.getGhiChu());
        hd.setMaHoaDon(maMoi);
        return hd;
    }

    @Override
    public HoaDon sua(HoaDon hd) {
        String sql = "UPDATE ORDER_TABLE SET TotalAmount=?,Status=?,Note=? WHERE OrderID=?";
        KetNoiCSDL.thucThiCapNhat(sql, hd.getTongTien(), hd.getTrangThai(), hd.getGhiChu(), hd.getMaHoaDon());
        return hd;
    }

    /** Chỉ cập nhật trạng thái hóa đơn */
    public int capNhatTrangThai(int maHoaDon, String trangThai) {
        return KetNoiCSDL.thucThiCapNhat(
            "UPDATE ORDER_TABLE SET Status=? WHERE OrderID=?", trangThai, maHoaDon);
    }

    @Override
    public int xoa(Integer ma) {
        return KetNoiCSDL.thucThiCapNhat("DELETE FROM ORDER_TABLE WHERE OrderID=?", ma);
    }

    @Override
    public List<HoaDon> layTatCa() {
        return layTheoCauSQL("SELECT * FROM ORDER_TABLE ORDER BY OrderDate DESC");
    }

    @Override
    public HoaDon layTheoMa(Integer ma) {
        List<HoaDon> ds = layTheoCauSQL("SELECT * FROM ORDER_TABLE WHERE OrderID=?", ma);
        return ds.isEmpty() ? null : ds.get(0);
    }

    /** Thống kê doanh thu theo ngày/tháng/năm */
    public List<HoaDon> layTheoThang(int thang, int nam) {
        String sql = "SELECT * FROM ORDER_TABLE WHERE Status=N'Đã thanh toán' " +
                     "AND MONTH(OrderDate)=? AND YEAR(OrderDate)=? ORDER BY OrderDate DESC";
        return layTheoCauSQL(sql, thang, nam);
    }

    @Override
    public List<HoaDon> layTheoCauSQL(String sql, Object... giaTri) {
        List<HoaDon> danhSach = new ArrayList<>();
        ResultSet rs = KetNoiCSDL.thucThiTrayCau(sql, giaTri);
        try {
            while (rs != null && rs.next()) danhSach.add(chuyenDoi(rs));
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            KetNoiCSDL.dong(rs);
        }
        return danhSach;
    }
}
