package demo.wrappers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Wrappers {

    public static boolean enterText(WebElement element, String text) {
        try {
            element.clear();
            element.sendKeys(text);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static void scrollTillElementAndClick(WebDriver driver, WebElement element) {
        try {
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView(true);", element);
            element.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void waitUntilVisible(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public static void radioButton(ChromeDriver driver, String text) {
        WebElement element = driver.findElement(
                By.xpath("//span[contains(text(),'" + text + "')]"));
        element.click();
    }

    public static void checkBox(ChromeDriver driver, String text) {
        WebElement element = driver.findElement(
                By.xpath("//span[contains(text(),'" + text + "')]"));
        element.click();
    }

    public static void dropDownClickByLoop(List<WebElement> elements, String value) {
        for (WebElement element : elements) {
            if (element.getText().equals(value)) {
                element.click();
                break;
            }
        }
    }

    public static String gateDateSevenDaysAgo(int days) {
        LocalDate date = LocalDate.now().minusDays(days);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return date.format(formatter);
    }

    public static String getEpochTime() {
        return String.valueOf(System.currentTimeMillis());
    }
}