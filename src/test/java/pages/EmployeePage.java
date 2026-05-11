package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EmployeePage {
    WebDriver driver;
    WebDriverWait wait;

    public EmployeePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    By pimMenu = By.xpath("//span[text()='PIM']");
    By addEmployeeBtn = By.xpath("//a[text()='Add Employee']");
    By firstName = By.name("firstName");
    By lastName = By.name("lastName");
    By saveBtn = By.xpath("//button[@type='submit']");
    By employeeList = By.xpath("//a[text()='Employee List']");
    By searchBox = By.xpath("(//input[@placeholder='Type for hints...'])[1]");
    By searchBtn = By.xpath("//button[@type='submit']");
    By loader = By.className("oxd-form-loader");

    public void openPIM() {
        wait.until(ExpectedConditions.elementToBeClickable(pimMenu));
        driver.findElement(pimMenu).click();
    }

    public void addEmployee(String fname, String lname) {
        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeBtn));
        driver.findElement(addEmployeeBtn).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName));
        driver.findElement(firstName).sendKeys(fname);
        driver.findElement(lastName).sendKeys(lname);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
        wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
        driver.findElement(saveBtn).click();
    }

    public void searchEmployee(String name) {
        wait.until(ExpectedConditions.elementToBeClickable(employeeList));
        driver.findElement(employeeList).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        driver.findElement(searchBox).sendKeys(name);
        wait.until(ExpectedConditions.elementToBeClickable(searchBtn));
        driver.findElement(searchBtn).click();
    }

    public void editEmployee() {
        By editBtn = By.xpath("(//i[contains(@class,'bi-pencil-fill')])[1]");
        wait.until(ExpectedConditions.elementToBeClickable(editBtn));
        driver.findElement(editBtn).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName));
        driver.findElement(firstName).clear();
        driver.findElement(firstName).sendKeys("Updated");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
        wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
        driver.findElement(saveBtn).click();
    }
}