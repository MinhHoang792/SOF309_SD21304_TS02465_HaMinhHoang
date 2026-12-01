package entity;

/**
 * Thực thể: Topping của từng sản phẩm trong đơn hàng
 * Tương ứng bảng ORDER_DETAIL_TOPPING trong CSDL
 * Đây là bảng trung gian N-N giữa ORDER_DETAIL và TOPPING
 */
public class ChiTietTopping {
    private int    maChiTiet;   // khóa ngoại → ORDER_DETAIL
    private int    maTopping;   // khóa ngoại → TOPPING
    private int    soLuong;
    private double giaTopping;  // giá topping tại thời điểm mua

    public ChiTietTopping() {}

    public ChiTietTopping(int maChiTiet, int maTopping, int soLuong, double giaTopping) {
        this.maChiTiet  = maChiTiet;
        this.maTopping  = maTopping;
        this.soLuong    = soLuong;
        this.giaTopping = giaTopping;
    }

    public int    getMaChiTiet()                  { return maChiTiet; }
    public void   setMaChiTiet(int maChiTiet)     { this.maChiTiet = maChiTiet; }
    public int    getMaTopping()                  { return maTopping; }
    public void   setMaTopping(int maTopping)     { this.maTopping = maTopping; }
    public int    getSoLuong()                    { return soLuong; }
    public void   setSoLuong(int soLuong)         { this.soLuong = soLuong; }
    public double getGiaTopping()                 { return giaTopping; }
    public void   setGiaTopping(double gia)       { this.giaTopping = gia; }
}
