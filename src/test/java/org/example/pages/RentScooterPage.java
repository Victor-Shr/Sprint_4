package org.example.pages;
import org.openqa.selenium.By;

// класс с локаторами формы "Про аренду"
public class RentScooterPage {
    // поле "Когда привезти самокат"
    public By scooterDeliveryTimeRentForm = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    // поле срока аренды самоката
    public By scooterRentTimeRentForm = By.className("Dropdown-placeholder");
    // поле цвета самоката, чекбокс чёрный жемчуг
    public By scooterColourBlackRentForm = By.id("black");
    // поле цвета самоката, чекбокс серая безысходность
    public By scooterColourGreyRentForm = By.id("grey");
    // поле "Комментарий для курьера"
    public By courierCommentRentForm = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    // кнопка Заказать в конце формы про аренду
    public By buttonOrderRentForm = By.xpath(
            ".//div[contains(@class, 'Order_Buttons')]/button[text()='Заказать']");
    // -- кнопка Да в окне "Хотите оформить заказ?" отдельное мелкое окно--
    public By buttonYesWindowRent = By.xpath(
            ".//div[contains(@class, 'Order_Buttons')]/button[text()='Да']");

}
