package entity;

import java.util.Date;

/**
 * Thực thể: Thông báo hệ thống
 * Tương ứng bảng THONG_BAO trong CSDL
 */
public class ThongBao {
    private int    maThongBao;
    private String tieuDe;
    private String noiDung;
    private Date   ngayTao;
    private boolean daDoc;   // false = chưa đọc (hiện chớp đỏ)

    public ThongBao() {}

    public ThongBao(int maThongBao, String tieuDe, String noiDung,
                    Date ngayTao, boolean daDoc) {
        this.maThongBao = maThongBao;
        this.tieuDe     = tieuDe;
        this.noiDung    = noiDung;
        this.ngayTao    = ngayTao;
        this.daDoc      = daDoc;
    }

    public int    getMaThongBao()                  { return maThongBao; }
    public void   setMaThongBao(int ma)            { this.maThongBao = ma; }
    public String getTieuDe()                      { return tieuDe; }
    public void   setTieuDe(String tieuDe)         { this.tieuDe = tieuDe; }
    public String getNoiDung()                     { return noiDung; }
    public void   setNoiDung(String noiDung)       { this.noiDung = noiDung; }
    public Date   getNgayTao()                     { return ngayTao; }
    public void   setNgayTao(Date ngayTao)         { this.ngayTao = ngayTao; }
    public boolean isDaDoc()                       { return daDoc; }
    public void    setDaDoc(boolean daDoc)         { this.daDoc = daDoc; }
}
