package org.example.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;


public class MainPage {

    private final WebDriver driver;

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }
    // константа для главной страницы
    public static final String URL = "https://qa-scooter.praktikum-services.ru";

    // локатор плашки кук, который загораживает поля ввода
    private final By cookieButton = By.id("rcc-confirm-button");
        // Локаторы «Вопросы о важном». 1) Кнопка стрелочка. "Сколько это стоит? И как оплатить?"
    private final By paymentAndCost = By.id("accordion__heading-0");
        // Текст блока 1
    private final By paymentAndCostText = By.cssSelector("#accordion__panel-0 p");
        // 2) Кнопка стрелочка. "Хочу сразу несколько самокатов! Так можно?"
    private final By fewScooters = By.id("accordion__heading-1");
        // Текст блока 2
    private final By fewScootersText = By.cssSelector("#accordion__panel-1 p");
        // 3) Кнопка стрелочка. "Как рассчитывается время аренды?"
    private final By rentalTime = By.id("accordion__heading-2");
        // Текст блока 3
    private final By rentalTimeText = By.cssSelector("#accordion__panel-2 p");
        // 4) Кнопка стрелочка. "Можно ли заказать самокат прямо на сегодня?"
    private final By scooterToday = By.id("accordion__heading-3");
        // Текст блока 4
    private final By scooterTodayText = By.cssSelector("#accordion__panel-3 p");
        // 5) Кнопка стрелочка. "Можно ли продлить заказ или вернуть самокат раньше?"
    private final By extendOrReturn = By.id("accordion__heading-4");
        // Текст блока 5
    private final By extendOrReturnText = By.cssSelector("#accordion__panel-4 p");
        // 6) Кнопка стрелочка. "Вы привозите зарядку вместе с самокатом?"
    private final By chargerAndScooter = By.id("accordion__heading-5");
        // Текст блока 6
    private final By chargerAndScooterText = By.cssSelector("#accordion__panel-5 p");
        // 7) Кнопка стрелочка. "Можно ли отменить заказ?"
    private final By orderNote = By.id("accordion__heading-6");
        // Текст блока 7
    private final By orderNoteText = By.cssSelector("#accordion__panel-6 p");
        // 8) Кнопка стрелочка. "Я жизу за МКАДом, привезёте?"
    private final By deliveryMKAD = By.id("accordion__heading-7");
        // Текст блока 8
    private final By deliveryMKADText = By.cssSelector("#accordion__panel-7 p");
        // Локатор для скролла страницы
    private final By firstElementQuestion = By.id("accordion__heading-0");
        // кнопка для заказа самоката вверху страницы
    private final By buttonOrderHeader = By.xpath(
            ".//div[contains(@class, 'Header_Header')]//button[text()='Заказать']");
        // кнопка для заказа самоката внизу страницы
    private final By buttonOrderFooter = By.xpath(
            ".//div[contains(@class, 'Home_FinishButton')]/button[text()='Заказать']");

    // метод открытия главной страницы
    public void open() {
        driver.get(URL);
    }
    // методы для работы с локаторами; принять куки
    public void clickCookieButton() {
        driver.findElement(cookieButton).click();
    }
    // универсальный метод для клика по вопросу, локатор динамически создаётся внутри
    public void clickQuestion(int index) {
        By questionLocator = By.id("accordion__heading-" + index);
        driver.findElement(questionLocator).click();
    }
    // универсальный метод для получения текста вопроса, локатор динамически создаётся внутри
    public String textQuestion(int index) {
        By answerLocator = By.cssSelector("#accordion__panel-" + index + " p");
        // добавил ожидание
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(answerLocator));
        return driver.findElement(answerLocator).getText();
    }
    // Метод для скролла страницы
    public void scrollFirstElementQuestion() {
        // находим элемент до которого прокручиваем страницу
        WebElement element = driver.findElement(firstElementQuestion);
        // приводим драйвер к типу JS; прокручиваем страницу до элемента
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        // ждём состояния кликабельности элемента
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(element));
    }
    // клик по кнопке вверху страницы
    public void clickButtonOrderHeader() {
        driver.findElement(buttonOrderHeader).click();
    }
    // клик по кнопке внизу страницы
    public void clickButtonOrderFooter() {
        driver.findElement(buttonOrderFooter).click();
    }


}
