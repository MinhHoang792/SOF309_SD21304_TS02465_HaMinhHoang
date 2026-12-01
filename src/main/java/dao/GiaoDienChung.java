package dao;

import java.util.List;

/**
 * Giao diện chung cho tất cả DAO
 * @param <ThucThe> Kiểu thực thể (DanhMuc, SanPham, ...)
 * @param <KhoaChinh> Kiểu khóa chính (Integer, ...)
 */
public interface GiaoDienChung<ThucThe, KhoaChinh> {
    ThucThe       them(ThucThe thucThe);
    ThucThe       sua(ThucThe thucThe);
    int           xoa(KhoaChinh ma);
    List<ThucThe> layTatCa();
    ThucThe       layTheoMa(KhoaChinh ma);
    List<ThucThe> layTheoCauSQL(String sql, Object... giaTri);
}
