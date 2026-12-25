Feature: SauceDemo Login

  Background:
    Given user open login page of sauce demo

  @positive
  Scenario Outline: Successfully login with valid credentials
    When user enter username "<Username>"
    And user enter password "<Password>"
    And user click on the login button
    Then user should successfully login

    Examples:
      | Test ID | Username                | Password     |
      | TC01    | standard_user           | secret_sauce |
      | TC02    | problem_user            | secret_sauce |
      | TC03    | performance_glitch_user | secret_sauce |
      | TC04    | error_user              | secret_sauce |
      | TC05    | visual_user             | secret_sauce |

  @negative
  Scenario Outline: Login with invalid or missing credentials
    When user enter username "<Username>"
    And user enter password "<Password>"
    And user click on the login button
    Then user should see the error message "<ExpectedMessage>"

    Examples:
      | Test ID | Username        | Password       | ExpectedMessage                                             |
      | TC06    | invalid_user    | secret_sauce   | Username and password do not match any user in this service |
      | TC07    | standard_user   | wrong_password | Username and password do not match any user in this service |
      | TC08    | invalid_user    | wrong_password | Username and password do not match any user in this service |
      | TC09    | locked_out_user | secret_sauce   | Sorry, this user has been locked out.                       |
      | TC10    |                 | secret_sauce   | Username is required                                        |
      | TC11    | standard_user   |                | Password is required                                        |
      | TC12    |                 |                | Username is required                                        |
      | TC13    |                 |                | Username is required                                        |