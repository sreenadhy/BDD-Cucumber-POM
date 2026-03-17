package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Locators
    By loginBtn = By.xpath("//a[contains(text(),'Login')]");
    By email = By.xpath("//input[@name='email']");
    By password = By.xpath("//input[@name='password']");
    By submit = By.xpath("//button[contains(text(),'Login')]");

    // Actions
    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }

    public void enterEmail(String user) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(user);
    }

    public void enterPassword(String pass) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(pass);
    }

    public void clickSubmit() {
        wait.until(ExpectedConditions.elementToBeClickable(submit)).click();
    }
}