package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.*;
import utils.DriverFactory;
import utils.ExtentManager;

public class FlightSteps {

    private FlightSearchPage searchPage;
    private FlightResultsPage resultsPage;
    private BookingPage bookingPage;

    // 🔥 DRIVER SAFE GETTERS

    private FlightSearchPage getSearchPage() {
        WebDriver driver = DriverFactory.getDriver();
        return new FlightSearchPage(driver);
    }

    private FlightResultsPage getResultsPage() {
        WebDriver driver = DriverFactory.getDriver();
        return new FlightResultsPage(driver);
    }

    private BookingPage getBookingPage() {
        WebDriver driver = DriverFactory.getDriver();
        return new BookingPage(driver);
    }

    @Given("user launches the phptravels website")
    public void launch() {
        searchPage = getSearchPage();
        searchPage.openWebsite();
    }

    @When("user selects flight tab")
    public void select_tab() {
        searchPage.clickFlightTab();
    }

    @When("user enters From city as {string}")
    public void from(String city) {
        searchPage.enterFromCity(city);
        ExtentManager.getTest().info("From: " + city);
    }

    @When("user enters To city as {string}")
    public void to(String city) {
        searchPage.enterToCity(city);
        ExtentManager.getTest().info("To: " + city);
    }

    @When("user selects departure date")
    public void date() {
        searchPage.selectDepartureDate();
    }

    @When("user selects clicks on flight class")
    public void flight_class() {
        searchPage.selectFlightClass();
    }

    @When("user select the Economy Premium from dropdown")
    public void economy() {
        searchPage.selectEconomyPremium();
    }

    @When("user clicks search passengers")
    public void passengers_open() {
        searchPage.openPassengers();
    }

    @When("user select the {int} adults {int} child from passenger dropdown")
    public void passengers(int adults, int children) {
        searchPage.selectPassengers(adults, children);
        ExtentManager.getTest().info("Adults: " + adults);
        ExtentManager.getTest().info("Children: " + children);
    }

    @When("user clicks search flights")
    public void search() {
        searchPage.clickSearch();
        resultsPage = getResultsPage(); // 🔥 after navigation
    }

    @Then("available flights should be displayed")
    public void results() {
        int count = resultsPage.getFlightCount();
        System.out.println("Flights Available: " + count);
    }

    @When("user click on book now button")
    public void book() {
        resultsPage.clickBookNow();
        bookingPage = getBookingPage(); // 🔥 after click
    }

    @When("user enters guest passenger details")
    public void guest1() {
        bookingPage.enterPrimaryGuest();
    }

    @When("user enters guest2 passenger details")
    public void guest2() {
        bookingPage.enterSecondGuest();
    }

    @When("user selects Credit Card payment method")
    public void payment_credit() {
        bookingPage.selectPayment("credit");
    }

    @When("user selects Digital Wallet payment method")
    public void payment_wallet() {
        bookingPage.selectPayment("wallet");
    }

    @When("user accepts the Terms and Conditions")
    public void terms() {
        bookingPage.acceptTerms();
    }

    @When("user clicks Confirm Booking")
    public void confirm() {
        bookingPage.confirmBooking();
    }
}