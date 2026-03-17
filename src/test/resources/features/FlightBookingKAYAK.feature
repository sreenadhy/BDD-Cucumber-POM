Feature: Flight Booking

  Scenario: Search flights and book using Credit Card

    Given user launches the phptravels website
    When user selects flight tab
    And user enters From city as "Dubai"
    And user enters To city as "London"
    And user selects departure date
    And user selects clicks on flight class
    And user select the Economy Premium from dropdown
    When user clicks search passengers
    And user select the 1 adults 1 child from passenger dropdown
    And user clicks search flights
    Then available flights should be displayed
    When user click on book now button
    When user enters guest passenger details
    When user enters guest2 passenger details
    And user selects Credit Card payment method
    And user accepts the Terms and Conditions
    And user clicks Confirm Booking

  Scenario: Search flights and book using Digital Wallet
    Given  user launches the phptravels website
    When user selects flight tab
    And user enters From city as "Dubai"
    And user enters To city as "London"
    And user selects departure date
    And user clicks search flights
    When user click on book now button
    When user enters guest passenger details
    When user enters guest2 passenger details
    And  user selects Digital Wallet payment method
    And user accepts the Terms and Conditions
    And user clicks Confirm Booking
