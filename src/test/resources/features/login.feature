Feature: Login functionality

  Scenario: User login with valid credentials
    Given user launches the phptravels website
    When user clicks login button
    And user enters username "user@phptravels.com"
    And user enters password "demouser"
    And user clicks login
    Then user should be logged in successfully


  Scenario: Search flights
    Given  user launches the phptravels website
    When user selects flight tab
    And user enters From city as "Dubai"
    And user enters To city as "London"
    And user selects departure date
    And user clicks search flights
    Then available flights should be displayed




