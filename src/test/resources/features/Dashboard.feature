@dashboard
Feature: GeoCall Dev POC Dashboard & Navigation

  Background:
    Given the user is logged into the GeoCall POC application

  @rapid-smoke @buildtest @regression @fullregression
  Scenario: Dashboard KPI cards match total ticket count and sidebar navigates cleanly
    Then the dashboard KPI cards should show positive ticket totals
    When the user navigates to "Tickets" from the sidebar
    Then the page header should be "Tickets"
    When the user navigates to "Queues" from the sidebar
    Then the page header should be "Queues"
    When the user navigates to "Users" from the sidebar
    Then the page header should be "Users"
    When the user navigates to "New Ticket" from the sidebar
    Then the page header should be "New Ticket"
