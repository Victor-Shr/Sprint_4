package org.example.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// класс с локаторами формы "Для кого самокат"
public class UserFormPage {

    private final WebDriver driver;

    public UserFormPage(WebDriver driver) {
        this.driver = driver;
    }

    // поле имя в форме заказа самокатата
    private final By nameUserForm = By.xpath(".//input[@placeholder='* Имя']");
    // поле фамилия в форме заказа самокатата
    private final By surnameUserForm = By.xpath(".//input[@placeholder='* Фамилия']");
    // поле адрес в форме заказа самокатата
    private final By addressUserForm = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    // поле выбора метро в форме заказа самокатата
    private final By metroUserForm = By.xpath(".//input[@placeholder='* Станция метро']");
    // поле ввода телефона в форме заказа самокатата
    private final By telephoneUserForm = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    // кнопка перехода в форме заказа самоката "Далее"
    private final By nextButtonUserForm = By.xpath(".//button[contains(@class, 'Button_Middle')]");

    // методы для работы с формой; методы ввода данных пользователя
    public void enterNameUserForm(String name) {
        driver.findElement(nameUserForm).sendKeys(name);
    }
    public void enterSurnameUserForm(String surname) {
        driver.findElement(surnameUserForm).sendKeys(surname);
    }
    public void enterAddressUserForm(String address) {
        driver.findElement(addressUserForm).sendKeys(address);
    }
    // метод выбора станции метро
    public void selectMetroUserForm(String stationName) {
        // 1) Кликаем по выпадающему списку
        driver.findElement(metroUserForm).click();
        // 2) создаю хитрый динамический локатор для определения метро
        By targetMetroStation = By.xpath("//div[text()='" + stationName + "']/ancestor::button");
        // ожидание пока список станиций загрузится
        new WebDriverWait(driver, java.time.Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(targetMetroStation));
        // 4) Кликаем по нужной станции
        driver.findElement(targetMetroStation).click();
    }
    public void enterTelephoneUserForm(String telephone) {
        driver.findElement(telephoneUserForm).sendKeys(telephone);
    }
    // метод клика по кнопке перехода "Далее"
    public void clickNextButtonUserForm() {
        driver.findElement(nextButtonUserForm).click();
    }

}
