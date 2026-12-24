@queues @users
Feature: GeoCall Dev POC Queues and Users Pages

  Background:
    Given the user is logged into the GeoCall POC application

  @regression @fullregression
  Scenario: Opening a queue from Queues page filters Tickets view
    When the user navigates to "Queues" from the sidebar
    Then the Queues page should display at least 5 queue cards
    When the user opens tickets for queue "Emergency Response"
    Then the Tickets page should be displayed
    And the queue filter should be set to "Emergency Response"
    And the tickets table should show at least 1 row

  @regression @fullregression
  Scenario: Users directory supports role filter and search
    When the user navigates to "Users" from the sidebar
    Then the Users page should be displayed
    When the user filters users by role "Dispatcher"
    And the user searches users for "Marcus"
    Then the users table should contain "Marcus Chen"
