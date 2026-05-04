Feature: User can add the product to the cart

Background:
    Given user is logged into Demoblaze
    And the user click the Laptops in the home page
       
   
@AddtoCart
Scenario: Add the product to cart 
    When  user click "MacBook air" 
    And click add to cart 
    Then the user can see the message the product added and click ok and can see product that is added to cart by clicking the cart link 
    And check the MacBook air is added to cart 
      
    
   