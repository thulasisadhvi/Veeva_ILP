Feature: SauceDemo products
  Background:
    Given user login with username  and password
  Scenario: Verify products page display
    Then user should see products page
  Scenario: Verify Products page URL
    Then user should directed to inventory url
  Scenario: Verify Products heading
    Then user should see the heading "Products"
  Scenario: Verify product list
    Then user should see all the six products
  Scenario: Verify product names
    Then user should see all the six products names
  Scenario: Verify product prices
    Then user should see all the six products prices
  Scenario: Verify product images
    Then user should see all the six products images
  Scenario Outline: Verify link directs to respective products
    When user clicks on the "<product>" product
    Then user should see "<product>" product details
    Examples:
      | product                 |
      | Sauce Labs Backpack     |
      | Sauce Labs Bike Light   |
      | Sauce Labs Bolt T-Shirt |
      | Sauce Labs Fleece Jacket|
      | Sauce Labs Onesie       |
      | Test.allTheThings() T-Shirt (Red) |
  Scenario: Verify sorting A to Z
    When user clicks on the filter "Name (A to Z)"
    Then user should see products in "Name (A to Z)" order
  Scenario: Verify sorting Z to A
    When user clicks on the filter "Name (Z to A)"
    Then user should see products in "Name (Z to A)" order
  Scenario: Verify sorting price low to high
    When user clicks on the filter "Price (low to high)"
    Then user should see products in "Price (low to high)" order
  Scenario: Verify sorting price high to low
    When user clicks on the filter "Price (high to low)"
    Then user should see products in "Price (high to low)" order
