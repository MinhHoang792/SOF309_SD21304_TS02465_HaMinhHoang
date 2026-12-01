
package com.poly.sof309.ui.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By txtUsername =
            By.name("ten_dang_nhap");

    private final By txtPassword =
            By.name("mat_khau");

    private final By btnLogin =
            By.cssSelector("button[type='submit']");

    private final By lblErrorMessage =
            By.cssSelector(".thong-bao-loi");

    private final By lblTitle =
            By.cssSelector(".tieu-de-dang-nhap");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );
    }

    public void enterUsername(String username) {
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(txtUsername)
        ).sendKeys(username);
    }

    public void enterPassword(String password) {
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(txtPassword)
        ).sendKeys(password);
    }

    public void clickLogin() {
        wait.until(
            ExpectedConditions.elementToBeClickable(btnLogin)
        ).click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(lblErrorMessage)
        ).getText().trim();
    }

    public String getTitle() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(lblTitle)
        ).getText().trim();
    }
}