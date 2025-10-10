# language: Gherkin
Feature: Test OrangeHRM Login

  Scenario: Valid login
    Given I am on the login page
    When I login with username "Admin" and password "admin123"
    Then I should see the dashboard