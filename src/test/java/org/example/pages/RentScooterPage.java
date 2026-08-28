package org.example.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// класс с локаторами формы "Про аренду"
public class RentScooterPage {

    private final WebDriver driver;

    public RentScooterPage(WebDriver driver) {
            this.driver = driver;
    }

    // поле "Когда привезти самокат"
    private final By scooterDeliveryTimeRentForm = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    // поле срока аренды самоката
    private final By scooterRentTimeRentForm = By.className("Dropdown-placeholder");
    // поле цвета самоката, чекбокс чёрный жемчуг
    private final By scooterColourBlackRentForm = By.id("black");
    // поле цвета самоката, чекбокс серая безысходность
    private final By scooterColourGreyRentForm = By.id("grey");
    // поле "Комментарий для курьера"
    private final By courierCommentRentForm = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    // кнопка Заказать в конце формы про аренду
    private final By buttonOrderRentForm = By.xpath(
            ".//div[contains(@class, 'Order_Buttons')]/button[text()='Заказать']");
    // -- кнопка Да в окне "Хотите оформить заказ?" отдельное мелкое окно--
    private final By buttonYesWindowRent = By.xpath(
            ".//div[contains(@class, 'Order_Buttons')]/button[text()='Да']");

    // методы для работы с формой аренды
    public void enterScooterDeliveryTimeRentForm(String data) {
        driver.findElement(scooterDeliveryTimeRentForm).sendKeys(data);
        // имитируем нажатие клавиши Enter, что бы закрыть окошко с календарём, которое загораживает поле ввода
        driver.findElement(scooterDeliveryTimeRentForm).sendKeys(org.openqa.selenium.Keys.ENTER);
    }
    // метод выбора времени аренды
    public void choiceScooterRentTimeRentForm(String timeRentScooter) {
        driver.findElement(scooterRentTimeRentForm).click();
        // создаём динамический путь до элемента в списке
        By targetTimeRentScooter = By.xpath("//div[text()='" + timeRentScooter + "']");
        // кликаем по нашему динамическому элементу списка
        driver.findElement(targetTimeRentScooter).click();
    }
    // метод выбора цвета самокта
    public void scooterColourChoice(String colour) {
        // условие для выбора локатора в зависимости от цвета самокта
        if (colour.equals("чёрный жемчуг")) {
            driver.findElement(scooterColourBlackRentForm).click();
        } else if (colour.equals("серая безысходность")) {
            driver.findElement(scooterColourGreyRentForm).click();
        }
    }
    // метод передачи комментария курьеру
    public void enterCourierCommentRentForm(String comment) {
        driver.findElement(courierCommentRentForm).sendKeys(comment);
    }
    // клик по кнопке "Заказать" в конце формы
    public void clickButtonOrderRentForm() {
        driver.findElement(buttonOrderRentForm).click();
    }
    // клик по кнопке "Да" в окне подтверждения
    public void clickButtonYesWindowRent() {
        driver.findElement(buttonYesWindowRent).click();
    }

}
