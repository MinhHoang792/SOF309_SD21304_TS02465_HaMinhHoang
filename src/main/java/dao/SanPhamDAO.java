package dao;

import entity.SanPham;
import tiencich.KetNoiCSDL;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO: Thao tác dữ liệu Sản phẩm
 */
public class SanPhamDAO implements GiaoDienChung<SanPham, Integer> {

    private SanPham chuyenDoi(ResultSet rs) throws Exception {
        return new SanPham(
            rs.getInt("ProductID"),
            rs.getInt("CategoryID"),
            rs.getString("ProductName"),
            rs.getDouble("Price"),
            rs.getString("Image"),
            rs.getString("Description"),
            rs.getBoolean("Status")
        );
    }

    @Override
    public SanPham them(SanPham sp) {
        String sql = "INSERT INTO PRODUCT(CategoryID,ProductName,Price,Image,Description,Status) VALUES(?,?,?,?,?,?)";
        int maMoi = KetNoiCSDL.themMoiLayMa(sql,
            sp.getMaDanhMuc(), sp.getTenSanPham(), sp.getGiaBan(),
            sp.getHinhAnh(), sp.getMoTa(), sp.isTrangThai());
        sp.setMaSanPham(maMoi);
        return sp;
    }

    @Override
    public SanPham sua(SanPham sp) {
        String sql = "UPDATE PRODUCT SET CategoryID=?,ProductName=?,Price=?,Image=?,Description=?,Status=? WHERE ProductID=?";
        KetNoiCSDL.thucThiCapNhat(sql,
            sp.getMaDanhMuc(), sp.getTenSanPham(), sp.getGiaBan(),
            sp.getHinhAnh(), sp.getMoTa(), sp.isTrangThai(), sp.getMaSanPham());
        return sp;
    }

@Override
public int xoa(Integer ma) {
    int ketQua = KetNoiCSDL.thucThiCapNhat(
        "DELETE FROM PRODUCT WHERE ProductID=?", ma
    );

    System.out.println("Mã sản phẩm cần xóa: " + ma);
    System.out.println("Số dòng đã xóa: " + ketQua);

    return ketQua;
}
    @Override
    public List<SanPham> layTatCa() {
        return layTheoCauSQL("SELECT * FROM PRODUCT ORDER BY CategoryID, ProductID");
    }

    /** Lấy sản phẩm đang bán theo danh mục (dùng cho màn hình POS) */
    public List<SanPham> layDangBanTheoDanhMuc(int maDanhMuc) {
        return layTheoCauSQL(
            "SELECT * FROM PRODUCT WHERE CategoryID=? AND Status=1 ORDER BY ProductID", maDanhMuc);
    }

    /** Lấy tất cả sản phẩm đang bán */
    public List<SanPham> layTatCaDangBan() {
        return layTheoCauSQL("SELECT * FROM PRODUCT WHERE Status=1 ORDER BY CategoryID, ProductID");
    }

    /** Tìm kiếm sản phẩm theo tên */
    public List<SanPham> timKiem(String tuKhoa) {
        return layTheoCauSQL(
            "SELECT * FROM PRODUCT WHERE ProductName LIKE ? ORDER BY ProductID",
            "%" + tuKhoa + "%");
    }

    @Override
    public SanPham layTheoMa(Integer ma) {
        List<SanPham> ds = layTheoCauSQL("SELECT * FROM PRODUCT WHERE ProductID=?", ma);
        return ds.isEmpty() ? null : ds.get(0);
    }

    @Override
    public List<SanPham> layTheoCauSQL(String sql, Object... giaTri) {
        List<SanPham> danhSach = new ArrayList<>();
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