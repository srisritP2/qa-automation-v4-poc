package com.qa.locators;

import org.openqa.selenium.By;

public final class NewTicketLocators {
    private NewTicketLocators() {
    }

    public static final By NEW_TICKET_PAGE = By.cssSelector("[data-testid='new-ticket-page']");
    public static final By TITLE_INPUT = By.id("new-ticket-title");
    public static final By TYPE_SELECT = By.id("new-ticket-type");
    public static final By PRIORITY_SELECT = By.id("new-ticket-priority");
    public static final By QUEUE_SELECT = By.id("new-ticket-queue");
    public static final By ASSIGNEE_SELECT = By.id("new-ticket-assignee");
    public static final By LOCATION_INPUT = By.id("new-ticket-location");
    public static final By DESCRIPTION_TEXTAREA = By.id("new-ticket-description");
    public static final By SUBMIT_BUTTON = By.id("new-ticket-submit");
    public static final By ERROR_BANNER = By.id("new-ticket-error");
}
