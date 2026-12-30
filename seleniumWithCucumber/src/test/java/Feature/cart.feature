Feature: SauceDemo Cart Check

  Background:
    Given user login with username "standard_user" and password "secret_sauce"

  Scenario: Verify cart icon is displayed on the Products page
    Then user should see the cart icon

  Scenario: Verify cart icon displays the added item count
    When user adds the product "Sauce Labs Backpack" to the cart
    Then cart badge should display "1"

  Scenario: Verify cart page navigation
    When user navigates to the cart page
    Then user should be directed to the cart page

  @cart
  Scenario: Verify cart page heading
    When user navigates to the cart page
    Then user should see the heading "Your Cart"

  Scenario: Verify cart page displays Cart Contents section
    When user adds the product "Sauce Labs Backpack" to the cart
    And user navigates to the cart page
    Then user should see the cart contents

  Scenario: Verify cart page displays product name
    When user adds the product "Sauce Labs Backpack" to the cart
    And user navigates to the cart page
    Then user should see the product name "Sauce Labs Backpack"

  Scenario: Verify product description in cart
    When user adds the product "Sauce Labs Backpack" to the cart
    And user navigates to the cart page
    Then user should see the correct product description for "Sauce Labs Backpack"

  Scenario: Verify product price in cart
    When user adds the product "Sauce Labs Backpack" to the cart
    And user navigates to the cart page
    Then user should see the correct product price for "Sauce Labs Backpack"

  Scenario: Verify product quantity in cart
    When user adds the product "Sauce Labs Backpack" to the cart
    And user navigates to the cart page
    Then user should see the correct product quantity "1"

  Scenario: Verify multiple products displayed in the cart
    When user adds the following products to the cart
      | Sauce Labs Backpack     |
      | Sauce Labs Bike Light   |
      | Sauce Labs Bolt T-Shirt |
    And user navigates to the cart page
    Then cart badge should display "3"
    And the cart should contain "3" items

  Scenario: Verify Remove button is displayed
    When user adds the product "Sauce Labs Backpack" to the cart
    And user navigates to the cart page
    Then user should see the remove icon of "Sauce Labs Backpack"

  Scenario: Verify removing a product from cart
    When user adds the product "Sauce Labs Backpack" to the cart
    And user navigates to the cart page
    And user removes the product "Sauce Labs Backpack"
    Then product "Sauce Labs Backpack" should not be displayed in the cart

  Scenario: Verify cart badge updates after removing a product
    When user adds the following products to the cart
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
    And user navigates to the cart page
    And user removes the product "Sauce Labs Backpack"
    Then cart badge should display "1"

  Scenario: Verify cart page after removing all products
    When user adds the product "Sauce Labs Backpack" to the cart
    And user navigates to the cart page
    And user removes the product "Sauce Labs Backpack"
    Then cart should be empty

  Scenario: Verify continue shopping button
    When user navigates to the cart page
    And user clicks on the continue shopping button
    Then user should see the products page

  Scenario: Verify cart contents persist after navigating between pages
    When user adds the product "Sauce Labs Backpack" to the cart
    And user navigates to the cart page
    And user clicks on the continue shopping button
    And user navigates to the cart page
    Then user should see the product name "Sauce Labs Backpack"

  Scenario: Verify adding a product again after removing it
    When user adds the product "Sauce Labs Backpack" to the cart
    And user navigates to the cart page
    And user removes the product "Sauce Labs Backpack"
    And user clicks on the continue shopping button
    And user adds the product "Sauce Labs Backpack" to the cart
    Then cart badge should display "1"

  Scenario: Verify details of multiple products in cart
    When user adds the following products to the cart
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
    And user navigates to the cart page
    Then each product should display its correct name, description and price
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |

  Scenario: Verify Checkout button navigation
    When user adds the product "Sauce Labs Backpack" to the cart
    And user navigates to the cart page
    And user clicks on Checkout
    Then user should see the heading "Checkout: Your Information"
