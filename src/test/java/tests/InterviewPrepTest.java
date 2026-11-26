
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

public class InterviewPrepTest {

    WebDriver driver;

    @Test
    public void testInterviewPrepFeature() {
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
                "Software Engineer Intern. Skills: Java, Python, SQL, React and problem solving.");

        WebElement interviewButton = wait.until(
                d -> d.findElement(By.xpath(
                        "//button[normalize-space()='Interview Prep' " +
                        "or .//*[normalize-space()='Interview Prep']]")));

        Assert.assertTrue(interviewButton.isDisplayed(),
                "Interview Prep button is not visible");

        Assert.assertTrue(interviewButton.isEnabled(),
                "Interview Prep button is disabled");

        interviewButton.click();

        System.out.println(
                "Interview Prep clicked. Checking application response...");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            Assert.fail("Test interrupted");
        }

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/upload"),
                "Unexpected navigation after clicking Interview Prep");

        System.out.println("Interview Prep interaction completed.");
    }

    @AfterMethod
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
