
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
                currentDriver.getWindowHandles();
                return currentDriver;

            } catch (WebDriverException e) {
                driver.remove();

                try {
                    currentDriver.quit();
                } catch (WebDriverException ignored) {
                    // Phiên đã đóng
                }
            }
        }

        ChromeOptions options = new ChromeOptions();

        boolean isCI = "true".equalsIgnoreCase(
                System.getenv("CI")
        );

        options.addArguments("--disable-gpu");

        if (isCI) {
            // Cấu hình Chrome cho GitHub Actions (Linux)
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--window-size=1920,1080");

        } else {
            // Cấu hình Chrome chạy trên máy Windows
            options.addArguments("--start-maximized");
            options.setExperimentalOption("detach", true);
        }

        WebDriver newDriver = new ChromeDriver(options);
        driver.set(newDriver);

        return newDriver;
    }

    public static synchronized void quitDriver() {

        WebDriver currentDriver = driver.get();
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
