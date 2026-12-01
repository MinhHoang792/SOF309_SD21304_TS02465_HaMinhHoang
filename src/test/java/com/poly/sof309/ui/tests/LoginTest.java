
package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.LoginPage;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {

    private WebDriver driver;
    private LoginPage loginPage;

private final String BASE_URL =
        System.getProperty(
            "baseUrl",
            "http://localhost:8080/sof309-assignment-1.0-SNAPSHOT/xacthuc"
        );

    @BeforeEach
    public void setUp() {

        if (BASE_URL == null || BASE_URL.isBlank()) {
            throw new IllegalStateException(
                "Chưa cấu hình baseUrl!"
            );
        }

        ChromeOptions options = new ChromeOptions();

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        loginPage = new LoginPage(driver);
    }

@AfterEach
public void tearDown() {
    // Tạm thời không đóng Chrome để kiểm tra
}

    @Test
    @DisplayName("Kiểm tra hiển thị trang đăng nhập")
    public void testLoginPageDisplay() {

        driver.get(BASE_URL);

        assertEquals(
            "MilkteaShop POS",
            loginPage.getTitle()
        );
    }

    @Test
    @DisplayName("Đăng nhập thất bại khi nhập sai tài khoản")
    public void testLoginInvalidCredentials() {

        driver.get(BASE_URL);

        loginPage.login(
            "selenium_user_not_exist_123",
            "wrong_password_123"
        );

        String actualMessage =
                loginPage.getErrorMessage();

        assertEquals(
            "Tên đăng nhập hoặc mật khẩu không đúng!",
            actualMessage
        );
    }
}
