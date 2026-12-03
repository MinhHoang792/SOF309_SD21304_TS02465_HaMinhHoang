
package com.poly.sof309.ui.tests;

import java.time.Duration;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.poly.sof309.ui.driver.DriverFactory;
import com.poly.sof309.ui.pages.CrudPage;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)

public class CrudTest {

    // =====================================
    // 1. CONFIGURATION
    // =====================================

    private static final String BASE_URL =
            "http://localhost:8080/sof309-assignment-1.0-SNAPSHOT/";

    private static final String LOGIN_URL =
            BASE_URL + "xacthuc";

    private static final String PRODUCT_URL =
            BASE_URL + "quantri/sanpham";

    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "123456";

    private static final int WAIT_TIMEOUT = 20;

    private static final By USERNAME_FIELD =
            By.name("ten_dang_nhap");

    private static final By PASSWORD_FIELD =
            By.name("mat_khau");

    private static final By LOGIN_BUTTON =
            By.cssSelector("button[type='submit']");

    private static final By PRODUCT_TABLE =
            By.cssSelector("table.bang-du-lieu");

    // =====================================
    // 2. TEST DATA
    // =====================================

    private static final String TEST_PRODUCT_NAME =
            "Selenium CRUD " + System.currentTimeMillis();

    private static final String UPDATED_PRODUCT_NAME =
            TEST_PRODUCT_NAME + " Updated";

    // =====================================
    // 3. OBJECTS
    // =====================================

    private WebDriver driver;
    private WebDriverWait wait;
    private CrudPage crudPage;

    // =====================================
    // 4. BEFORE ALL
    // =====================================

