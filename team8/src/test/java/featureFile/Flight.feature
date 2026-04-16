Feature: Flight Search Functionality

  Scenario: Verify user can search for One-Way flights
    Given user is on the flight booking page
    When user selects "One-Way" trip type
    And user enters source as "Chennai"
    And user enters destination as "Delhi"
    And user selects travel date "20 Apr 2026"
    And user clicks on search button
    Then user should see available One-Way flights