Feature: OrangeHRM Login

  Scenario: Valid login
    Given I am on the login page
    When I login with username "Admin" and password "admin123"
    Then I should see the dashboard

  Scenario: Invalid login
    Given I am on the login page
    When I login with username "Admi" and password "admin123"
    Then I should see "Invalid credentials"

  Scenario: Forgot password
    Given I am on the login page
    When I reset password for "jainsid2121@gmail.com"
    Then I should see "Reset Password link sent successfully"
    