
package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.driver.DriverFactory;
import com.poly.sof309.ui.pages.LoginPage;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {

    private static WebDriver driver;
    private LoginPage loginPage;

    private static final String BASE_URL =
        "http://localhost:8080/sof309-assignment-1.0-SNAPSHOT/";

    @BeforeAll
    static void setUp() {
        // Khởi tạo WebDriver trước
        driver = DriverFactory.getDriver();
    }

    @BeforeEach
    void openLoginPage() {
        // Xóa cookie đăng nhập cũ
        driver.manage().deleteAllCookies();

        // Mở trang đăng nhập
        driver.get(BASE_URL + "xacthuc");

        // Khởi tạo Page Object
        loginPage = new LoginPage(driver);
    }

    @Test
    void testLoginFormDisplayed() {
        assertTrue(
            loginPage.isLoginFormDisplayed(),
            "Login form phải hiển thị đầy đủ"
        );
    }

    @Test
    void testEnterUsernameAndPassword() {
        loginPage.enterUsername("admin");
        loginPage.enterPassword("123456");

        assertTrue(
            loginPage.isLoginFormDisplayed(),
            "Các trường đăng nhập phải hiển thị"
        );
    }
}