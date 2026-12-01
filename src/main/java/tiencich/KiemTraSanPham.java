package tiencich;

/** Quy tắc kiểm tra dữ liệu sản phẩm có trong đặc tả hiện tại. */
public final class KiemTraSanPham {

    private KiemTraSanPham() {
    }

    public static void kiemTra(String tenSanPham, double giaBan) {
        if (tenSanPham == null || tenSanPham.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên sản phẩm là bắt buộc.");
        }
        if (!Double.isFinite(giaBan) || giaBan <= 0) {
            throw new IllegalArgumentException("Giá bán phải lớn hơn 0.");
        }
    }
}
