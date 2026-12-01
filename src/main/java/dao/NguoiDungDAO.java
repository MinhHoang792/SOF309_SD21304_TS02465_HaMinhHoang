package dao;

import entity.NguoiDung;
import tiencich.KetNoiCSDL;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO: Thao tác dữ liệu Người dùng (nhân viên / Admin)
 */
public class NguoiDungDAO implements GiaoDienChung<NguoiDung, Integer> {

    private NguoiDung chuyenDoi(ResultSet rs) throws Exception {
        return new NguoiDung(
            rs.getInt("UserID"),
            rs.getString("Username"),
            rs.getString("Password"),
            rs.getString("FullName"),
            rs.getString("Phone"),
            rs.getString("Role"),
            rs.getBoolean("Status"),
            rs.getTimestamp("CreatedDate")
        );
    }

    @Override
    public NguoiDung them(NguoiDung nd) {
        String sql = "INSERT INTO USERS(Username,Password,FullName,Phone,Role,Status) VALUES(?,?,?,?,?,?)";
        int maMoi = KetNoiCSDL.themMoiLayMa(sql,
            nd.getTenDangNhap(), nd.getMatKhau(), nd.getHoTen(),
            nd.getSoDienThoai(), nd.getVaiTro(), nd.isTrangThai());
        nd.setMaNguoiDung(maMoi);
        return nd;
    }

    @Override
    public NguoiDung sua(NguoiDung nd) {
        String sql = "UPDATE USERS SET Password=?,FullName=?,Phone=?,Role=?,Status=? WHERE UserID=?";
        KetNoiCSDL.thucThiCapNhat(sql,
            nd.getMatKhau(), nd.getHoTen(), nd.getSoDienThoai(),
            nd.getVaiTro(), nd.isTrangThai(), nd.getMaNguoiDung());
        return nd;
    }

    @Override
    public int xoa(Integer ma) {
        return KetNoiCSDL.thucThiCapNhat("DELETE FROM USERS WHERE UserID=?", ma);
    }

    @Override
    public List<NguoiDung> layTatCa() {
        return layTheoCauSQL("SELECT * FROM USERS ORDER BY UserID");
    }

    @Override
    public NguoiDung layTheoMa(Integer ma) {
        List<NguoiDung> ds = layTheoCauSQL("SELECT * FROM USERS WHERE UserID=?", ma);
        return ds.isEmpty() ? null : ds.get(0);
    }

    /** Tìm theo tên đăng nhập (dùng cho đăng nhập) */
    public NguoiDung layTheoTenDangNhap(String tenDangNhap) {
        List<NguoiDung> ds = layTheoCauSQL(
            "SELECT * FROM USERS WHERE Username=? AND Status=1", tenDangNhap);
        return ds.isEmpty() ? null : ds.get(0);
    }

    /** Khóa / Mở khóa tài khoản */
    public int capNhatTrangThai(int maNguoiDung, boolean trangThai) {
        return KetNoiCSDL.thucThiCapNhat(
            "UPDATE USERS SET Status=? WHERE UserID=?", trangThai, maNguoiDung);
    }

    @Override
    public List<NguoiDung> layTheoCauSQL(String sql, Object... giaTri) {
        List<NguoiDung> danhSach = new ArrayList<>();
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
