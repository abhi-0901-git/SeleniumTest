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
import Variables.config.properties;

public class AddEmployeeTest {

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
    public void testAddEmployeeWithAllFields() {
        // Navigate to PIM > Add Employee
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        WebElement addEmployee = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Add Employee']")));
        addEmployee.click();

        // Fill mandatory fields
        WebElement firstName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName")));
        firstName.sendKeys("Jane");

        WebElement lastName = driver.findElement(By.name("lastName"));
        lastName.sendKeys("Smith");

        // Employee ID is auto-generated, but can check
        WebElement employeeId = driver.findElement(By.xpath("//label[text()='Employee Id']/following::input[1]"));
        String id = employeeId.getAttribute("value");
        Assert.assertNotNull(id);

        // Save
        WebElement saveBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        saveBtn.click();

        // Verify success
        WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Successfully Saved']")));
        Assert.assertTrue(successMsg.isDisplayed());

        // Verify employee details page
        WebElement personalDetails = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Personal Details']")));
        Assert.assertTrue(personalDetails.isDisplayed());
    }

    @Test
    public void testAddEmployeeWithLoginDetails() {
        // Navigate to PIM > Add Employee
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        WebElement addEmployee = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Add Employee']")));
        addEmployee.click();

        // Fill basic info
        WebElement firstName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName")));
        firstName.sendKeys("Bob");

        WebElement lastName = driver.findElement(By.name("lastName"));
        lastName.sendKeys("Johnson");

        // Enable login details
        WebElement createLoginToggle = driver.findElement(By.xpath("//span[@class='oxd-switch-input oxd-switch-input--active --label-right']"));
        if (!createLoginToggle.isSelected()) {
            createLoginToggle.click();
        }

        // Fill login details
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Username']/following::input[1]")));
        usernameField.sendKeys("bobjohnson");

        WebElement passwordField = driver.findElement(By.xpath("//label[text()='Password']/following::input[1]"));
        passwordField.sendKeys("TempPass123");

        WebElement confirmPassword = driver.findElement(By.xpath("//label[text()='Confirm Password']/following::input[1]"));
        confirmPassword.sendKeys("TempPass123");

        // Save
        WebElement saveBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        saveBtn.click();

        // Verify success
        WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Successfully Saved']")));
        Assert.assertTrue(successMsg.isDisplayed());
    }

    @Test
    public void testAddEmployeeValidation() {
        // Navigate to PIM > Add Employee
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
        pimMenu.click();

        WebElement addEmployee = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Add Employee']")));
        addEmployee.click();

        // Try to save without required fields
        WebElement saveBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        saveBtn.click();

        // Check validation messages
        WebElement firstNameError = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Required']")));
        Assert.assertTrue(firstNameError.isDisplayed());
    }
}
