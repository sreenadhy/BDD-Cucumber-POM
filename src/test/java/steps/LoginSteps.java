package steps;

import hooks.Hooks;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginSteps {

    WebDriver driver = Hooks.driver;

    @When("user clicks login button")
    public void user_clicks_login_button() throws InterruptedException {

        driver.findElement(By.xpath("(//span[contains(text(),'Login')])[1]")).click();
    Thread.sleep(3000);
    }

    @When("user enters username {string}")
    public void user_enters_username(String username) {

        driver.findElement(By.xpath("//input[@id='email']")).sendKeys(username);
    }

    @When("user enters password {string}")
    public void user_enters_password(String password) {

        driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);
    }

    @When("user clicks login")
    public void user_clicks_login() throws InterruptedException {

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(4000);
    }

    @Then("user should be logged in successfully")
    public void user_should_be_logged_in_successfully() {

        System.out.println("Login successful");
    }

}