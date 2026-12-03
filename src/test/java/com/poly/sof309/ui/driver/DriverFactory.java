
package com.poly.sof309.ui.driver;

import java.time.Duration;

import org.openqa.selenium.UnexpectedAlertBehaviour;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.WebDriverException;

public class DriverFactory {

    private static WebDriver driver;

    public static WebDriver getDriver() {

        // Kiểm tra phiên Chrome cũ còn hoạt động không
        if (driver != null) {
            try {
                driver.getWindowHandles();
            } catch (WebDriverException e) {
                driver = null;
            }
        }

        // Tạo Chrome mới nếu chưa có phiên hoạt động
        if (driver == null) {
ChromeOptions options = new ChromeOptions();
options.addArguments("--start-maximized");

// Tự động chấp nhận hộp thoại xác nhận JavaScript
options.setUnhandledPromptBehaviour(
    UnexpectedAlertBehaviour.ACCEPT
);

            driver = new ChromeDriver(options);

            driver.manage().timeouts()
                    .pageLoadTimeout(Duration.ofSeconds(30));
        }

        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (WebDriverException e) {
                System.out.println("Chrome đã đóng trước đó.");
            } finally {
                driver = null;
            }
        }
    }
}