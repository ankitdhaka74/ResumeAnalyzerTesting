
package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class AnalyzeWithoutResumeTest {

    private WebDriver driver;

    @Test
    public void testAnalyzeWithoutResume() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://localhost:3000/upload");

        WebElement jobDescription =
                driver.findElement(By.tagName("textarea"));

        jobDescription.sendKeys(
                "Software Engineer Intern. Required skills: Java, Python and SQL.");

        WebElement analyzeButton = driver.findElement(
                By.xpath("//button[normalize-space()='Analyze' " +
                        "or .//*[normalize-space()='Analyze']]"));

        // Verify that Analyze cannot be used without a resume.
        Assert.assertFalse(
                analyzeButton.isEnabled(),
                "Analyze should be disabled when no resume is uploaded.");

        System.out.println(
                "PASS: Analyze button is disabled without a resume.");
    }

    @AfterMethod
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
