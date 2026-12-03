
package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.driver.DriverFactory;
import com.poly.sof309.ui.pages.LoginPage;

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

import static org.junit.jupiter.api.Assertions.assertTrue;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)

public class LoginTest {

    private static final String BASE_URL =
            "http://localhost:8080/sof309-assignment-1.0-SNAPSHOT/";

    private static final String LOGIN_URL =
            BASE_URL + "xacthuc";

    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "123456";

    private static final int WAIT_TIMEOUT = 20;

    private WebDriver driver;
    private WebDriverWait wait;
    private LoginPage loginPage;

    // =====================================
    // BEFORE ALL
    // =====================================

@BeforeAll
void setUpAll() {

    // Đóng phiên cũ nếu CrudTest đã chạy trước
    DriverFactory.quitDriver();

    // Tạo phiên Chrome mới cho LoginTest
    driver = DriverFactory.getDriver();

    driver.manage().timeouts()
            .implicitlyWait(Duration.ZERO);

    wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(WAIT_TIMEOUT)
    );

    loginPage = new LoginPage(driver);

    System.out.println("LoginTest bắt đầu.");
}
    // =====================================
    // BEFORE EACH
    // =====================================

    @BeforeEach
    void setUp() {

        // Mở lại trang đăng nhập trước từng test
        driver.get(LOGIN_URL);

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("ten_dang_nhap")
                )
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("mat_khau")
                )
        );
    }

    // =====================================
    // TEST 1: HIỂN THỊ FORM
    // =====================================

    @Test
    @Order(1)
    void testLoginFormDisplayed() {

        assertTrue(
                loginPage.isLoginFormDisplayed(),
                "Form đăng nhập phải hiển thị đầy đủ."
        );

        System.out.println(
                "LOGIN 1: Hiển thị form - PASS"
        );
    }

    // =====================================
    // TEST 2: NHẬP TÀI KHOẢN VÀ MẬT KHẨU
    // =====================================

    @Test
    @Order(2)
    void testEnterUsernameAndPassword() {

        loginPage.enterUsername(ADMIN_USERNAME);
        loginPage.enterPassword(ADMIN_PASSWORD);

        assertTrue(
                loginPage.isUsernameDisplayed(),
                "Ô tên đăng nhập phải hiển thị."
        );

        assertTrue(
                loginPage.isPasswordDisplayed(),
                "Ô mật khẩu phải hiển thị."
        );

        System.out.println(
                "LOGIN 2: Nhập tài khoản và mật khẩu - PASS"
        );
    }

    // =====================================
    // TEST 3: SAI TÊN ĐĂNG NHẬP
    // =====================================

    @Test
    @Order(3)
    void testLoginWithWrongUsername() {

        loginPage.login(
                "wrong_username",
                ADMIN_PASSWORD
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("ten_dang_nhap")
                )
        );

        assertTrue(
                loginPage.isLoginFormDisplayed(),
                "Form đăng nhập phải hiển thị lại khi sai tài khoản."
        );

        System.out.println(
                "LOGIN 3: Sai tên đăng nhập - PASS"
        );
    }

    // =====================================
    // TEST 4: SAI MẬT KHẨU
    // =====================================

    @Test
    @Order(4)
    void testLoginWithWrongPassword() {

        loginPage.login(
                ADMIN_USERNAME,
                "wrong_password"
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("ten_dang_nhap")
                )
        );

        assertTrue(
                loginPage.isLoginFormDisplayed(),
                "Form đăng nhập phải hiển thị lại khi sai mật khẩu."
        );

        System.out.println(
                "LOGIN 4: Sai mật khẩu - PASS"
        );
    }

    // =====================================
    // TEST 5: ĐĂNG NHẬP THÀNH CÔNG
    // =====================================

    @Test
    @Order(5)
    void testLoginSuccess() {

        loginPage.login(
                ADMIN_USERNAME,
                ADMIN_PASSWORD
        );

        wait.until(
                ExpectedConditions.urlContains("/banhang/hoadon")
        );

        assertTrue(
                driver.getCurrentUrl().contains("/banhang/hoadon"),
                "Đăng nhập thành công phải chuyển đến trang bán hàng."
        );

        System.out.println(
                "LOGIN 5: Đăng nhập thành công - PASS"
        );
    }

    // =====================================
    // AFTER ALL
    // =====================================

@AfterAll
void tearDownAll() {

    System.out.println("LoginTest đã hoàn thành.");

    // Đưa Chrome về trang quản lý sản phẩm
    try {
        driver.get(
                BASE_URL + "quantri/sanpham"
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("table.bang-du-lieu")
                )
        );

        System.out.println(
                "Đã mở trang quản lý sản phẩm."
        );

    } catch (Exception e) {
        System.out.println(
                "Không thể mở trang quản lý sản phẩm: "
                        + e.getMessage()
        );
    }

    // Không đóng Chrome
    // CrudTest có thể tiếp tục sử dụng phiên này
}
}