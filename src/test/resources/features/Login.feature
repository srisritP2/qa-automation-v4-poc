@login
Feature: GeoCall Dev POC Login

  @rapid-smoke @buildtest @regression @fullregression
  Scenario: Valid admin user can sign in to Dashboard
    Given the user is on the GeoCall POC login page
    When the user logs in with email "admin@geocall.poc" and password "GeoCall@123"
    Then the user should see the Dashboard page
    And the current user badge should contain "Elena Vance"

  @buildtest @regression @fullregression
  Scenario: Invalid password displays an error message
    Given the user is on the GeoCall POC login page
    When the user logs in with email "admin@geocall.poc" and password "WrongPassword!"
    Then a login error banner should be displayed
