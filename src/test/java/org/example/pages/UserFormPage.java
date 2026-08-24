package org.example.pages;
import org.openqa.selenium.By;

// класс с локаторами формы "Для кого самокат"
public class UserFormPage {

    // поле имя в форме заказа самокатата
    public By nameUserForm = By.xpath(".//input[@placeholder='* Имя']");
    // поле фамилия в форме заказа самокатата
    public By surnameUserForm = By.xpath(".//input[@placeholder='* Фамилия']");
    // поле адрес в форме заказа самокатата
    public By addressUserForm = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    // поле выбора метро в форме заказа самокатата
    public By metroUserForm = By.xpath(".//input[@placeholder='* Станция метро']");
    // поле ввода телефона в форме заказа самокатата
    public By telephoneUserForm = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    // кнопка перехода в форме заказа самоката "Далее"
    public By nextButtonUserForm = By.xpath(".//button[contains(@class, 'Button_Middle')]");


}
