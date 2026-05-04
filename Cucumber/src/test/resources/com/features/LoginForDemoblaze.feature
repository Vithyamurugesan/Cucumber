Feature: Login to Demoblaze Application
 This feature verifies that a user can log in with valid credentials and invalid credentials.
Background:
    Given User is on the Home page of Demoblaze
    And user clicks the login link

@ValidInput 
Scenario: Login with valid details
    When user enters username as "vithyamurugesan"
    And user enters password as "1234"
    And user click login button
    Then user should be logged in successfully and user can see the welcome username 

 @InvalidInput
 Scenario: Login with invalid details
       When user enters invalid username as "vith"
       And user enters invalid password as "12"
       And user click login button
       Then the user should see an alert "User does not exist"
       
    