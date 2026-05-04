Feature: User can purchase product

Background:
    Given user is logged into Demoblaze
    And the user click the Laptops in the home page
    And user click "MacBook air"
    And click add to cart

@Purchase
Scenario: Successful product purchase
    When user clicks on cart
    And user clicks on place order
    And user enters purchase details
    And user clicks purchase button
    Then user should see purchase success message
    And user clicks ok on confirmation