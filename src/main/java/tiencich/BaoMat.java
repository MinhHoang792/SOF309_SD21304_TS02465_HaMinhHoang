package tiencich;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Lớp tiện ích bảo mật: mã hóa mật khẩu bằng MD5
 */
public class BaoMat {

    /** Mã hóa chuỗi bằng MD5, trả về chuỗi hex 32 ký tự */
    public static String maHoaMD5(String chuoi) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hash = md.digest(chuoi.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Không hỗ trợ MD5!", e);
        }
    }

    /** Kiểm tra mật khẩu nhập vào có khớp hash đã lưu không */
    public static boolean xacMinhMatKhau(String matKhauGoc, String matKhauDaMaHoa) {
        return maHoaMD5(matKhauGoc).equals(matKhauDaMaHoa);
    }
}
