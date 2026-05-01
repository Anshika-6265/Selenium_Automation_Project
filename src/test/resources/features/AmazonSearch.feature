@Regression
Feature: Amazon Product Search

  Scenario: Search products from Excel

    Given user is on Amazon homepage
    When user searches products from Excel
    Then search results should be validated