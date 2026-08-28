package org.example.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.junit.Assert;

public class OrderSuccessWindowPage {
    private final WebDriver driver;

    public OrderSuccessWindowPage(WebDriver driver) {
        this.driver = driver;
    }

    // локатор окна с сообщением об успешном создании заказа "Заказ оформлен"
    private final By windowOrderPlaced = By.xpath(".//div[contains(@class, 'Order_ModalHeader')]");

    // метод получения текста из окна об успешном заказе
    public String getOrderPlacedText() {
        // ожидание загрузки окна с успешным сообщением
        new WebDriverWait(driver, java.time.Duration.ofSeconds(3))
                .until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(windowOrderPlaced));
        return driver.findElement(windowOrderPlaced).getText();

    }

}