    @BeforeAll
    void setUpAll() {

        driver = DriverFactory.getDriver();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ZERO);

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(WAIT_TIMEOUT)
        );

        loginIfNeeded();

        openProductPage();

        crudPage = new CrudPage(driver);

        System.out.println(
                "CrudTest bắt đầu."
        );
    }

    // =====================================
    // 5. LOGIN
    // =====================================

    private void loginIfNeeded() {

        driver.get(LOGIN_URL);

        // Nếu đã đăng nhập thì chuyển đến trang bán hàng
        if (driver.getCurrentUrl().contains("/banhang/hoadon")) {
            return;
        }

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        USERNAME_FIELD
                )
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        PASSWORD_FIELD
                )
        );

        driver.findElement(USERNAME_FIELD)
                .clear();

        driver.findElement(USERNAME_FIELD)
                .sendKeys(ADMIN_USERNAME);

        driver.findElement(PASSWORD_FIELD)
                .clear();

        driver.findElement(PASSWORD_FIELD)
                .sendKeys(ADMIN_PASSWORD);

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        LOGIN_BUTTON
                )
        ).click();

        wait.until(
                ExpectedConditions.urlContains("/banhang/hoadon")
        );
    }

    // =====================================
    // 6. OPEN PRODUCT PAGE
    // =====================================

    private void openProductPage() {

        driver.get(PRODUCT_URL);

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        PRODUCT_TABLE
                )
        );
    }

    // =====================================
    // 7. BEFORE EACH
    // =====================================

    @BeforeEach
    void setUpPage() {

        // Kiểm tra Chrome còn hoạt động
        driver = DriverFactory.getDriver();

        crudPage = new CrudPage(driver);

        openProductPage();
    }

    // =====================================
    // 8. READ TEST 1
    // =====================================

    @Test
    @Order(1)
    void testReadProductTable() {

        assertTrue(
                crudPage.isDisplayed(PRODUCT_TABLE),
                "Bảng sản phẩm không hiển thị!"
        );

        assertTrue(
                crudPage.containsText(
                        PRODUCT_TABLE,
                        "Tên sản phẩm"
                ),
                "Không tìm thấy tiêu đề Tên sản phẩm!"
        );

        System.out.println(
                "READ 1: Kiểm tra bảng sản phẩm thành công."
        );
    }

    // =====================================
    // 9. READ TEST 2
    // =====================================

    @Test
    @Order(2)
    void testReadProductTableNotEmpty() {

        String tableText = crudPage.read(PRODUCT_TABLE);

        assertNotNull(
                tableText,
                "Nội dung bảng không được null!"
        );

        assertFalse(
                tableText.trim().isEmpty(),
                "Bảng sản phẩm đang trống!"
        );

        System.out.println(
                "READ 2: Đọc dữ liệu bảng thành công."
        );
    }

    // =====================================
    // 10. READ TEST 3
    // =====================================

    @Test
    @Order(3)
    void testReadProductTableHasDataRows() {

        int rowCount = crudPage.getProductRowCount();

        assertTrue(
                rowCount > 0,
                "Bảng sản phẩm chưa có dữ liệu!"
        );

        System.out.println(
                "READ 3: Số dòng sản phẩm = " + rowCount
        );
    }

    // =====================================
    // 11. CREATE
    // =====================================

    @Test
    @Order(4)
    void testCreateProduct() {

        System.out.println(
                "CREATE: Bắt đầu thêm sản phẩm."
        );

        crudPage.createProduct(
                "Trà sữa",
                TEST_PRODUCT_NAME,
                "25000",
                "tra_sua_test.png",
                "San pham kiem thu CRUD",
                "Đang bán"
        );

        wait.until(driver ->
                crudPage.isProductPresent(TEST_PRODUCT_NAME)
        );

        assertTrue(
                crudPage.isProductPresent(TEST_PRODUCT_NAME),
                "CREATE thất bại: Không tìm thấy sản phẩm!"
        );

        System.out.println(
                "CREATE: Thêm sản phẩm thành công."
        );
    }

    // =====================================
    // 12. UPDATE
    // =====================================

    @Test
    @Order(5)
    void testUpdateProduct() {

        System.out.println(
                "UPDATE: Bắt đầu cập nhật sản phẩm."
        );

        wait.until(driver ->
                crudPage.isProductPresent(TEST_PRODUCT_NAME)
        );

        assertTrue(
                crudPage.isProductPresent(TEST_PRODUCT_NAME),
                "Không tìm thấy sản phẩm cần cập nhật!"
        );

        crudPage.clickEditProduct(TEST_PRODUCT_NAME);

        crudPage.updateProduct(
                "Trà sữa",
                UPDATED_PRODUCT_NAME,
                "30000",
                "tra_sua_test.png",
                "San pham da duoc cap nhat",
                "Đang bán"
        );

        wait.until(driver ->
                crudPage.isProductPresent(UPDATED_PRODUCT_NAME)
        );

        assertTrue(
                crudPage.isProductPresent(UPDATED_PRODUCT_NAME),
                "UPDATE thất bại: Không tìm thấy tên mới!"
        );

        assertFalse(
                crudPage.isProductPresent(TEST_PRODUCT_NAME),
                "Tên sản phẩm cũ vẫn còn!"
        );

        System.out.println(
                "UPDATE: Cập nhật sản phẩm thành công."
        );
    }

    // =====================================
    // 13. DELETE
    // =====================================

    @Test
    @Order(6)
    void testDeleteProduct() {

        System.out.println(
                "DELETE: Bắt đầu xóa sản phẩm."
        );

        wait.until(driver ->
                crudPage.isProductPresent(UPDATED_PRODUCT_NAME)
        );

        assertTrue(
                crudPage.isProductPresent(UPDATED_PRODUCT_NAME),
                "Không tìm thấy sản phẩm cần xóa!"
        );

        crudPage.deleteProduct(UPDATED_PRODUCT_NAME);

        crudPage.confirmDelete();

        wait.until(driver ->
                !crudPage.isProductPresent(UPDATED_PRODUCT_NAME)
        );

        assertFalse(
                crudPage.isProductPresent(UPDATED_PRODUCT_NAME),
                "DELETE thất bại: Sản phẩm vẫn còn!"
        );

        System.out.println(
                "DELETE: Xóa sản phẩm thành công."
        );
    }

    // =====================================
    // 14. AFTER ALL
    // =====================================

    @AfterAll
    void keepBrowserOpen() {

        System.out.println();
        System.out.println(
                "===================================="
        );

        System.out.println(
                "TẤT CẢ TEST CRUD ĐÃ CHẠY XONG!"
        );

        System.out.println("READ: 3 test");
        System.out.println("CREATE: 1 sản phẩm");
        System.out.println("UPDATE: Cập nhật sản phẩm vừa tạo");
        System.out.println("DELETE: Xóa sản phẩm vừa cập nhật");

        System.out.println(
                "Chrome sẽ được giữ mở."
        );

        System.out.println(
                "===================================="
        );

        if (driver != null) {
            try {
                openProductPage();

            } catch (Exception e) {
                System.out.println(
                        "Không thể mở lại trang quản lý sản phẩm: "
                                + e.getMessage()
                );
            }
        }

        // Không gọi quitDriver()
        // Không gọi driver.close()
    }
}
