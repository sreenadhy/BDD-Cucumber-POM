package pages;

import org.openqa.selenium.*;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    By loginBtn = By.xpath("(//span[contains(text(),'Login')])[1]");
    By email = By.xpath("//input[@name='email']");
    By password = By.xpath("//input[@name='password']");
    By submit = By.xpath("//button[@type='submit']");

    // Actions
    public void clickLoginButton() {
        click(loginBtn);
    }

    public void enterEmail(String user) {
        sendKeys(email, user);
    }

    public void enterPassword(String pass) {
        sendKeys(password, pass);
    }

    public void clickSubmit() {
        click(submit);
    }
}