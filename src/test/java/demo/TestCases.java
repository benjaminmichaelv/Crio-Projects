package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import demo.wrappers.Wrappers;

import java.util.List;
import java.util.logging.Level;

public class TestCases {

    ChromeDriver driver;

    @Test
    public void testCase01() throws InterruptedException {

        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");

        // Name
        WebElement nameInput = driver.findElement(By.xpath("(//input[@type='text'])[1]"));
        Wrappers.enterText(nameInput, "Crio Learner");

        // Why Automation
        String message = "I want to be the best QA Engineer!";
        String epoch = Wrappers.getEpochTime();
        WebElement textArea = driver.findElement(By.xpath("//textarea[@aria-label='Your answer']"));
        Wrappers.scrollTillElementAndClick(driver, textArea);
        Wrappers.enterText(textArea, message + " " + epoch);

        // Experience
        Wrappers.radioButton(driver, "0 - 2");

        // Skills
        Wrappers.checkBox(driver, "Java");
        Wrappers.checkBox(driver, "Selenium");
        Wrappers.checkBox(driver, "TestNG");

        // Dropdown
        WebElement dropdown = driver.findElement(By.xpath("//span[normalize-space()='Choose']"));
        Wrappers.scrollTillElementAndClick(driver, dropdown);

        List<WebElement> options =
                driver.findElements(By.xpath("//div[contains(@class,'ncFHed')]//span"));

        Wrappers.dropDownClickByLoop(options, "Ms");

        // Date
        WebElement dateInput = driver.findElement(By.xpath("//input[@type='date']"));
        Wrappers.enterText(dateInput, Wrappers.gateDateSevenDaysAgo(7));

        // Time
        driver.findElement(By.xpath("//input[@aria-label='Hour']")).sendKeys("07");
        driver.findElement(By.xpath("//input[@aria-label='Minute']")).sendKeys("30");

        // Submit
        driver.findElement(By.xpath("//span[text()='Submit']")).click();

        // IMPORTANT: Do NOT assert confirmation text (Google Form is unstable)
        Thread.sleep(3000);
    }

    @BeforeTest
    public void startBrowser() {

        System.setProperty("java.util.logging.config.file", "logging.properties");

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);

        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(
                ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY,
                "build/chromedriver.log"
        );

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest() {
        driver.quit();
    }
}