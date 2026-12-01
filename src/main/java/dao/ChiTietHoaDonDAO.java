package dao;

import entity.ChiTietHoaDon;
import tiencich.KetNoiCSDL;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO: Thao tác dữ liệu Chi tiết hóa đơn
 */
public class ChiTietHoaDonDAO implements GiaoDienChung<ChiTietHoaDon, Integer> {

    private ChiTietHoaDon chuyenDoi(ResultSet rs) throws Exception {
        return new ChiTietHoaDon(
            rs.getInt("OrderDetailID"),
            rs.getInt("OrderID"),
            rs.getInt("ProductID"),
            rs.getString("Size"),
            rs.getInt("Quantity"),
            rs.getDouble("UnitPrice"),
            rs.getDouble("SubTotal")
        );
    }

    @Override
    public ChiTietHoaDon them(ChiTietHoaDon ct) {
        String sql = "INSERT INTO ORDER_DETAIL(OrderID,ProductID,Size,Quantity,UnitPrice,SubTotal) VALUES(?,?,?,?,?,?)";
        int maMoi = KetNoiCSDL.themMoiLayMa(sql,
            ct.getMaHoaDon(), ct.getMaSanPham(), ct.getSize(),
            ct.getSoLuong(), ct.getDonGia(), ct.getThanhTien());
        ct.setMaChiTiet(maMoi);
        return ct;
    }

    @Override
    public ChiTietHoaDon sua(ChiTietHoaDon ct) {
        String sql = "UPDATE ORDER_DETAIL SET SoLuong=?,DonGia=?,ThanhTien=? WHERE OrderDetailID=?";
        KetNoiCSDL.thucThiCapNhat(sql, ct.getSoLuong(), ct.getDonGia(), ct.getThanhTien(), ct.getMaChiTiet());
        return ct;
    }

    @Override
    public int xoa(Integer ma) {
        return KetNoiCSDL.thucThiCapNhat("DELETE FROM ORDER_DETAIL WHERE OrderDetailID=?", ma);
    }

    /** Xóa toàn bộ chi tiết theo mã hóa đơn */
    public int xoaTheoHoaDon(int maHoaDon) {
        return KetNoiCSDL.thucThiCapNhat("DELETE FROM ORDER_DETAIL WHERE OrderID=?", maHoaDon);
    }

    @Override
    public List<ChiTietHoaDon> layTatCa() {
        return layTheoCauSQL("SELECT * FROM ORDER_DETAIL");
    }

    @Override
    public ChiTietHoaDon layTheoMa(Integer ma) {
        List<ChiTietHoaDon> ds = layTheoCauSQL("SELECT * FROM ORDER_DETAIL WHERE OrderDetailID=?", ma);
        return ds.isEmpty() ? null : ds.get(0);
    }

    /** Lấy tất cả chi tiết theo mã hóa đơn */
    public List<ChiTietHoaDon> layTheoHoaDon(int maHoaDon) {
        return layTheoCauSQL("SELECT * FROM ORDER_DETAIL WHERE OrderID=?", maHoaDon);
    }

    @Override
    public List<ChiTietHoaDon> layTheoCauSQL(String sql, Object... giaTri) {
        List<ChiTietHoaDon> danhSach = new ArrayList<>();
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
