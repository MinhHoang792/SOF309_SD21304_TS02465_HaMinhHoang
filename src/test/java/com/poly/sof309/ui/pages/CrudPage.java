
package com.poly.sof309.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CrudPage extends BasePage {

    public CrudPage(WebDriver driver) {
        super(driver);
    }

    // CREATE
    public void create(By locator, String value) {
        WebElement element = find(locator);
        element.clear();
        element.sendKeys(value);
    }

    // READ
    public String read(By locator) {
        return find(locator).getText();
    }

    public boolean isDisplayed(By locator) {
        return super.isDisplayed(locator);
    }

    // UPDATE
    public void update(By locator, String value) {
        WebElement element = find(locator);
        element.clear();
        element.sendKeys(value);
    }

    // DELETE
    public void delete(By locator) {
        click(locator);
    }

    // Chọn dữ liệu trong dropdown
    public void select(By locator, String value) {
        new Select(find(locator)).selectByValue(value);
    }

    // Xác nhận xóa
    public void confirmDelete() {
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }

public boolean containsText(By locator, String value) {
    if (value == null || value.trim().isEmpty()) {
        return false;
    }

    return read(locator).contains(value.trim());
}
}
