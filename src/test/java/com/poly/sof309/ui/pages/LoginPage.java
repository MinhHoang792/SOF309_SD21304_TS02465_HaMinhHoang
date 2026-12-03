
package com.poly.sof309.ui.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BasePage {

    private final WebDriverWait wait;

    private final By usernameInput =
            By.name("ten_dang_nhap");

    private final By passwordInput =
            By.name("mat_khau");

    private final By loginButton =
            By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) {
        super(driver);

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15)
        );
    }

    public void enterUsername(String username) {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(usernameInput)
        ).clear();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(usernameInput)
        ).sendKeys(username);
    }

    public void enterPassword(String password) {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(passwordInput)
        ).clear();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(passwordInput)
        ).sendKeys(password);
    }

    public void clickLogin() {
        wait.until(
                ExpectedConditions.elementToBeClickable(loginButton)
        ).click();
    }

    public boolean isUsernameDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(usernameInput)
        ).isDisplayed();
    }

    public boolean isPasswordDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(passwordInput)
        ).isDisplayed();
    }

    public boolean isLoginButtonDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginButton)
        ).isDisplayed();
    }

    public boolean isLoginFormDisplayed() {
        return isUsernameDisplayed()
                && isPasswordDisplayed()
                && isLoginButtonDisplayed();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}
