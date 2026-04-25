package test_ORM;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class EmployeeManagementTest {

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
    public void testAddEmployee() {
        // Navigate to PIM
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        // Click Add Employee
        WebElement addEmployee = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Add Employee']")));
        addEmployee.click();

        // Fill employee details
        WebElement firstName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName")));
        firstName.sendKeys("John");

        WebElement lastName = driver.findElement(By.name("lastName"));
        lastName.sendKeys("Doe");

        // Save
        WebElement saveBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        saveBtn.click();

        // Verify employee added
        WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Successfully Saved']")));
        Assert.assertTrue(successMsg.isDisplayed());
    }

    @Test
    public void testSearchEmployee() {
        // Navigate to PIM
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        // Search for employee
        WebElement employeeName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Type for hints...']")));
        employeeName.sendKeys("John Doe");

        WebElement searchBtn = driver.findElement(By.xpath("//button[text()=' Search ']"));
        searchBtn.click();

        // Verify search results
        WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='oxd-table-body']//div[text()='John']")));
        Assert.assertTrue(result.isDisplayed());
    }
}
