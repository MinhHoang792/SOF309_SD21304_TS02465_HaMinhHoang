package entity;

import java.util.Date;

/**
 * Thực thể: Người dùng (nhân viên / quản lý)
 * Tương ứng bảng USERS trong CSDL
 */
public class NguoiDung {
    private int    maNguoiDung;
    private String tenDangNhap;
    private String matKhau;      // lưu dạng đã mã hóa MD5
    private String hoTen;
    private String soDienThoai;
    private String vaiTro;       // ADMIN hoặc STAFF
    private boolean trangThai;   // true = tài khoản hoạt động
    private Date   ngayTao;

    public NguoiDung() {}

    public NguoiDung(int maNguoiDung, String tenDangNhap, String matKhau,
                     String hoTen, String soDienThoai, String vaiTro,
                     boolean trangThai, Date ngayTao) {
        this.maNguoiDung  = maNguoiDung;
        this.tenDangNhap  = tenDangNhap;
        this.matKhau      = matKhau;
        this.hoTen        = hoTen;
        this.soDienThoai  = soDienThoai;
        this.vaiTro       = vaiTro;
        this.trangThai    = trangThai;
        this.ngayTao      = ngayTao;
    }

    /** Kiểm tra tài khoản có phải Admin không */
    public boolean isAdmin() { return "ADMIN".equalsIgnoreCase(this.vaiTro); }

    public int    getMaNguoiDung()                     { return maNguoiDung; }
    public void   setMaNguoiDung(int ma)               { this.maNguoiDung = ma; }
    public String getTenDangNhap()                     { return tenDangNhap; }
    public void   setTenDangNhap(String tenDangNhap)   { this.tenDangNhap = tenDangNhap; }
    public String getMatKhau()                         { return matKhau; }
    public void   setMatKhau(String matKhau)           { this.matKhau = matKhau; }
    public String getHoTen()                           { return hoTen; }
    public void   setHoTen(String hoTen)               { this.hoTen = hoTen; }
    public String getSoDienThoai()                     { return soDienThoai; }
    public void   setSoDienThoai(String sdt)           { this.soDienThoai = sdt; }
    public String getVaiTro()                          { return vaiTro; }
    public void   setVaiTro(String vaiTro)             { this.vaiTro = vaiTro; }
    public boolean isTrangThai()                       { return trangThai; }
    public void    setTrangThai(boolean trangThai)     { this.trangThai = trangThai; }
    public Date   getNgayTao()                         { return ngayTao; }
    public void   setNgayTao(Date ngayTao)             { this.ngayTao = ngayTao; }
}
