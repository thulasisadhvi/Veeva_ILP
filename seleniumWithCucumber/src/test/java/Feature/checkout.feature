Feature: checkout page
  Background:
    Given user login with username "standard_user" and password "secret_sauce"
    When user adds the product "Sauce Labs Backpack" to the cart
    And user navigates to the cart page
    And user clicks on Checkout
  Scenario:Verify Checkout: Your Information page is displayed
    Then user should see the heading "Checkout: Your Information"

  Scenario:Verify Checkout page URL
    Then user should see page url

  Scenario:Verify page heading
    Then user should see the heading "Checkout: Your Information"

  Scenario:Verify First Name field is displayed
    Then user should see First Name field

  Scenario:Verify Last Name field is displayed
    Then user should see Last Name field

  Scenario:Verify Postal Code field is displayed
    Then user should see Postal code field

  Scenario:Verify Continue button is displayed
    Then user should be able to click Continue

  Scenario:Verify Cancel button is displayed
    Then user should be able to click Cancel

  Scenario:Verify checkout with valid information
    When user enters first name "Thulasi"
    And user enters last name "sadhvi"
    And user enters postal code "533462"
    And user clicks on continue
    Then user should see the heading "Checkout: Overview"

  Scenario:Verify checkout with empty First Name
    When user enters last name "sadhvi"
    And user enters postal code "533462"
    And user clicks on continue
    Then user should see the error "Error: First Name is required"

  Scenario:Verify checkout with empty Last Name
    When user enters first name "Thulasi"
    And user enters postal code "533462"
    And user clicks on continue
    Then user should see the error "Error: Last Name is required"

  Scenario:Verify checkout with empty Postal Code
    When user enters first name "Thulasi"
    And user enters last name "sadhvi"
    And user clicks on continue
    Then user should see the error "Error: Postal Code is required"

  Scenario:Verify checkout with all fields empty
    When user clicks on continue
    Then user should see the error "Error: First Name is required"

  Scenario:Verify checkout with whitespace-only information
    When user enters first name "      "
    And user enters last name "      "
    And user enters postal code "      "
    And user clicks on continue
    Then user should see the heading "Checkout: Overview"

  Scenario:Verify Cancel button navigates back to Cart page
    When user clicks on the cancel
    Then user should see the heading "Your Cart"
