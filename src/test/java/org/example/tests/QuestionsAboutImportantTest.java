package org.example.tests;

import org.example.pages.MainPage;
import org.junit.Before;
import org.junit.Test;
import org.junit.Assert;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Arrays;
import java.util.Collection;

// скорее всего параметризация нужна здесь. Делаю через неё что бы не повторять код и не переделывать.
@RunWith(Parameterized.class)
public class QuestionsAboutImportantTest extends BaseUtils {
    public MainPage mainPage;

    private final int questionIndex;
    private final String expectedText;

    public QuestionsAboutImportantTest(int questionIndex, String expectedText) {
        this.questionIndex = questionIndex;
        this.expectedText = expectedText;
    }

    @Parameterized.Parameters(name = "Тестовые данные: {0}")
    public static Collection<Object[]> getTestData() {
        // пришлось превратить двумерный массив в коллекцию, так как JUnit не хочет принимать массив.
        return Arrays.asList(new Object[][]{
                {0, "Сутки — 400 рублей. Оплата курьеру — наличными или картой." },
                {1, "Пока что у нас так: один заказ — один самокат. " +
                        "Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."},
                {2, "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат " +
                        "8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру." +
                        " Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."},
                {3, "Только начиная с завтрашнего дня. Но скоро станем расторопнее."},
                {4, "Пока что нет! Но если что-то срочное — " +
                        "всегда можно позвонить в поддержку по красивому номеру 1010."},
                {5, "Самокат приезжает к вам с полной зарядкой. " +
                        "Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."},
                {6, "Да, пока самокат не привезли. Штрафа не будет, " +
                        "объяснительной записки тоже не попросим. Все же свои."},
                {7, "Да, обязательно. Всем самокатов! И Москве, и Московской области."},
        });
    }

    @Before
    public void settings() {
        driver = createDriver();
        mainPage = new MainPage(driver);
    }

    @Test
    public void checkQuestions() {
        // открываем страницу с помощью метода
        mainPage.open();
        // принимаем куки что бы не мешали
        mainPage.clickCookieButton();
        // прокрутка страницы до списка с воросами
        mainPage.scrollFirstElementQuestion();
        // клик по вопросу
        mainPage.clickQuestion(questionIndex);
        // записываем актуальный текст ответа в переменную
        String actualText = mainPage.textQuestion(questionIndex);
        // сравниваем тексты через AssertEquals
        Assert.assertEquals("Текст ответа на " + (questionIndex + 1) + " вопрос о важном не совпадает!", expectedText, actualText);
    }

}
