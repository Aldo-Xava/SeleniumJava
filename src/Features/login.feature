Feature: User Login
  Scenario: Successful Login
    Given the user is on the nopCommerce login page
    When the user clicks on the login
    And the user clicks on the login button
    Then the user should be redirected to the My account page
    And the user chould see a welcome message