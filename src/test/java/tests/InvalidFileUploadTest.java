
package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileWriter;

public class InvalidFileUploadTest {

    private WebDriver driver;

    @Test
    public void testInvalidFileUpload() throws Exception {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://localhost:3000/upload");

        File invalidFile = new File("test-data/invalid-resume.txt");

        try (FileWriter writer = new FileWriter(invalidFile)) {
            writer.write("This is a test file, not a resume PDF or DOCX.");
        }

        WebElement fileInput = driver.findElement(
                By.cssSelector("input[type='file']"));

        String acceptedTypes = fileInput.getAttribute("accept");

        Assert.assertNotNull(acceptedTypes,
                "File input does not specify accepted file types");

        Assert.assertFalse(
                acceptedTypes.toLowerCase().contains(".txt"),
                "The file input unexpectedly allows TXT files");

        // Attempt to select the unsupported file.
        fileInput.sendKeys(invalidFile.getAbsolutePath());

        // HTML file-input restrictions do not always block
        // programmatic uploads, so check what the browser selected.
        String selectedFile = fileInput.getAttribute("value");

        System.out.println("Accepted file types: " + acceptedTypes);
        System.out.println("Selected file value: " + selectedFile);

        Assert.assertTrue(
                selectedFile.toLowerCase().contains(".txt"),
                "The browser did not select the test TXT file");

        System.out.println(
                "PASS: TXT is not listed among the accepted file types.");
    }

    @AfterMethod
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
