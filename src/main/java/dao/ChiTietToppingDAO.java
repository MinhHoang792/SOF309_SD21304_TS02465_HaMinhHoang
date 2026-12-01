package dao;

import entity.ChiTietTopping;
import tiencich.KetNoiCSDL;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO: Thao tác dữ liệu Topping của từng sản phẩm trong đơn hàng
 * Bảng ORDER_DETAIL_TOPPING (N-N giữa ORDER_DETAIL và TOPPING)
 */
public class ChiTietToppingDAO {

    private ChiTietTopping chuyenDoi(ResultSet rs) throws Exception {
        return new ChiTietTopping(
            rs.getInt("OrderDetailID"),
            rs.getInt("ToppingID"),
            rs.getInt("Quantity"),
            rs.getDouble("ToppingPrice")
        );
    }

    /** Thêm topping vào một dòng chi tiết hóa đơn */
    public int them(ChiTietTopping ct) {
        String sql = "INSERT INTO ORDER_DETAIL_TOPPING(OrderDetailID,ToppingID,Quantity,ToppingPrice) VALUES(?,?,?,?)";
        return KetNoiCSDL.thucThiCapNhat(sql,
            ct.getMaChiTiet(), ct.getMaTopping(), ct.getSoLuong(), ct.getGiaTopping());
    }

    /** Xóa topping của một dòng chi tiết */
    public int xoa(int maChiTiet, int maTopping) {
        return KetNoiCSDL.thucThiCapNhat(
            "DELETE FROM ORDER_DETAIL_TOPPING WHERE OrderDetailID=? AND ToppingID=?",
            maChiTiet, maTopping);
    }

    /** Xóa toàn bộ topping của một chi tiết hóa đơn */
    public int xoaTheoChiTiet(int maChiTiet) {
        return KetNoiCSDL.thucThiCapNhat(
            "DELETE FROM ORDER_DETAIL_TOPPING WHERE OrderDetailID=?", maChiTiet);
    }

    /** Lấy danh sách topping theo mã chi tiết hóa đơn */
    public List<ChiTietTopping> layTheoChiTiet(int maChiTiet) {
        List<ChiTietTopping> danhSach = new ArrayList<>();
        ResultSet rs = KetNoiCSDL.thucThiTrayCau(
            "SELECT * FROM ORDER_DETAIL_TOPPING WHERE OrderDetailID=?", maChiTiet);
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
