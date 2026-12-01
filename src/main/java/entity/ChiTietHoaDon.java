package entity;

/**
 * Thực thể: Chi tiết hóa đơn (từng sản phẩm trong đơn)
 * Tương ứng bảng ORDER_DETAIL trong CSDL
 */
public class ChiTietHoaDon {
    private int    maChiTiet;
    private int    maHoaDon;
    private int    maSanPham;
    private String size;       // M | L | XL
    private int    soLuong;
    private double donGia;     // giá tại thời điểm mua
    private double thanhTien;  // donGia * soLuong

    public ChiTietHoaDon() {}

    public ChiTietHoaDon(int maChiTiet, int maHoaDon, int maSanPham,
                         String size, int soLuong, double donGia, double thanhTien) {
        this.maChiTiet = maChiTiet;
        this.maHoaDon  = maHoaDon;
        this.maSanPham = maSanPham;
        this.size      = size;
        this.soLuong   = soLuong;
        this.donGia    = donGia;
        this.thanhTien = thanhTien;
    }

    public int    getMaChiTiet()                  { return maChiTiet; }
    public void   setMaChiTiet(int maChiTiet)     { this.maChiTiet = maChiTiet; }
    public int    getMaHoaDon()                   { return maHoaDon; }
    public void   setMaHoaDon(int maHoaDon)       { this.maHoaDon = maHoaDon; }
    public int    getMaSanPham()                  { return maSanPham; }
    public void   setMaSanPham(int maSanPham)     { this.maSanPham = maSanPham; }
    public String getSize()                       { return size; }
    public void   setSize(String size)            { this.size = size; }
    public int    getSoLuong()                    { return soLuong; }
    public void   setSoLuong(int soLuong)         { this.soLuong = soLuong; }
    public double getDonGia()                     { return donGia; }
    public void   setDonGia(double donGia)        { this.donGia = donGia; }
    public double getThanhTien()                  { return thanhTien; }
    public void   setThanhTien(double thanhTien)  { this.thanhTien = thanhTien; }
}
