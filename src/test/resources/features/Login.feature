@Regression
Feature: Login page automation of Amazon
  Scenario Outline: Valid login using correct credentials
    Given user is on login page
    When user enters valid username "<username>"
    Then user enters valid password "<password>"

    Examples:
      | username | password |
      | anshika12@gmail.com | Anshika@123 |


