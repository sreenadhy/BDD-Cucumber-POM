package steps;

import hooks.Hooks;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.FlightSearchPage;
import pages.FlightResultsPage;
import pages.BookingPage;

public class FlightSteps {

    WebDriver driver = Hooks.driver;
    FlightSearchPage page = new FlightSearchPage(driver);
    FlightSearchPage searchPage = new FlightSearchPage(driver);
    FlightResultsPage resultsPage = new FlightResultsPage(driver);
    BookingPage bookingPage = new BookingPage(driver);

    @Given("user launches the phptravels website")
    public void launch() {
        page.openWebsite();
    }

    @When("user selects flight tab")
    public void select_tab() {
        page.clickFlightTab();
    }

    @When("user enters From city as {string}")
    public void from(String city) {
        page.enterFromCity(city);
    }

    @When("user enters To city as {string}")
    public void to(String city) {
        page.enterToCity(city);
    }

    @When("user clicks search flights")
    public void search() {
        page.clickSearch();
    }
    @Then("available flights should be displayed")
    public void available_flights_should_be_displayed() {

        int count = resultsPage.getFlightCount();

        System.out.println("Flights Available: " + count);

        if(count > 0){
            System.out.println("Flights displayed successfully");
        } else {
            System.out.println("No flights found");
        }
    }
    @When("user click on book now button")
    public void user_click_on_book_now_button() {

        resultsPage.clickBookNow();

        System.out.println("Book Now clicked");
    }
    @When("user enters guest passenger details")
    public void user_enters_guest_passenger_details() {
        bookingPage.enterPrimaryGuest();
    }
    @When("user enters guest2 passenger details")
    public void user_enters_guest2_passenger_details() {
        bookingPage.enterSecondGuest();
    }
    @When("user selects Credit Card payment method")
    public void user_selects_credit_card_payment_method() {
        bookingPage.selectPayment("credit");
    }
    @When("user selects Digital Wallet payment method")
    public void user_selects_digital_wallet_payment_method() {
        bookingPage.selectPayment("wallet");
    }
    @When("user accepts the Terms and Conditions")
    public void user_accepts_the_terms_and_conditions() {
        bookingPage.acceptTerms();
    }
    @When("user clicks Confirm Booking")
    public void user_clicks_confirm_booking() {
        bookingPage.confirmBooking();
    }
    @When("user selects departure date")
    public void user_selects_departure_date() {
        searchPage.selectDepartureDate();
    }

    @When("user selects clicks on flight class")
    public void user_clicks_flight_class() {
        searchPage.selectFlightClass();
    }

    @When("user select the Economy Premium from dropdown")
    public void user_select_economy_premium_from_dropdown() {
        searchPage.selectEconomyPremium();
    }

    @When("user clicks search passengers")
    public void user_clicks_search_passengers() {
        searchPage.openPassengers();
    }

    @When("user select the {int} adults {int} child from passenger dropdown")
    public void user_select_passengers(int adults, int children) {
        searchPage.selectPassengers(adults, children);
    }
}