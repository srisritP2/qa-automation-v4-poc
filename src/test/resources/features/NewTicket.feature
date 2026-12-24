@new-ticket
Feature: GeoCall Dev POC New Ticket Submission

  Background:
    Given the user is logged into the GeoCall POC application
    And the user navigates to "New Ticket" from the sidebar
    And the New Ticket page should be displayed

  @buildtest @regression @fullregression
  Scenario: Creating a valid ticket persists and appears in Tickets table
    When the user submits a new ticket titled "POC Smoke Fiber Locate" at "100 Congress Ave, Austin, TX" in queue "Dispatch Desk"
    Then the Tickets page should be displayed
    And the ticket creation success banner should be displayed
    And the newly created ticket should be searchable on the Tickets page

  @regression @fullregression
  Scenario: Submitting empty New Ticket form shows validation error
    When the user submits the new ticket form without required fields
    Then a new ticket validation error should be displayed
