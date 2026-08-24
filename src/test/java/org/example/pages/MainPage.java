package org.example.pages;
import org.openqa.selenium.By;

public class MainPage {
        // локатор плашки кук, который загораживает поля ввода
    public By cookieButton = By.id("rcc-confirm-button");
        // Локаторы «Вопросы о важном». 1) Кнопка стрелочка. "Сколько это стоит? И как оплатить?"
    public By paymentAndCostClick = By.id("accordion__heading-0");
        // Текст блока 1
    public By paymentAndCostText = By.cssSelector("#accordion__panel-0 p");
        // 2) Кнопка стрелочка. "Хочу сразу несколько самокатов! Так можно?"
    public By fewScootersClick = By.id("accordion__heading-1");
        // Текст блока 2
    public By fewScootersText = By.cssSelector("#accordion__panel-1 p");
        // 3) Кнопка стрелочка. "Как рассчитывается время аренды?"
    public By rentalTimeClick = By.id("accordion__heading-2");
        // Текст блока 3
    public By rentalTimeText = By.cssSelector("#accordion__panel-2 p");
        // 4) Кнопка стрелочка. "Можно ли заказать самокат прямо на сегодня?"
    public By scooterTodayClick = By.id("accordion__heading-3");
        // Текст блока 4
    public By scooterTodayText = By.cssSelector("#accordion__panel-3 p");
        // 5) Кнопка стрелочка. "Можно ли продлить заказ или вернуть самокат раньше?"
    public By extendOrReturnClick = By.id("accordion__heading-4");
        // Текст блока 5
    public By extendOrReturnText = By.cssSelector("#accordion__panel-4 p");
        // 6) Кнопка стрелочка. "Вы привозите зарядку вместе с самокатом?"
    public By chargerAndScooterClick = By.id("accordion__heading-5");
        // Текст блока 6
    public By chargerAndScooterText = By.cssSelector("#accordion__panel-5 p");
        // 7) Кнопка стрелочка. "Можно ли отменить заказ?"
    public By orderNoteClick = By.id("accordion__heading-6");
        // Текст блока 7
    public By orderNoteText = By.cssSelector("#accordion__panel-6 p");
        // 8) Кнопка стрелочка. "Я жизу за МКАДом, привезёте?"
    public By deliveryMKADClick = By.id("accordion__heading-7");
        // Текст блока 8
    public By deliveryMKADText = By.cssSelector("#accordion__panel-7 p");
        // Локатор для скролла страницы
    public By firstElementQuestion = By.id("accordion__heading-0");
        // кнопка для заказа самоката вверху страницы
    public By buttonOrderHeader = By.xpath(
            ".//div[contains(@class, 'Header_Header')]//button[text()='Заказать']");
        // кнопка для заказа самоката внизу страницы
    public By buttonOrderFooter = By.xpath(
            ".//div[contains(@class, 'Home_FinishButton')]/button[text()='Заказать']");

}
