package com.qa.locators;

import org.openqa.selenium.By;

public final class TicketsLocators {
    private TicketsLocators() {
    }

    public static final By TICKETS_PAGE = By.cssSelector("[data-testid='tickets-page']");
    public static final By SEARCH_INPUT = By.id("ticket-search");
    public static final By STATUS_FILTER = By.id("ticket-status-filter");
    public static final By PRIORITY_FILTER = By.id("ticket-priority-filter");
    public static final By QUEUE_FILTER = By.id("ticket-queue-filter");
    public static final By CLEAR_FILTERS_BUTTON = By.id("clear-filters-btn");
    public static final By RESULTS_COUNT = By.id("tickets-count");
    public static final By TICKETS_TABLE = By.id("tickets-table");
    public static final By TABLE_ROWS = By.cssSelector("#tickets-table tbody tr");
    public static final By EMPTY_STATE = By.id("tickets-empty-state");
    public static final By SUCCESS_BANNER = By.id("tickets-banner-success");
    public static final By NEW_TICKET_BUTTON = By.id("tickets-new-btn");

    public static final By DETAIL_MODAL = By.id("ticket-detail-modal");
    public static final By MODAL_STATUS_SELECT = By.id("modal-status-select");
    public static final By MODAL_SAVE_BUTTON = By.id("save-ticket-status-btn");
    public static final By MODAL_CLOSE_BUTTON = By.id("close-modal-btn");

    public static By ticketRow(String ticketId) {
        return By.cssSelector("[data-testid='ticket-row-" + ticketId + "']");
    }

    public static By viewTicketButton(String ticketId) {
        return By.cssSelector("[data-testid='view-ticket-" + ticketId + "']");
    }
}
