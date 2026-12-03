
package com.poly.sof309.ui.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    private DriverFactory() {
    }

    public static synchronized WebDriver getDriver() {

        WebDriver currentDriver = driver.get();

        if (currentDriver != null) {
            try {
                // Kiểm tra Chrome session còn hoạt động
                currentDriver.getWindowHandles();
                return currentDriver;

            } catch (WebDriverException e) {
                // Phiên cũ không còn hoạt động
                driver.remove();

                try {
                    currentDriver.quit();
                } catch (WebDriverException ignored) {
                    // Phiên đã đóng, không cần xử lý thêm
                }
            }
        }

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--disable-gpu");
        options.addArguments("--start-maximized");

        // Giữ cửa sổ Chrome sau khi WebDriver kết thúc
        options.setExperimentalOption("detach", true);

        WebDriver newDriver = new ChromeDriver(options);

        driver.set(newDriver);

        return newDriver;
    }

    public static synchronized void quitDriver() {

        WebDriver currentDriver = driver.get();

        // Xóa tham chiếu trước khi đóng
        driver.remove();

        if (currentDriver != null) {
            try {
                currentDriver.quit();

            } catch (WebDriverException e) {
                System.out.println(
                        "Chrome đã đóng hoặc mất kết nối."
                );
            }
        }
    }
}
