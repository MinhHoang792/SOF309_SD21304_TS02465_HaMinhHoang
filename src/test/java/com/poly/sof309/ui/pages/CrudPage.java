
package com.poly.sof309.ui.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CrudPage extends BasePage {

    // =====================================
    // 1. CONSTRUCTOR
    // =====================================

    private final WebDriverWait pageWait;

    public CrudPage(WebDriver driver) {

        super(driver);

        this.pageWait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15)
        );
    }

    // =====================================
    // 2. LOCATORS
    // =====================================

    private final By productTable =
            By.cssSelector("table.bang-du-lieu");

    private final By productRows =
            By.cssSelector("tbody tr");

    private final By categorySelect =
            By.xpath(
                "//label[contains(.,'Danh mục')]/following::select[1]"
            );

    private final By productNameInput =
            By.xpath(
                "//label[contains(.,'Tên sản phẩm')]/following::input[1]"
            );

    private final By priceInput =
            By.xpath(
                "//label[contains(.,'Giá bán')]/following::input[1]"
            );

    private final By imageInput =
            By.xpath(
                "//label[contains(.,'Tên file hình ảnh')]/following::input[1]"
            );

    private final By descriptionInput =
            By.xpath(
                "//label[contains(.,'Mô tả')]/following::textarea[1]"
            );

    private final By statusSelect =
            By.xpath(
                "//label[contains(.,'Trạng thái')]/following::select[1]"
            );

    private final By addButton =
            By.xpath(
                "//button[contains(normalize-space(.),'Thêm mới')]"
            );

    private final By updateButton =
            By.xpath(
                "//button[contains(normalize-space(.),'Cập nhật') " +
                "or contains(normalize-space(.),'Lưu')]"
            );

    // =====================================
    // 3. WAIT METHODS
    // =====================================

    private WebElement waitVisible(By locator) {

        return pageWait.until(
                ExpectedConditions.refreshed(
                        ExpectedConditions.visibilityOfElementLocated(
                                locator
                        )
                )
        );
    }

    private WebElement waitClickable(By locator) {

        return pageWait.until(
                ExpectedConditions.refreshed(
                        ExpectedConditions.elementToBeClickable(
                                locator
                        )
                )
        );
    }

    // =====================================
    // 4. COMMON METHODS
    // =====================================

    public void create(By locator, String value) {

        WebElement element = waitVisible(locator);

        element.clear();
        element.sendKeys(value);
    }

    public void update(By locator, String value) {

        WebElement element = waitVisible(locator);

        element.clear();
        element.sendKeys(value);
    }

    public String read(By locator) {

        return waitVisible(locator).getText();
    }

    public boolean isDisplayed(By locator) {

        try {

            return waitVisible(locator).isDisplayed();

        } catch (StaleElementReferenceException e) {

            return false;
        }
    }

    public boolean containsText(
            By locator,
            String value) {

        if (value == null || value.trim().isEmpty()) {
            return false;
        }

        return read(locator).contains(value.trim());
    }

    private void clickFresh(By locator) {

        waitClickable(locator).click();
    }

    // =====================================
    // 5. DROPDOWN METHODS
    // =====================================

    public void select(
            By locator,
            String value) {

        WebElement element = waitVisible(locator);

        Select dropdown = new Select(element);

        dropdown.selectByValue(value);
    }

    public void selectOptionContaining(
            By locator,
            String expectedText) {

        WebElement element = waitVisible(locator);

        Select dropdown = new Select(element);

        for (WebElement option : dropdown.getOptions()) {

            String optionText = option.getText().trim();

            if (optionText.contains(expectedText)) {

                dropdown.selectByVisibleText(optionText);

                return;
            }
        }

        throw new NoSuchElementException(
                "Không tìm thấy lựa chọn: " + expectedText
        );
    }

    // =====================================
    // 6. CREATE PRODUCT
    // =====================================

    public void createProduct(
            String category,
            String name,
            String price,
            String image,
            String description,
            String status) {

        // Chọn danh mục
        selectOptionContaining(
                categorySelect,
                category
        );

        // Nhập tên sản phẩm
        create(
                productNameInput,
                name
        );

        // Nhập giá bán
        create(
                priceInput,
                price
        );

        // Nhập hình ảnh
        create(
                imageInput,
                image
        );

        // Nhập mô tả
        create(
                descriptionInput,
                description
        );

        // Chọn trạng thái
        selectOptionContaining(
                statusSelect,
                status
        );

        // Nhấn nút thêm mới
        clickFresh(addButton);
    }

    // =====================================
    // 7. READ PRODUCT
    // =====================================

    public int getProductRowCount() {

        try {

            WebElement table = waitVisible(productTable);

            return table.findElements(productRows).size();

        } catch (StaleElementReferenceException e) {

            return 0;
        }
    }

    // =====================================
    // 8. CHECK PRODUCT EXISTS
    // =====================================

    public boolean isProductPresent(String productName) {

        if (productName == null ||
                productName.trim().isEmpty()) {

            return false;
        }

        String expectedName = productName.trim();

        try {

            // XPath so sánh chính xác tên sản phẩm
            String xpath =
                    "//table[contains(concat(' ', normalize-space(@class), ' '), ' bang-du-lieu ')]"
                    + "/tbody/tr[td[normalize-space(.)="
                    + xpathLiteral(expectedName)
                    + "]]";

            // Tìm lại phần tử từ DOM hiện tại
            List<WebElement> products =
                    driver.findElements(By.xpath(xpath));

            return !products.isEmpty();

        } catch (StaleElementReferenceException e) {

            return false;

        } catch (WebDriverException e) {

            String message = e.getMessage();

            if (message != null &&
                    message.contains(
                        "Node with given id does not belong to the document"
                    )) {

                return false;
            }

            throw e;
        }
    }

    // =====================================
    // 9. FIND PRODUCT ROW
    // =====================================

    private By getProductRow(String productName) {

        return By.xpath(
                ".//tbody/tr[td[normalize-space(.)="
                + xpathLiteral(productName)
                + "]]"
        );
    }

    // Chuyển chuỗi thành XPath literal an toàn
    private String xpathLiteral(String value) {

        if (!value.contains("'")) {

            return "'" + value + "'";
        }

        if (!value.contains("\"")) {

            return "\"" + value + "\"";
        }

        String[] parts = value.split("'", -1);

        StringBuilder result =
                new StringBuilder("concat(");

        for (int i = 0; i < parts.length; i++) {

            if (i > 0) {

                result.append(", \"'\", ");
            }

            result.append("'")
                    .append(parts[i])
                    .append("'");
        }

        result.append(")");

        return result.toString();
    }

    // =====================================
    // 10. FIND PRODUCT ROW ELEMENT
    // =====================================

    private WebElement findProductRow(String productName) {

        WebElement table = waitVisible(productTable);

        return table.findElement(
                getProductRow(productName)
        );
    }

    // =====================================
    // 11. FIND ACTION BUTTON
    // =====================================

    private List<WebElement> getProductButtons(
            String productName) {

        WebElement row = findProductRow(productName);

        return row.findElements(
                By.cssSelector("button, a")
        );
    }

    private WebElement findActionButton(
            String productName,
            String action) {

        List<WebElement> buttons =
                getProductButtons(productName);

        for (WebElement button : buttons) {

            String text = button.getText();

            String title = button.getAttribute("title");

            String ariaLabel =
                    button.getAttribute("aria-label");

            String content =
                    (text == null ? "" : text) + " "
                    + (title == null ? "" : title) + " "
                    + (ariaLabel == null ? "" : ariaLabel);

            if (content.toLowerCase().contains(
                    action.toLowerCase())) {

                return button;
            }
        }

        // Phương án dự phòng nếu nút chỉ có icon
        if (action.equalsIgnoreCase("sửa")
                && buttons.size() >= 1) {

            return buttons.get(0);
        }

        if (action.equalsIgnoreCase("xóa")
                && buttons.size() >= 2) {

            return buttons.get(1);
        }

        throw new NoSuchElementException(
                "Không tìm thấy nút " + action
                + " của sản phẩm: " + productName
        );
    }

    // =====================================
    // 12. UPDATE PRODUCT
    // =====================================

    public void clickEditProduct(String productName) {

        WebElement editButton =
                findActionButton(productName, "sửa");

        editButton.click();
    }

    public void updateProduct(
            String category,
            String newName,
            String newPrice,
            String image,
            String description,
            String status) {

        // Chọn danh mục
        selectOptionContaining(
                categorySelect,
                category
        );

        // Cập nhật tên sản phẩm
        update(
                productNameInput,
                newName
        );

        // Cập nhật giá
        update(
                priceInput,
                newPrice
        );

        // Cập nhật hình ảnh
        update(
                imageInput,
                image
        );

        // Cập nhật mô tả
        update(
                descriptionInput,
                description
        );

        // Cập nhật trạng thái
        selectOptionContaining(
                statusSelect,
                status
        );

        // Nhấn nút cập nhật
        clickFresh(updateButton);
    }

    // =====================================
    // 13. DELETE PRODUCT
    // =====================================

    public void deleteProduct(String productName) {

        WebElement deleteButton =
                findActionButton(productName, "xóa");

        deleteButton.click();
    }

    // =====================================
    // 14. CONFIRM DELETE
    // =====================================

    public void confirmDelete() {

        Alert alert = pageWait.until(
                ExpectedConditions.alertIsPresent()
        );

        alert.accept();
    }

}
