package entity;

/**
 * Thực thể: Sản phẩm đồ uống
 * Tương ứng bảng PRODUCT trong CSDL
 */
public class SanPham {
    private int    maSanPham;
    private int    maDanhMuc;
    private String tenSanPham;
    private double giaBan;
    private String hinhAnh;
    private String moTa;
    private boolean trangThai; // true = còn bán

    public SanPham() {}

    public SanPham(int maSanPham, int maDanhMuc, String tenSanPham,
                   double giaBan, String hinhAnh, String moTa, boolean trangThai) {
        this.maSanPham  = maSanPham;
        this.maDanhMuc  = maDanhMuc;
        this.tenSanPham = tenSanPham;
        this.giaBan     = giaBan;
        this.hinhAnh    = hinhAnh;
        this.moTa       = moTa;
        this.trangThai  = trangThai;
    }

    public int    getMaSanPham()                   { return maSanPham; }
    public void   setMaSanPham(int maSanPham)      { this.maSanPham = maSanPham; }
    public int    getMaDanhMuc()                   { return maDanhMuc; }
    public void   setMaDanhMuc(int maDanhMuc)      { this.maDanhMuc = maDanhMuc; }
    public String getTenSanPham()                  { return tenSanPham; }
    public void   setTenSanPham(String tenSanPham) { this.tenSanPham = tenSanPham; }
    public double getGiaBan()                      { return giaBan; }
    public void   setGiaBan(double giaBan)         { this.giaBan = giaBan; }
    public String getHinhAnh()                     { return hinhAnh; }
    public void   setHinhAnh(String hinhAnh)       { this.hinhAnh = hinhAnh; }
    public String getMoTa()                        { return moTa; }
    public void   setMoTa(String moTa)             { this.moTa = moTa; }
    public boolean isTrangThai()                   { return trangThai; }
    public void    setTrangThai(boolean trangThai) { this.trangThai = trangThai; }
}
