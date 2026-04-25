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

public class ReportsTest {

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
    public void testViewReports() {
        // Navigate to PIM > Reports
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        WebElement reports = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Reports']")));
        reports.click();

        // Verify reports page loaded
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Reports']")));
        Assert.assertTrue(header.isDisplayed());

        // Check if reports table is present
        WebElement table = driver.findElement(By.xpath("//div[@class='oxd-table']"));
        Assert.assertTrue(table.isDisplayed());
    }

    @Test
    public void testAddReport() {
        // Navigate to PIM > Reports
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        WebElement reports = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Reports']")));
        reports.click();

        // Click Add
        WebElement addBtn = driver.findElement(By.xpath("//button[text()=' Add ']"));
        addBtn.click();

        // Fill report details
        WebElement reportName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Report Name']/following::input[1]")));
        reportName.sendKeys("Employee Salary Report");

        // Select criteria
        WebElement selectionCriteria = driver.findElement(By.xpath("//label[text()='Selection Criteria']/following::div[1]"));
        selectionCriteria.click();

        WebElement jobTitleOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Job Title']")));
        jobTitleOption.click();

        // Add display fields
        WebElement displayFields = driver.findElement(By.xpath("//label[text()='Display Fields']/following::div[1]"));
        displayFields.click();

        WebElement firstNameField = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='First Name']")));
        firstNameField.click();

        // Save
        WebElement saveBtn = driver.findElement(By.xpath("//button[text()=' Save ']"));
        saveBtn.click();

        // Verify success
        WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Successfully Saved']")));
        Assert.assertTrue(successMsg.isDisplayed());
    }

    @Test
    public void testRunReport() {
        // Navigate to PIM > Reports
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        WebElement reports = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Reports']")));
        reports.click();

        // Select a report (assuming one exists)
        WebElement reportRow = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='oxd-table-body']//div[@class='oxd-table-row'][1]")));
        reportRow.click();

        // Click Run
        WebElement runBtn = driver.findElement(By.xpath("//button[text()=' Run ']"));
        runBtn.click();

        // Verify report results page
        WebElement resultsHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Report']")));
        Assert.assertTrue(resultsHeader.isDisplayed());
    }

    @Test
    public void testEditReport() {
        // Navigate to PIM > Reports
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        WebElement reports = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Reports']")));
        reports.click();

        // Click edit on first report
        WebElement editBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//i[@class='oxd-icon bi-pencil-fill']")));
        editBtn.click();

        // Edit name
        WebElement reportName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Report Name']/following::input[1]")));
        reportName.clear();
        reportName.sendKeys("Edited Report");

        // Save
        WebElement saveBtn = driver.findElement(By.xpath("//button[text()=' Save ']"));
        saveBtn.click();

        // Verify success
        WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Successfully Updated']")));
        Assert.assertTrue(successMsg.isDisplayed());
    }

    @Test
    public void testDeleteReport() {
        // Navigate to PIM > Reports
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        WebElement reports = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Reports']")));
        reports.click();

        // Select first report
        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='oxd-table-body']//input[@type='checkbox']")));
        checkbox.click();

        // Click delete
        WebElement deleteBtn = driver.findElement(By.xpath("//button[text()=' Delete Selected ']"));
        deleteBtn.click();

        // Confirm delete
        WebElement confirmDelete = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()=' Yes, Delete ']")));
        confirmDelete.click();

        // Verify success
        WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Successfully Deleted']")));
        Assert.assertTrue(successMsg.isDisplayed());
    }
}
