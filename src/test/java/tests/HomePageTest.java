
package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class HomePageTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    public void verifyUploadPageLoads() {
        driver.get("http://localhost:3000/upload");

        Assert.assertTrue(
            driver.getTitle().contains("AI Resume Analyzer"),
            "Upload page title should contain AI Resume Analyzer"
        );

        List<WebElement> fileInputs =
            driver.findElements(By.cssSelector("input[type='file']"));

        Assert.assertFalse(
            fileInputs.isEmpty(),
            "Resume upload input should exist"
        );

        List<WebElement> jobDescriptionFields =
            driver.findElements(By.tagName("textarea"));

        Assert.assertFalse(
            jobDescriptionFields.isEmpty(),
            "Job description text area should exist"
        );

        System.out.println("Upload page loaded successfully.");
        System.out.println("Page title: " + driver.getTitle());
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
