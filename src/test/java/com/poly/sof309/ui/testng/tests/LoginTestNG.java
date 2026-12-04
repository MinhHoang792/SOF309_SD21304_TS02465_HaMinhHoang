
package com.poly.sof309.ui.testng.tests;

import com.poly.sof309.ui.driver.DriverFactory;
import com.poly.sof309.ui.pages.LoginPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.poly.sof309.ui.testng.listeners.ScreenshotListener;
import org.testng.annotations.Listeners;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;
@Listeners(ScreenshotListener.class)
public class LoginTestNG {

    private WebDriver driver;
    private LoginPage loginPage;

    private static final String BASE_URL =
            "http://localhost:8080/sof309-assignment-1.0-SNAPSHOT/";

    private static final String LOGIN_URL =
            BASE_URL + "xacthuc";

    private static final String SUCCESS_URL =
            "/banhang/hoadon";

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
            {"admin", "123456", true},
            {"user_khong_ton_tai", "123456", false},
            {"admin", "sai_mat_khau", false}
        };
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        System.out.println("=== BAT DAU SETUP ===");

        driver = DriverFactory.getDriver();

        // Xóa cookie phiên đăng nhập cũ
        driver.manage().deleteAllCookies();

        // Mở trang đăng nhập
        driver.get(LOGIN_URL);

        System.out.println("URL HIEN TAI: " + driver.getCurrentUrl());
        System.out.println("TIEU DE TRANG: " + driver.getTitle());

        loginPage = new LoginPage(driver);

        System.out.println("=== KET THUC SETUP ===");
    }
    @Test(
        priority = 1,
        groups = {"smoke"},
        description = "Kiểm tra hiển thị form đăng nhập"
    )
    public void testLoginFormDisplayed() {

        Assert.assertTrue(
                loginPage.isLoginFormDisplayed(),
                "Form đăng nhập phải được hiển thị"
        );

        System.out.println("TESTNG LOGIN 1: PASS");
    }

    @Test(
        priority = 2,
        groups = {"smoke"},
        dependsOnMethods = {"testLoginFormDisplayed"},
        description = "Kiểm tra đăng nhập thành công"
    )
    public void testLoginSuccess() {

        loginPage.login("admin", "123456");

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> d.getCurrentUrl().contains(SUCCESS_URL));

        Assert.assertTrue(
                driver.getCurrentUrl().contains(SUCCESS_URL),
                "Đăng nhập thành công phải chuyển đến trang hóa đơn"
        );

        System.out.println("TESTNG LOGIN 2: PASS");
    }

    @Test(
        dataProvider = "loginData",
        groups = {"smoke"},
        description = "Kiểm tra đăng nhập với nhiều tài khoản"
    )
    public void testLoginWithMultipleAccounts(
            String username,
            String password,
            boolean expectedSuccess) {

        loginPage.login(username, password);

        if (expectedSuccess) {

            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(d -> d.getCurrentUrl().contains(SUCCESS_URL));

            Assert.assertTrue(
                    driver.getCurrentUrl().contains(SUCCESS_URL),
                    "Đăng nhập phải thành công"
            );
        }
else {
    WebDriverWait wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(15)
    );

    // Chờ trang không còn ở trang đăng nhập thành công
    wait.until(d ->
            !d.getCurrentUrl().contains(SUCCESS_URL)
    );

    // Chờ trang tải hoàn tất
    wait.until(d ->
            "complete".equals(
                    ((org.openqa.selenium.JavascriptExecutor) d)
                            .executeScript("return document.readyState")
            )
    );

    // Tìm lại ô username trên DOM mới
    wait.until(
            org.openqa.selenium.support.ui.ExpectedConditions
                    .visibilityOfElementLocated(
                            By.name("ten_dang_nhap")
                    )
    );

    Assert.assertFalse(
            driver.getCurrentUrl().contains(SUCCESS_URL),
            "Đăng nhập phải thất bại"
    );
}
        System.out.println(
                "TESTNG DATAPROVIDER: " + username
                + " - " + (expectedSuccess
                ? "DANG NHAP THANH CONG"
                : "DANG NHAP THAT BAI DUNG DU KIEN")
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        System.out.println(
                "TestNG: Giữ Chrome mở để quan sát kết quả."
        );
    }
}