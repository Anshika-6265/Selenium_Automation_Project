@Regression
Feature: New User Registration
  Scenario: Successful user registration
    Given user is on create Account Page
    When user enters new email
    And user clicks proceed to create new account
    Then user enters registrationDetails
      | Mobile Number | Name | Password |
      | 6265860088 | Anshika Singh | Anshika@123 |

    And click on verify mobile number

    Then user is on homePage
