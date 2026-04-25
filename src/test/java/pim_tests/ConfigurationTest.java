package pim_tests;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ConfigurationTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();

        // Login
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        username.sendKeys("Admin");

        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
        password.sendKeys("admin123");

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // Wait for dashboard
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testOptionalFieldsConfiguration() {
        // Navigate to PIM > Configuration > Optional Fields
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        WebElement configuration = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Configuration']")));
        configuration.click();

        WebElement optionalFields = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Optional Fields']")));
        optionalFields.click();

        // Verify page loaded
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Optional Fields']")));
        Assert.assertTrue(header.isDisplayed());

        // Toggle some fields
        WebElement ssnField = driver.findElement(By.xpath("//label[text()='SSN Number']/preceding::input[1]"));
        if (!ssnField.isSelected()) {
            ssnField.click();
        }

        // Save
        WebElement saveBtn = driver.findElement(By.xpath("//button[text()=' Save ']"));
        saveBtn.click();

        // Verify success
        WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Successfully Saved']")));
        Assert.assertTrue(successMsg.isDisplayed());
    }

    @Test
    public void testCustomFieldsConfiguration() {
        // Navigate to PIM > Configuration > Custom Fields
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        WebElement configuration = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Configuration']")));
        configuration.click();

        WebElement customFields = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Custom Fields']")));
        customFields.click();

        // Verify page loaded
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Custom Fields']")));
        Assert.assertTrue(header.isDisplayed());

        // Check if add button is present
        WebElement addBtn = driver.findElement(By.xpath("//button[text()=' Add ']"));
        Assert.assertTrue(addBtn.isDisplayed());
    }

    @Test
    public void testDataImportConfiguration() {
        // Navigate to PIM > Configuration > Data Import
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        WebElement configuration = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Configuration']")));
        configuration.click();

        WebElement dataImport = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Data Import']")));
        dataImport.click();

        // Verify page loaded
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Data Import']")));
        Assert.assertTrue(header.isDisplayed());

        // Check download template
        WebElement downloadBtn = driver.findElement(By.xpath("//button[text()=' Download ']"));
        Assert.assertTrue(downloadBtn.isDisplayed());
    }

    @Test
    public void testReportingMethodsConfiguration() {
        // Navigate to PIM > Configuration > Reporting Methods
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        WebElement configuration = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Configuration']")));
        configuration.click();

        WebElement reportingMethods = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Reporting Methods']")));
        reportingMethods.click();

        // Verify page loaded
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Reporting Methods']")));
        Assert.assertTrue(header.isDisplayed());

        // Add a reporting method
        WebElement addBtn = driver.findElement(By.xpath("//button[text()=' Add ']"));
        addBtn.click();

        WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Name']/following::input[1]")));
        nameField.sendKeys("Direct");

        WebElement saveBtn = driver.findElement(By.xpath("//button[text()=' Save ']"));
        saveBtn.click();

        // Verify success
        WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Successfully Saved']")));
        Assert.assertTrue(successMsg.isDisplayed());
    }

    @Test
    public void testTerminationReasonsConfiguration() {
        // Navigate to PIM > Configuration > Termination Reasons
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        WebElement configuration = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Configuration']")));
        configuration.click();

        WebElement terminationReasons = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Termination Reasons']")));
        terminationReasons.click();

        // Verify page loaded
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Termination Reasons']")));
        Assert.assertTrue(header.isDisplayed());

        // Add a termination reason
        WebElement addBtn = driver.findElement(By.xpath("//button[text()=' Add ']"));
        addBtn.click();

        WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Name']/following::input[1]")));
        nameField.sendKeys("Resignation");

        WebElement saveBtn = driver.findElement(By.xpath("//button[text()=' Save ']"));
        saveBtn.click();

        // Verify success
        WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Successfully Saved']")));
        Assert.assertTrue(successMsg.isDisplayed());
    }
}
