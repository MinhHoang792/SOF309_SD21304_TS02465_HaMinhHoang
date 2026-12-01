package entity;

import java.util.Date;

/**
 * Thực thể: Hóa đơn bán hàng
 * Tương ứng bảng ORDER_TABLE trong CSDL
 */
public class HoaDon {
    private int    maHoaDon;
    private int    maNguoiDung;
    private Date   ngayTao;
    private double tongTien;
    private String trangThai;   // Chờ thanh toán | Đã thanh toán | Đã hủy
    private String ghiChu;

    public HoaDon() {}

    public HoaDon(int maHoaDon, int maNguoiDung, Date ngayTao,
                  double tongTien, String trangThai, String ghiChu) {
        this.maHoaDon    = maHoaDon;
        this.maNguoiDung = maNguoiDung;
        this.ngayTao     = ngayTao;
        this.tongTien    = tongTien;
        this.trangThai   = trangThai;
        this.ghiChu      = ghiChu;
    }

    public int    getMaHoaDon()                  { return maHoaDon; }
    public void   setMaHoaDon(int maHoaDon)      { this.maHoaDon = maHoaDon; }
    public int    getMaNguoiDung()               { return maNguoiDung; }
    public void   setMaNguoiDung(int ma)         { this.maNguoiDung = ma; }
    public Date   getNgayTao()                   { return ngayTao; }
    public void   setNgayTao(Date ngayTao)       { this.ngayTao = ngayTao; }
    public double getTongTien()                  { return tongTien; }
    public void   setTongTien(double tongTien)   { this.tongTien = tongTien; }
    public String getTrangThai()                 { return trangThai; }
    public void   setTrangThai(String trangThai) { this.trangThai = trangThai; }
    public String getGhiChu()                    { return ghiChu; }
    public void   setGhiChu(String ghiChu)       { this.ghiChu = ghiChu; }
}
