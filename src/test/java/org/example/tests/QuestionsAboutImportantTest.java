package org.example.tests;

import org.example.pages.MainPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import org.junit.Assert;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.JavascriptExecutor;
import java.util.Arrays;
import java.util.Collection;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

// скорее всего параметризация нужна здесь. Делаю через неё что бы не повторять код и не переделывать.
@RunWith(Parameterized.class)
public class QuestionsAboutImportantTest {
    public WebDriver driver;
    public MainPage mainPage;

    private final By questionClick;
    private final By answerLocator;
    private final String expectedText;

    public QuestionsAboutImportantTest(By questionClick, By answerLocator, String expectedText) {
        this.questionClick = questionClick;
        this.answerLocator = answerLocator;
        this.expectedText = expectedText;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> getTestData() {
        MainPage page = new MainPage();

        // пришлось превратить двумерный массив в коллекцию, так как JUnit не хочет принимать массив.
        return Arrays.asList(new Object[][]{
                {page.paymentAndCostClick, page.paymentAndCostText, "Сутки — 400 рублей. Оплата курьеру — наличными или картой." },
                {page.fewScootersClick, page.fewScootersText, "Пока что у нас так: один заказ — один самокат. " +
                        "Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."},
                {page.rentalTimeClick, page.rentalTimeText, "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат " +
                        "8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру." +
                        " Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."},
                {page.scooterTodayClick, page.scooterTodayText, "Только начиная с завтрашнего дня. Но скоро станем расторопнее."},
                {page.extendOrReturnClick, page. extendOrReturnText, "Пока что нет! Но если что-то срочное — " +
                        "всегда можно позвонить в поддержку по красивому номеру 1010."},
                {page.chargerAndScooterClick, page.chargerAndScooterText, "Самокат приезжает к вам с полной зарядкой. " +
                        "Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."},
                {page.orderNoteClick, page.orderNoteText, "Да, пока самокат не привезли. Штрафа не будет, " +
                        "объяснительной записки тоже не попросим. Все же свои."},
                {page.deliveryMKADClick, page.deliveryMKADText, "Да, обязательно. Всем самокатов! И Москве, и Московской области."},
        });
    }

    @Before
    public void settings() {
        driver = new ChromeDriver();
        mainPage = new MainPage();
    }

    @Test
    public void checkQuestions() {
        driver.get("https://qa-scooter.praktikum-services.ru"); // открываем страницу тестирования
        // принимаем куки что бы не мешали
        driver.findElement(mainPage.cookieButton).click();
        // прокрутка страницы до списка с воросами
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();",
                driver.findElement(mainPage.firstElementQuestion));
        // клик по вопросу
        driver.findElement(questionClick).click();
        // добавил явное ожидание что бы браузер успел прогрузить элемент
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.visibilityOfElementLocated(answerLocator));
        // записываем актуальный текст ответа в переменную
        String actualText = driver.findElement(answerLocator).getText();
        // сравниваем тексты через AssertEquals
        Assert.assertEquals("Текст ответа на вопрос о важном не совпадает!", expectedText, actualText);
    }

    @After
    public void tearDown() {
        driver.quit();
    }

}
