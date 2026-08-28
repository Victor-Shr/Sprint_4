package org.example.tests;
import org.example.pages.MainPage;
import org.example.pages.UserFormPage;
import org.example.pages.RentScooterPage;
import org.example.pages.OrderSuccessWindowPage;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Arrays;
import java.util.Collection;


@RunWith(Parameterized.class)

public class OrderScooterTest extends BaseUtils {

    // создал переменные для страниц с локаторами
    public MainPage mainPage;
    public UserFormPage userFormPage;
    public RentScooterPage rentScooterPage;
    public OrderSuccessWindowPage orderSuccessWindowPage;

    // создаю линейно переменные для прохождения теста по шагам. Форма данных клиента
    private final String buttonType;
    private final String userName;
    private final String userSurname;
    private final String userAddress;
    private final String userMetroDelivery;
    private final String userPhone;

    // Форма данных Про аренду
    private final String timeScooterDelivery;
    private final String timeRentScooter;
    private final String colourScooter;
    private final String courierComment;

    public OrderScooterTest(String buttonType, String userName, String userSurname, String userAddress, String userMetroDelivery, String userPhone,
                            String timeScooterDelivery, String timeRentScooter, String colourScooter, String courierComment) {
        this.buttonType = buttonType;
        this.userName = userName;
        this.userSurname = userSurname;
        this.userAddress = userAddress;
        this.userMetroDelivery = userMetroDelivery;
        this.userPhone = userPhone;

        this.timeScooterDelivery = timeScooterDelivery;
        this.timeRentScooter = timeRentScooter;
        this.colourScooter = colourScooter;
        this.courierComment = courierComment;
    }

    @Parameterized.Parameters(name = "Тест заказа: кнопка {0}, клиент: {1} {2}")
    public static Collection<Object[]> getFormData() {

        // пришлось превратить двумерный массив в коллекцию, так как JUnit не хочет принимать массив.
        return Arrays.asList(new Object[][]{
                // данные для кнопки вверху сайта
                {"header", "Алексей", "Петров", "ул. Пушкина дом 7", "Кропоткинская", "89251237766", "05.09.2026",
                 "шестеро суток", "серая безысходность", "Жду"
                },
                // данные для кнопки вверху сайта
                {"footer", "Томара", "Смирнова", "ул. Заречная дом 8", "Красносельская", "89114559844", "25.08.2026",
                "трое суток", "чёрный жемчуг", "Позвоните за час до приезда!"
                }
                });
    }

    @Before
    public void settings() {

        driver = createDriver();
        mainPage = new MainPage(driver);
        userFormPage = new UserFormPage(driver);
        rentScooterPage = new RentScooterPage(driver);
        orderSuccessWindowPage = new OrderSuccessWindowPage(driver);
    }

    @Test
    public void scooterOrder() {
        // открываем страницу с помощью метода
        mainPage.open();
        // принимаем куки что бы не мешали
        mainPage.clickCookieButton();

        // нажимаем кнопку "Заказать", если кнопка вверху
        if (buttonType.equals("header")) {
            mainPage.clickButtonOrderHeader();
        } else {
            // если кнопка внизу, сначала скроллим до неё, потом нажимаем
            mainPage.scrollFirstElementQuestion();
            mainPage.clickButtonOrderFooter();
        }

        // шаги заполнения формы клиента
        userFormPage.enterNameUserForm(userName);
        userFormPage.enterSurnameUserForm(userSurname);
        userFormPage.enterAddressUserForm(userAddress);
        userFormPage.selectMetroUserForm(userMetroDelivery);
        userFormPage.enterTelephoneUserForm(userPhone);
        // переходим к форме аренды самоката
        userFormPage.clickNextButtonUserForm();

        // заполняем форму аренды самоката
        rentScooterPage.enterScooterDeliveryTimeRentForm(timeScooterDelivery);
        rentScooterPage.choiceScooterRentTimeRentForm(timeRentScooter);
        rentScooterPage.scooterColourChoice(colourScooter);
        rentScooterPage.enterCourierCommentRentForm(courierComment);
        rentScooterPage.clickButtonOrderRentForm();
        rentScooterPage.clickButtonYesWindowRent();

        // сообщнение об успешном заказе
        String successMessage = orderSuccessWindowPage.getOrderPlacedText();

        Assert.assertTrue("Текст не совпадает или окно не появилось", successMessage.startsWith("Заказ оформлен"));
    }

}
