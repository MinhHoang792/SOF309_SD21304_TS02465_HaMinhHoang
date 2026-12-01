package servlet;

import entity.SanPham;
import entity.Topping;
import java.util.List;

/**
 * Đối tượng đại diện cho một món hàng trong giỏ hàng (lưu trong Session)
 */
public class MonHangGioHang {
    private SanPham      sanPham;
    private String       size;
    private int          soLuong;
    private double       donGia;    // giá sản phẩm + tổng giá topping
    private double       thanhTien; // donGia * soLuong
    private List<Topping> danhSachTopping;

    public MonHangGioHang(SanPham sanPham, String size, int soLuong,
                          double donGia, double thanhTien, List<Topping> danhSachTopping) {
        this.sanPham         = sanPham;
        this.size            = size;
        this.soLuong         = soLuong;
        this.donGia          = donGia;
        this.thanhTien       = thanhTien;
        this.danhSachTopping = danhSachTopping;
    }

    public SanPham       getSanPham()         { return sanPham; }
    public String        getSize()            { return size; }
    public int           getSoLuong()         { return soLuong; }
    public double        getDonGia()          { return donGia; }
    public double        getThanhTien()       { return thanhTien; }
    public List<Topping> getDanhSachTopping() { return danhSachTopping; }
}
