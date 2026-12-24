@tickets
Feature: GeoCall Dev POC Tickets Search and Filtering

  Background:
    Given the user is logged into the GeoCall POC application
    And the user navigates to "Tickets" from the sidebar
    And the Tickets page should be displayed

  @rapid-smoke @buildtest @regression @fullregression
  Scenario: Search returns matching ticket by ID
    When the user searches tickets for "GC-4001"
    Then ticket "GC-4001" should be visible in the tickets table

  @buildtest @regression @fullregression
  Scenario: Status filter shows only matching tickets and empty state works
    When the user filters tickets by status "Open"
    Then the tickets table should show at least 1 row
    When the user clears ticket filters
    And the user searches tickets for "NONEXISTENT-99999"
    Then the tickets empty state should be displayed

  @rapid-smoke @quarantine
  Scenario: Quarantined sample scenario is always excluded by CI
    When the user searches tickets for "GC-DOES-NOT-EXIST"
    Then ticket "GC-DOES-NOT-EXIST" should be visible in the tickets table
