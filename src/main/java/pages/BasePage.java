package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class BasePage {

    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    protected void click(By locator) {
        driver.findElement(locator).click();
    }

    protected void type(By locator, String value) {
        driver.findElement(locator).sendKeys(value);
    }

    protected String getText(By locator) {
        return driver.findElement(locator).getText();
    }
}
