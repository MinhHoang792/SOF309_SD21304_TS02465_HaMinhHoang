package dao;

import entity.Topping;
import tiencich.KetNoiCSDL;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO: Thao tác dữ liệu Topping
 */
public class ToppingDAO implements GiaoDienChung<Topping, Integer> {

    private Topping chuyenDoi(ResultSet rs) throws Exception {
        return new Topping(
            rs.getInt("ToppingID"),
            rs.getString("ToppingName"),
            rs.getDouble("Price"),
            rs.getBoolean("Status")
        );
    }

    @Override
    public Topping them(Topping tp) {
        String sql = "INSERT INTO TOPPING(ToppingName,Price,Status) VALUES(?,?,?)";
        int maMoi = KetNoiCSDL.themMoiLayMa(sql, tp.getTenTopping(), tp.getGia(), tp.isTrangThai());
        tp.setMaTopping(maMoi);
        return tp;
    }

    @Override
    public Topping sua(Topping tp) {
        String sql = "UPDATE TOPPING SET ToppingName=?,Price=?,Status=? WHERE ToppingID=?";
        KetNoiCSDL.thucThiCapNhat(sql, tp.getTenTopping(), tp.getGia(), tp.isTrangThai(), tp.getMaTopping());
        return tp;
    }

    @Override
    public int xoa(Integer ma) {
        return KetNoiCSDL.thucThiCapNhat("DELETE FROM TOPPING WHERE ToppingID=?", ma);
    }

    @Override
    public List<Topping> layTatCa() {
        return layTheoCauSQL("SELECT * FROM TOPPING ORDER BY ToppingID");
    }

    /** Chỉ lấy topping còn phục vụ */
    public List<Topping> layDangPhucVu() {
        return layTheoCauSQL("SELECT * FROM TOPPING WHERE Status=1 ORDER BY ToppingID");
    }

    @Override
    public Topping layTheoMa(Integer ma) {
        List<Topping> ds = layTheoCauSQL("SELECT * FROM TOPPING WHERE ToppingID=?", ma);
        return ds.isEmpty() ? null : ds.get(0);
    }

    @Override
    public List<Topping> layTheoCauSQL(String sql, Object... giaTri) {
        List<Topping> danhSach = new ArrayList<>();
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
