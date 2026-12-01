package tiencich;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraSanPhamTest {

    // 1. Kiểm tra dữ liệu sản phẩm hợp lệ
    @ParameterizedTest
    @CsvSource({
        "'Tra sua', 1.0",
        "'Ca phe den', 10000.0",
        "'Bac xiu', 25000.0"
    })
    void testDuLieuSanPhamHopLe(String ten, double gia) {

        assertDoesNotThrow(() ->
            KiemTraSanPham.kiemTra(ten, gia)
        );
    }

    // 2. Kiểm tra tên sản phẩm rỗng
    @ParameterizedTest
    @CsvSource({
        "'', 10000.0",
        "'   ', 10000.0"
    })
    void testTenSanPhamKhongHopLe(String ten, double gia) {

        assertThrows(
            IllegalArgumentException.class,
            () -> KiemTraSanPham.kiemTra(ten, gia)
        );
    }

    // 3. Kiểm tra tên sản phẩm null
    @Test
    void testTenSanPhamNull() {

        assertThrows(
            IllegalArgumentException.class,
            () -> KiemTraSanPham.kiemTra(null, 10000.0)
        );
    }

    // 4. Kiểm tra giá bằng 0 và giá âm
    @ParameterizedTest
    @CsvSource({
        "0.0",
        "-1.0",
        "-10000.0"
    })
    void testGiaKhongHopLe(double gia) {

        assertThrows(
            IllegalArgumentException.class,
            () -> KiemTraSanPham.kiemTra("Tra sua", gia)
        );
    }

    // 5. Kiểm tra giá không hữu hạn
    @Test
    void testGiaNaN() {

        assertThrows(
            IllegalArgumentException.class,
            () -> KiemTraSanPham.kiemTra("Tra sua", Double.NaN)
        );
    }

    @Test
    void testGiaVoCuc() {

        assertThrows(
            IllegalArgumentException.class,
            () -> KiemTraSanPham.kiemTra("Tra sua", Double.POSITIVE_INFINITY)
        );
    }
}