
package com.poly.sof309.ui.testng.listeners;

import com.poly.sof309.ui.driver.DriverFactory;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        WebDriver driver = DriverFactory.getDriver();

        if (driver == null) {
            System.out.println("Không tìm thấy WebDriver để chụp ảnh.");
            return;
        }

        try {
            // Tạo thư mục screenshots nếu chưa tồn tại
            Path directory = Paths.get("screenshots");
            Files.createDirectories(directory);

            // Tạo tên ảnh theo tên test và thời gian
            String time = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
            );

            String fileName = result.getName() + "_" + time + ".png";

            // Chụp ảnh màn hình
            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            Path destination = directory.resolve(fileName);

            Files.copy(source.toPath(), destination);

            System.out.println(
                    "Đã lưu screenshot: " + destination.toAbsolutePath()
            );

        } catch (IOException | RuntimeException e) {
            System.out.println(
                    "Không thể chụp screenshot: " + e.getMessage()
            );
        }
    }
}
