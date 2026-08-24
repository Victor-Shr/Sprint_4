package org.example.pages;
import org.openqa.selenium.By;

public class OrderSuccessWindowPage {
    // окно с сообщением об успешном создании заказа "Заказ оформлен"
    public By windowOrderPlaced = By.xpath(".//div[contains(@class, 'Order_ModalHeader')]");
}
