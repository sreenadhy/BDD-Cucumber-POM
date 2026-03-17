package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class FlightSearchPage {

    WebDriver driver;
    WebDriverWait wait;

    public FlightSearchPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ===== LOCATORS =====

    By flightTab = By.xpath("//button[@role='tab' and .//span[contains(text(),'Flights')]]");
    By fromInput = By.xpath("//input[@placeholder='Departure City or Airport']");
    By toInput = By.xpath("//input[contains(@placeholder,'Arrival')]");

    By flightClass = By.xpath("(//div[@class='input cursor-pointer flex items-center justify-between'])[4]");
    By economyPremium = By.xpath("//span[normalize-space()='Economy Premium']");

    By passengers = By.xpath("(//div[@class='input cursor-pointer flex items-center justify-between'])[5]");
    By addAdult = By.xpath("(//div[text()='Adults']/ancestor::div//button[.//span[text()='add']])[6]");
    By addChild = By.xpath("(//div[text()='Children']/ancestor::div//button[.//span[text()='add']])[7]");

    By searchBtn = By.xpath("(//button[@class='btn w-full'])[2]");

    // ===== METHODS =====

    public void openWebsite() {
        driver.get("https://phptravels.net/");
        driver.manage().window().maximize();
    }

    public void clickFlightTab() {
        wait.until(ExpectedConditions.elementToBeClickable(flightTab)).click();
    }

    public void enterFromCity(String city) {
        WebElement from = wait.until(ExpectedConditions.elementToBeClickable(fromInput));
        from.clear();
        from.sendKeys(city);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[contains(text(),'All airports')]"))).click();
    }

    public void enterToCity(String city) {
        WebElement to = wait.until(ExpectedConditions.elementToBeClickable(toInput));
        to.clear();
        to.sendKeys(city);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[contains(text(),'All airports')]"))).click();
    }

    public void selectDepartureDate() {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,400)");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//div[contains(@class,'day') and normalize-space()='20'])[3]")
        )).click();
    }

    public void selectFlightClass() {
        wait.until(ExpectedConditions.elementToBeClickable(flightClass)).click();
    }

    public void selectEconomyPremium() {
        wait.until(ExpectedConditions.elementToBeClickable(economyPremium)).click();
    }

    public void openPassengers() {
        wait.until(ExpectedConditions.elementToBeClickable(passengers)).click();
    }

    public void selectPassengers(int adults, int children) {

        WebElement adultBtn = wait.until(ExpectedConditions.elementToBeClickable(addAdult));
        WebElement childBtn = wait.until(ExpectedConditions.elementToBeClickable(addChild));

        for(int i = 1; i < adults; i++) {
            adultBtn.click();
        }

        for(int i = 0; i < children; i++) {
            childBtn.click();
        }
    }

    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();
    }
}