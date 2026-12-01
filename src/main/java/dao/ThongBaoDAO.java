package dao;

import entity.ThongBao;
import tiencich.KetNoiCSDL;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO: Thao tác dữ liệu Thông báo
 */
public class ThongBaoDAO {

    private ThongBao chuyenDoi(ResultSet rs) throws Exception {
        return new ThongBao(
            rs.getInt("ThongBaoID"),
            rs.getString("TieuDe"),
            rs.getString("NoiDung"),
            rs.getTimestamp("NgayTao"),
            rs.getBoolean("DaDoc")
        );
    }

    /** Lấy tất cả thông báo (mới nhất lên trên) */
    public List<ThongBao> layTatCa() {
        List<ThongBao> ds = new ArrayList<>();
        ResultSet rs = KetNoiCSDL.thucThiTrayCau(
            "SELECT * FROM THONG_BAO ORDER BY NgayTao DESC");
        try {
            while (rs != null && rs.next()) ds.add(chuyenDoi(rs));
        } catch (Exception e) { e.printStackTrace(); }
        finally { KetNoiCSDL.dong(rs); }
        return ds;
    }

    /** Đếm số thông báo chưa đọc */
    public int demChuaDoc() {
        ResultSet rs = KetNoiCSDL.thucThiTrayCau(
            "SELECT COUNT(*) FROM THONG_BAO WHERE DaDoc=0");
        try {
            if (rs != null && rs.next()) return rs.getInt(1);
        } catch (Exception e) { e.printStackTrace(); }
        finally { KetNoiCSDL.dong(rs); }
        return 0;
    }

    /** Thêm thông báo mới (Admin) */
    public int them(ThongBao tb) {
        return KetNoiCSDL.themMoiLayMa(
            "INSERT INTO THONG_BAO(TieuDe, NoiDung) VALUES(?,?)",
            tb.getTieuDe(), tb.getNoiDung());
    }

    /** Sửa thông báo (Admin) */
    public void sua(ThongBao tb) {
        KetNoiCSDL.thucThiCapNhat(
            "UPDATE THONG_BAO SET TieuDe=?, NoiDung=? WHERE ThongBaoID=?",
            tb.getTieuDe(), tb.getNoiDung(), tb.getMaThongBao());
    }

    /** Xóa thông báo (Admin) */
    public void xoa(int maThongBao) {
        KetNoiCSDL.thucThiCapNhat(
            "DELETE FROM THONG_BAO WHERE ThongBaoID=?", maThongBao);
    }

    /** Đánh dấu tất cả là đã đọc */
    public void danhDauDaDoc() {
        KetNoiCSDL.thucThiCapNhat(
            "UPDATE THONG_BAO SET DaDoc=1 WHERE DaDoc=0");
    }

    /** Lấy 1 thông báo theo mã */
    public ThongBao layTheoMa(int ma) {
        ResultSet rs = KetNoiCSDL.thucThiTrayCau(
            "SELECT * FROM THONG_BAO WHERE ThongBaoID=?", ma);
        try {
            if (rs != null && rs.next()) return chuyenDoi(rs);
        } catch (Exception e) { e.printStackTrace(); }
        finally { KetNoiCSDL.dong(rs); }
        return null;
    }
}
