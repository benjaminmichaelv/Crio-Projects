package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Wrappers {

    WebDriver driver;

    public Wrappers(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToURL(String url) {
        driver.get(url);
    }

    public void click(By locator) {
        driver.findElement(locator).click();
    }

    public void sendKeys(By locator, String text) {
        driver.findElement(locator).clear();
        driver.findElement(locator).sendKeys(text);
    }

    public String getText(By locator) {
        return driver.findElement(locator).getText();
    }
}
