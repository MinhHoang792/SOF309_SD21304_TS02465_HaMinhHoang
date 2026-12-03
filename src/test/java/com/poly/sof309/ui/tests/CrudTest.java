
package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.driver.DriverFactory;
import com.poly.sof309.ui.pages.CrudPage;
import com.poly.sof309.ui.pages.LoginPage;

import java.time.Duration;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CrudTest {

    private static WebDriver driver;
    private CrudPage crudPage;

    private static final String BASE_URL =
        "http://localhost:8080/sof309-assignment-1.0-SNAPSHOT/";

    private static final String ADMIN_USERNAME = "admin";

    // Giữ mật khẩu ADMIN đang dùng trong ProductTest.java
    private static final String ADMIN_PASSWORD =
        "123456";

    @BeforeAll
    static void setUp() {
        driver = DriverFactory.getDriver();

        driver.manage().timeouts()
            .implicitlyWait(Duration.ofSeconds(0));

        driver.get(BASE_URL);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ADMIN_USERNAME, ADMIN_PASSWORD);

        new org.openqa.selenium.support.ui.WebDriverWait(
            driver, Duration.ofSeconds(15)
        ).until(d -> d.getCurrentUrl().contains("/banhang/hoadon"));
    }

    @BeforeEach
    void openPage() {
        driver.get(BASE_URL + "quantri/sanpham");
        crudPage = new CrudPage(driver);
    }

    @Test
    void testReadProductTable() {
        assertTrue(
            crudPage.isDisplayed(By.cssSelector("table.bang-du-lieu")),
            "Bảng sản phẩm phải hiển thị"
        );
    }

    @Test
    void testReadProductName() {
        assertTrue(
            crudPage.containsText(
                By.cssSelector("table.bang-du-lieu"),
                "Cà phê"
            ),
            "Danh sách phải có sản phẩm Cà phê"
        );
    }


@ParameterizedTest
@CsvSource({
    "'Ca Phe Sua Da Selenium Updated'",
    "'Tr\u00e0 s\u1eefa truy\u1ec1n th\u1ed1ng'",
    "'Tr\u00e0 s\u1eefa Matcha'"
})
void testReadMultipleProducts(String productName) {

    assertTrue(
        crudPage.containsText(
            By.cssSelector("table.bang-du-lieu"),
            productName
        ),
        "Không tìm thấy sản phẩm: " + productName
    );

    System.out.println("Đã tìm thấy: " + productName);
}

@ParameterizedTest
@CsvSource({
    "'', false",
    "'San Pham Khong Ton Tai', false"
})
void testCheckProductName(String productName, boolean expected) {

    boolean actual = crudPage.containsText(
        By.cssSelector("table.bang-du-lieu"),
        productName
    );

    org.junit.jupiter.api.Assertions.assertEquals(
        expected,
        actual,
        "Kết quả kiểm tra không đúng: " + productName
    );
}
}