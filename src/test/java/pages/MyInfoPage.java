package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MyInfoPage {
    WebDriver driver;
    WebDriverWait wait;

    public MyInfoPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    By myInfo = By.xpath("//span[text()='My Info']");
    By firstName = By.name("firstName");
    By saveBtn = By.xpath("(//button[@type='submit'])[1]");
    By loader = By.className("oxd-form-loader");

    public void openMyInfo() {
        wait.until(ExpectedConditions.elementToBeClickable(myInfo));
        driver.findElement(myInfo).click();
    }

    public void updateInfo() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName));
        driver.findElement(firstName).clear();
        driver.findElement(firstName).sendKeys("Indrajith");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
        wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
        driver.findElement(saveBtn).click();
    }
}