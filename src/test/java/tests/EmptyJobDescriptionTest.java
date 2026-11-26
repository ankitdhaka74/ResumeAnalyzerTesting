
package tests;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class EmptyJobDescriptionTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void verifyEmptyJobDescriptionValidation() {
        driver.get("http://localhost:3000/upload");

        Path resumePath = Paths.get(
            "test-data", "sample-resume.pdf"
        ).toAbsolutePath();

        Assert.assertTrue(
            resumePath.toFile().exists(),
            "Sample resume PDF must exist"
        );

        WebElement fileInput = driver.findElement(
            By.cssSelector("input[type='file']")
        );
        fileInput.sendKeys(resumePath.toString());

        WebElement analyzeButton = wait.until(
            org.openqa.selenium.support.ui.ExpectedConditions
                .elementToBeClickable(
                    By.xpath("//button[normalize-space()='Analyze' or .//*[normalize-space()='Analyze']]")
                )
        );

        analyzeButton.click();

        // Check whether the website prevents analysis
        // when the job description is empty.
        boolean validationShown = false;

        try {
            WebElement error = new WebDriverWait(
                driver, Duration.ofSeconds(5)
            ).until(
                org.openqa.selenium.support.ui.ExpectedConditions
                    .visibilityOfElementLocated(
                        By.xpath(
                            "//*[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'job description') " +
                            "or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'required') " +
                            "or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'enter a job')]"
                        )
                    )
            );

            validationShown = error.isDisplayed();
        } catch (org.openqa.selenium.TimeoutException e) {
            validationShown = false;
        }

        Assert.assertTrue(
            validationShown,
            "Expected validation for an empty job description, but none was found"
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
