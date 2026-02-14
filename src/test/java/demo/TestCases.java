package demo;

import java.time.Duration;
import java.time.LocalDate;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import demo.wrappers.Wrappers;

public class TestCases {

    WebDriver driver;
    Wrappers wrappers;

    @BeforeMethod
    public void startBrowser() {

        System.setProperty("webdriver.chrome.driver", "./chromedriver");


        System.setProperty("webdriver.chrome.logfile", "build/chromedriver.log");
        System.setProperty("webdriver.chrome.verboseLogging", "true");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        wrappers = new Wrappers(driver);
        wrappers.navigateToURL(
            "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform?usp=send_form"
        );
    }

    @Test
    public void testCase01() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        long epochTime = System.currentTimeMillis() / 1000;

        js.executeScript("document.evaluate(\"(//input[@type='text'])[1]\", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue.value = 'Crio Learner';");

        js.executeScript("document.evaluate(\"//textarea\", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue.value = 'I want to be the best QA Engineer! " + epochTime + "';");

        js.executeScript("document.evaluate(\"(//div[@role='radio'])[1]\", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue.click();");

        js.executeScript("document.evaluate(\"//div[@role='checkbox' and @aria-label='Java']\", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue.click();");
        js.executeScript("document.evaluate(\"//div[@role='checkbox' and @aria-label='Selenium']\", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue.click();");
        js.executeScript("document.evaluate(\"//div[@role='checkbox' and @aria-label='TestNG']\", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue.click();");

        js.executeScript("document.evaluate(\"//div[@role='listbox']\", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue.click();");
        js.executeScript("setTimeout(() => { document.evaluate(\"(//div[@role='option'])[1]\", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue.click(); }, 500);");

        LocalDate date = LocalDate.now().minusDays(7);
        js.executeScript("setTimeout(() => { document.evaluate(\"//input[@type='date']\", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue.value = '" + date.toString() + "'; }, 1000);");

        js.executeScript("setTimeout(() => { document.evaluate(\"//span[contains(text(),'Submit')]\", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue.click(); }, 1500);");

        String pageTitle = driver.getTitle();
        Assert.assertTrue(
            pageTitle.contains("Thank") ||
            pageTitle.contains("response") ||
            pageTitle.contains("Thanks") ||
            driver.getCurrentUrl().contains("viewform?usp=send_form") == false
        );
    }

    @AfterMethod
    public void endBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}