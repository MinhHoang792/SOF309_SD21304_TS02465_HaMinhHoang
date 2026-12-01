package dao;

import entity.DanhMuc;
import tiencich.KetNoiCSDL;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO: Thao tác dữ liệu Danh mục sản phẩm
 */
public class DanhMucDAO implements GiaoDienChung<DanhMuc, Integer> {

    /** Chuyển đổi một dòng ResultSet thành đối tượng DanhMuc */
    private DanhMuc chuyenDoi(ResultSet rs) throws Exception {
        return new DanhMuc(
            rs.getInt("CategoryID"),
            rs.getString("CategoryName"),
            rs.getString("Description"),
            rs.getBoolean("Status")
        );
    }

    @Override
    public DanhMuc them(DanhMuc dm) {
        String sql = "INSERT INTO CATEGORY(CategoryName, Description, Status) VALUES(?,?,?)";
        int maMoi = KetNoiCSDL.themMoiLayMa(sql, dm.getTenDanhMuc(), dm.getMoTa(), dm.isTrangThai());
        dm.setMaDanhMuc(maMoi);
        return dm;
    }

    @Override
    public DanhMuc sua(DanhMuc dm) {
        String sql = "UPDATE CATEGORY SET CategoryName=?, Description=?, Status=? WHERE CategoryID=?";
        KetNoiCSDL.thucThiCapNhat(sql, dm.getTenDanhMuc(), dm.getMoTa(), dm.isTrangThai(), dm.getMaDanhMuc());
        return dm;
    }

    @Override
    public int xoa(Integer ma) {
        return KetNoiCSDL.thucThiCapNhat("DELETE FROM CATEGORY WHERE CategoryID=?", ma);
    }

    @Override
    public List<DanhMuc> layTatCa() {
        return layTheoCauSQL("SELECT * FROM CATEGORY ORDER BY CategoryID");
    }

    /** Chỉ lấy danh mục đang hoạt động (dùng cho màn hình POS) */
    public List<DanhMuc> layDangHoatDong() {
        return layTheoCauSQL("SELECT * FROM CATEGORY WHERE Status=1 ORDER BY CategoryID");
    }

    @Override
    public DanhMuc layTheoMa(Integer ma) {
        List<DanhMuc> ds = layTheoCauSQL("SELECT * FROM CATEGORY WHERE CategoryID=?", ma);
        return ds.isEmpty() ? null : ds.get(0);
    }

    @Override
    public List<DanhMuc> layTheoCauSQL(String sql, Object... giaTri) {
        List<DanhMuc> danhSach = new ArrayList<>();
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

    /** Đếm số sản phẩm thuộc danh mục (kiểm tra trước khi xóa) */
    public int demSanPhamTheoDanhMuc(int maDanhMuc) {
        ResultSet rs = KetNoiCSDL.thucThiTrayCau(
            "SELECT COUNT(*) FROM PRODUCT WHERE CategoryID=?", maDanhMuc);
        try {
            if (rs != null && rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            KetNoiCSDL.dong(rs);
        }
        return 0;
    }
}
