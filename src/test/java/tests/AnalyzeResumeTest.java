
package tests;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnalyzeResumeTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(60)
        );
    }

    @Test
    public void verifyResumeAnalysis() {

        driver.get("http://localhost:3000/upload");

        // Step 1: Verify upload page
        Assert.assertTrue(
            driver.getTitle().contains("AI Resume Analyzer"),
            "Resume Analyzer page did not load"
        );

        // Step 2: Upload the sample resume
        Path resumePath = Paths.get(
            "test-data", "sample-resume.pdf"
        ).toAbsolutePath();

        Assert.assertTrue(
            resumePath.toFile().exists(),
            "Sample resume PDF was not found: " + resumePath
        );

        WebElement fileInput = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("input[type='file']")
            )
        );

        fileInput.sendKeys(resumePath.toString());

        // Step 3: Enter the job description
        WebElement jobDescription = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.tagName("textarea")
            )
        );

        jobDescription.sendKeys(
            "Software Engineer Intern. Required skills: " +
            "Java, Python, SQL, Data Structures, Algorithms, " +
            "React, JavaScript and problem solving."
        );

        // Step 4: Click Analyze
        By analyzeButton = By.xpath(
            "//button[normalize-space()='Analyze' " +
            "or .//*[normalize-space()='Analyze']]"
        );

        WebElement button = wait.until(
            ExpectedConditions.elementToBeClickable(analyzeButton)
        );

        button.click();

        System.out.println(
            "Resume uploaded. Waiting for AI analysis..."
        );

        // Step 5: Wait for the ATS Analysis heading
        By resultsHeading = By.xpath(
            "//h1[contains(.,'ATS Analysis')] | " +
            "//h2[contains(.,'ATS Analysis')] | " +
            "//h3[contains(.,'ATS Analysis')]"
        );

        WebElement heading = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                resultsHeading
            )
        );

        Assert.assertTrue(
            heading.isDisplayed(),
            "ATS Analysis results should be visible"
        );

        System.out.println(
            "PASS: ATS analysis results are displayed."
        );
        System.out.println(
            "Result heading: " + heading.getText()
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
