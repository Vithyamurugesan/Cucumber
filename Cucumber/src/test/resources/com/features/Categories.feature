Feature: User can view products by categories

Background:
    Given user is logged into Demoblaze

@CategoryLaptops
Scenario: View laptops category
   When the user selects laptop category for cart
    Then the user should see list of laptop products

@CategoryPhones
Scenario: View phones category
    When the user click the Phones in the home page
    Then the user should see list of phone products

@CategoryMonitors
Scenario: View monitors category
    When the user click the Monitors in the home page
    Then the user should see list of monitor products