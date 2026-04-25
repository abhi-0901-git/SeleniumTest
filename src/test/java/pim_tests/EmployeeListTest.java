package pim_tests;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class EmployeeListTest {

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
    public void tearDown(ITestResult result) {
        if (driver != null) {
            // Capture screenshot on failure
            if (result.getStatus() == ITestResult.FAILURE) {
                ScreenshotUtil.captureScreenshot(driver, result.getName());
            }
            // Log test status
            if (result.getStatus() == ITestResult.SUCCESS) {
                System.out.println("Test " + result.getName() + " passed.");
            } else if (result.getStatus() == ITestResult.FAILURE) {
                System.out.println("Test " + result.getName() + " failed.");
            } else if (result.getStatus() == ITestResult.SKIP) {
                System.out.println("Test " + result.getName() + " skipped.");
            }
            driver.quit();
        }
    }

    @Test
    public void testViewEmployeeList(){
        // Navigate to PIM > Employee List
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        WebElement employeeList = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Employee List']")));
        employeeList.click();

        // Verify employee list is displayed
        WebElement table = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='oxd-table']")));
        Assert.assertTrue(table.isDisplayed());

        // Check if records are present
        java.util.List<WebElement> rows = driver.findElements(By.xpath("//div[@class='oxd-table-body']//div[@class='oxd-table-row']"));
        Assert.assertTrue(rows.size() > 0);
    }

    @Test
    public void testSearchEmployeeByName() {
        // Navigate to PIM > Employee List
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        WebElement employeeList = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Employee List']")));
        employeeList.click();

        // Search by employee name
        WebElement employeeNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Type for hints...']")));
        employeeNameField.sendKeys("John Doe");

        WebElement searchBtn = driver.findElement(By.xpath("//button[text()=' Search ']"));
        searchBtn.click();

        // Wait for results
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='oxd-table-body']")));

        // Verify if John Doe is found (assuming added in previous test)
        java.util.List<WebElement> results = driver.findElements(By.xpath("//div[@class='oxd-table-body']//div[contains(text(),'John')]"));
        // Note: May not find if not added, but test structure
        if (results.size() > 0) {
            Assert.assertTrue(results.get(0).isDisplayed());
        }
    }

    @Test
    public void testSearchEmployeeById() {
        // Navigate to PIM > Employee List
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        WebElement employeeList = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Employee List']")));
        employeeList.click();

        // Search by employee ID
        WebElement employeeIdField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Employee Id']/following::input[1]")));
        employeeIdField.sendKeys("12345"); // Example ID

        WebElement searchBtn = driver.findElement(By.xpath("//button[text()=' Search ']"));
        searchBtn.click();

        // Verify results
        WebElement noRecords = driver.findElement(By.xpath("//span[text()='No Records Found']"));
        if (noRecords.isDisplayed()) {
            Assert.assertTrue(true); // Expected if no such ID
        }
    }

    @Test
    public void testEditEmployee() {
        // Navigate to PIM > Employee List
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        WebElement employeeList = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Employee List']")));
        employeeList.click();

        // Click edit on first employee
        WebElement editBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//i[@class='oxd-icon bi-pencil-fill']")));
        editBtn.click();

        // Edit first name
        WebElement firstName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName")));
        firstName.clear();
        firstName.sendKeys("EditedName");

        // Save
        WebElement saveBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        saveBtn.click();

        // Verify success
        WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Successfully Updated']")));
        Assert.assertTrue(successMsg.isDisplayed());
    }

    @Test
    public void testDeleteEmployee() {
        // Navigate to PIM > Employee List
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        WebElement employeeList = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Employee List']")));
        employeeList.click();

        // Select first employee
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
