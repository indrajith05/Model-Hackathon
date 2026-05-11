package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AdminPage {
    WebDriver driver;
    WebDriverWait wait;

    public AdminPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    By adminMenu = By.xpath("//span[text()='Admin']");
    By addBtn = By.xpath("//button[contains(.,'Add')]");

    public void openAdmin() {
        wait.until(ExpectedConditions.elementToBeClickable(adminMenu));
        driver.findElement(adminMenu).click();
    }

    public void clickAddUser() {
        wait.until(ExpectedConditions.elementToBeClickable(addBtn));
        driver.findElement(addBtn).click();
    }
}