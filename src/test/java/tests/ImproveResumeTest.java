
package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.time.Duration;

public class ImproveResumeTest {

    WebDriver driver;

    @Test
    public void testImproveResumeFeature() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://localhost:3000/upload");

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement resumeInput = wait.until(
                d -> d.findElement(
                        By.cssSelector("input[type='file']")));

        File resume = new File("test-data/sample-resume.pdf");

        Assert.assertTrue(resume.exists(),
                "Sample resume PDF was not found");

        resumeInput.sendKeys(resume.getAbsolutePath());

        WebElement jobDescription =
                driver.findElement(By.tagName("textarea"));

        jobDescription.sendKeys(
                "Software Engineer Intern. Required skills: Java, Python, SQL, React and problem solving.");

        WebElement improveButton = wait.until(
                d -> d.findElement(By.xpath(
                        "//button[normalize-space()='Improve' " +
                        "or .//*[normalize-space()='Improve']]")));

        Assert.assertTrue(improveButton.isDisplayed(),
                "Improve button is not visible");

        Assert.assertTrue(improveButton.isEnabled(),
                "Improve button is disabled");

        improveButton.click();

        System.out.println(
                "Improve button clicked. Checking application response...");

        // Allow time for the application to respond.
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            Assert.fail("Test interrupted");
        }

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/upload"),
                "Application unexpectedly navigated away from the upload page");

        System.out.println("Improve feature interaction completed.");
    }

    @AfterMethod
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
