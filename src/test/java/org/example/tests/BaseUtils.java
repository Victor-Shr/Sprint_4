package org.example.tests;

import org.junit.After;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseUtils {
    protected WebDriver driver;

    public WebDriver createDriver() {
        driver = new ChromeDriver();
        return driver;
    }

    @After
    public void tearDown() {
        driver.quit();
    }

}
