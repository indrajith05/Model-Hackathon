import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pages.AdminPage;
import pages.EmployeePage;
import pages.LoginPage;
import pages.MyInfoPage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class BaseTest {
    WebDriver driver;
    WebDriverWait wait;
    String url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

    @BeforeEach
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get(url);
    }

    @Test
    public void testAuthModule() {
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "admin123");
        wait.until(ExpectedConditions.urlContains("dashboard"));
        assertTrue(driver.getCurrentUrl().contains("dashboard"));
        login.clickProfile();
        login.clickLogout();
        wait.until(ExpectedConditions.urlContains("login"));
        assertTrue(driver.getCurrentUrl().contains("login"));
    }

    @Test
    public void testEmployeeManagementModule() {
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "admin123");
        wait.until(ExpectedConditions.urlContains("dashboard"));
        EmployeePage employee = new EmployeePage(driver);
        employee.openPIM();
        employee.addEmployee("Indrajith", "K");
        wait.until(ExpectedConditions.urlContains("viewPersonalDetails"));
        assertTrue(driver.getCurrentUrl().contains("viewPersonalDetails"));
        employee.openPIM();
        employee.searchEmployee("Linda");
        wait.until(ExpectedConditions.urlContains("viewEmployeeList"));
        assertTrue(driver.getCurrentUrl().contains("viewEmployeeList"));
        employee.editEmployee();
        wait.until(ExpectedConditions.urlContains("viewPersonalDetails"));
        assertTrue(driver.getCurrentUrl().contains("viewPersonalDetails"));
    }

    @Test
    public void testAdminModule() {
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "admin123");
        wait.until(ExpectedConditions.urlContains("dashboard"));
        AdminPage admin = new AdminPage(driver);
        admin.openAdmin();
        admin.clickAddUser();
        wait.until(ExpectedConditions.urlContains("saveSystemUser"));
        assertTrue(driver.getCurrentUrl().contains("saveSystemUser"));
    }

    @Test
    public void testMyInfoModule() {
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "admin123");
        wait.until(ExpectedConditions.urlContains("dashboard"));
        MyInfoPage info = new MyInfoPage(driver);
        info.openMyInfo();
        info.updateInfo();
        wait.until(ExpectedConditions.urlContains("viewPersonalDetails"));
        assertTrue(driver.getCurrentUrl().contains("viewPersonalDetails"));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}