package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class FlightResultsPage {

    WebDriver driver;
    WebDriverWait wait;

    public FlightResultsPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ===== LOCATORS =====
    By flights = By.xpath("//div[@class='space-y-4 relative z-0']");
    By bookNow = By.xpath("(//button[.//span[normalize-space()='Book Now']])[1]");

    // ===== METHODS =====

    public int getFlightCount() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(flights));

        List<WebElement> list = driver.findElements(flights);

        return list.size();
    }

    public void clickBookNow() {

        wait.until(ExpectedConditions.elementToBeClickable(bookNow)).click();
    }
}