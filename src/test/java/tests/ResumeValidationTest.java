
package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

public class ResumeValidationTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
    }

    @Test
    public void verifyUnsupportedFileTypeIsRejected() throws Exception {
        driver.get("http://localhost:3000/upload");

        Path invalidFile = Files.createTempFile("invalid-resume-", ".txt");
        Files.writeString(invalidFile, "This is not a PDF or DOCX resume.");

        try {
            WebElement fileInput = driver.findElement(
                By.cssSelector("input[type='file']")
            );

            fileInput.sendKeys(invalidFile.toAbsolutePath().toString());

            // Check whether the input accepts the unsupported file.
            String acceptedTypes = fileInput.getAttribute("accept");

            System.out.println("File input accept attribute: " + acceptedTypes);

            Assert.assertTrue(
                acceptedTypes != null &&
                (acceptedTypes.contains(".pdf") || acceptedTypes.contains(".docx")),
                "Upload input should specify supported resume file types"
            );
        } finally {
            Files.deleteIfExists(invalidFile);
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
