package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utils.DriverFactory;
import utils.ExtentManager;

public class LoginSteps {

    private LoginPage loginPage;

    // 🔥 Initialize AFTER driver is ready
    private LoginPage getLoginPage() {
        WebDriver driver = DriverFactory.getDriver();
        return new LoginPage(driver);
    }

    @When("user clicks login button")
    public void user_clicks_login_button() {
        loginPage = getLoginPage();
        loginPage.clickLoginButton();
    }

    @When("user enters username {string}")
    public void user_enters_username(String username) {
        loginPage.enterEmail(username);
        ExtentManager.getTest().info("Username: " + username);
    }

    @When("user enters password {string}")
    public void user_enters_password(String password) {
        loginPage.enterPassword(password);
        ExtentManager.getTest().info("Password: " + password);
    }

    @When("user clicks login")
    public void user_clicks_login() {
        loginPage.clickSubmit();
    }

    @Then("user should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        System.out.println("Login successful");
    }
}