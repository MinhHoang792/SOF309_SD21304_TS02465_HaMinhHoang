package entity;

/**
 * Thực thể: Topping đồ uống
 * Tương ứng bảng TOPPING trong CSDL
 */
public class Topping {
    private int    maTopping;
    private String tenTopping;
    private double gia;
    private boolean trangThai; // true = còn phục vụ

    public Topping() {}

    public Topping(int maTopping, String tenTopping, double gia, boolean trangThai) {
        this.maTopping  = maTopping;
        this.tenTopping = tenTopping;
        this.gia        = gia;
        this.trangThai  = trangThai;
    }

    public int    getMaTopping()                   { return maTopping; }
    public void   setMaTopping(int maTopping)      { this.maTopping = maTopping; }
    public String getTenTopping()                  { return tenTopping; }
    public void   setTenTopping(String tenTopping) { this.tenTopping = tenTopping; }
    public double getGia()                         { return gia; }
    public void   setGia(double gia)               { this.gia = gia; }
    public boolean isTrangThai()                   { return trangThai; }
    public void    setTrangThai(boolean trangThai) { this.trangThai = trangThai; }
}
