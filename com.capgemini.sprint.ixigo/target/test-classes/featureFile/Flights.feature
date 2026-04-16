Feature:Flight Booking Functionality
Scenario:As a user i want to Search and Book Flights so that i can travel easily
Background:
Given user launches the browser
And load the url "https://www.ixigo.com/"
And user navigates to the Flight Page

Scenario:Search for a one way Flight 
Given user clicks the oneWay Trip
And the user enter the Source  as a"Delhi" and Destination as a "Mumbai"
And the user select a correct Depature Date
And the user select the traveller details
When the user click on Search Flights
Then the user should see a list of the flights
