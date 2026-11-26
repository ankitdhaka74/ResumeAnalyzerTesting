
package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

public class ResumeUploadTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    public void verifyResumeCanBeSelected() {
        driver.get("http://localhost:3000/upload");

        Path resumePath = Paths.get(
            "test-data", "sample-resume.pdf"
        ).toAbsolutePath();

        Assert.assertTrue(
            resumePath.toFile().exists(),
            "Test PDF must exist at: " + resumePath
        );

        WebElement fileInput = driver.findElement(
            By.cssSelector("input[type='file']")
        );

        fileInput.sendKeys(resumePath.toString());

        String selectedFile = fileInput.getAttribute("value");

        Assert.assertTrue(
            selectedFile != null && selectedFile.toLowerCase().contains("sample-resume.pdf"),
            "The PDF should be selected in the upload control"
        );

        System.out.println("Resume selected: " + resumePath);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
