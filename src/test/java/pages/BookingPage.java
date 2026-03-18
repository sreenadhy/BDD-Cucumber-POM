package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class BookingPage {

    WebDriver driver;
    WebDriverWait wait;

    public BookingPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ===== LOCATORS =====

    // Guest 1
    By title1 = By.xpath("//select[@x-model='primary_guest.title']");
    By firstName1 = By.xpath("//input[@placeholder='Enter First Name']");
    By lastName1 = By.xpath("//input[@placeholder='Enter Last Name']");
    By email = By.xpath("(//input[@placeholder='Enter Email'])[2]");
    By phone = By.xpath("//input[@placeholder='Enter Phone Number']");
    By nationality1 = By.xpath("//select[@x-model='formData.passengers.adult_0.nationality']");
    By passport1 = By.xpath("//input[@x-model='formData.passengers.adult_0.passport']");

    // Guest 2
    By title2 = By.xpath("//select[@x-model='formData.passengers.adult_1.title']");
    By firstName2 = By.xpath("//input[@x-model='formData.passengers.adult_1.first_name']");
    By lastName2 = By.xpath("//input[@x-model='formData.passengers.adult_1.last_name']");
    By nationality2 = By.xpath("//select[@x-model='formData.passengers.adult_1.nationality']");
    By passport2 = By.xpath("//input[@x-model='formData.passengers.adult_1.passport']");

    // Payment
    By creditCard = By.xpath("//label[@for='payment_7']");
    By wallet = By.xpath("//label[@for='payment_3']");

    // Terms & Confirm
    By terms = By.xpath("//input[@id='terms_accepted']");
    By confirm = By.xpath("//button[@type='submit']//span[text()='Confirm Booking']");

    // ===== METHODS =====

    public void enterPrimaryGuest() {

        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(title1)))
                .selectByVisibleText("Mr");

        driver.findElement(firstName1).sendKeys("Sreenadh");
        driver.findElement(lastName1).sendKeys("Y");
        driver.findElement(email).sendKeys("sree@gmail.com");
        driver.findElement(phone).sendKeys("8098098099");

        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,600)");

        new Select(driver.findElement(nationality1)).selectByVisibleText("India");

        driver.findElement(passport1).sendKeys("A12345678");

        System.out.println("Guest 1 completed");
    }

    public void enterSecondGuest() {

        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(title2)))
                .selectByVisibleText("Miss");

        driver.findElement(firstName2).sendKeys("Revathi");
        driver.findElement(lastName2).sendKeys("N");

        new Select(driver.findElement(nationality2)).selectByVisibleText("India");

        driver.findElement(passport2).sendKeys("B987654321");

        System.out.println("Guest 2 completed");
    }

    public void selectPayment(String type) {

        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,1000)");

        if (type.equalsIgnoreCase("credit")) {
            wait.until(ExpectedConditions.elementToBeClickable(creditCard)).click();
        } else {
            wait.until(ExpectedConditions.elementToBeClickable(wallet)).click();
        }
    }

    public void acceptTerms() {

        WebElement checkbox = wait.until(ExpectedConditions.visibilityOfElementLocated(terms));

        if (!checkbox.isSelected()) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
        }
    }

    public void confirmBooking() {

        wait.until(ExpectedConditions.elementToBeClickable(confirm)).click();

        System.out.println("Booking Confirmed");
    }
}