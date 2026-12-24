package com.qa.pages;

import com.qa.base.TestBase;
import com.qa.locators.TicketsLocators;

public class TicketsPage extends TestBase {

    public boolean isTicketsPageDisplayed() {
        return isDisplayed(TicketsLocators.TICKETS_PAGE, 15);
    }

    public void search(String query) {
        enterText(TicketsLocators.SEARCH_INPUT, query);
    }

    public void filterByStatus(String status) {
        selectByValue(TicketsLocators.STATUS_FILTER, status);
    }

    public void filterByPriority(String priority) {
        selectByValue(TicketsLocators.PRIORITY_FILTER, priority);
    }

    public void filterByQueue(String queue) {
        selectByValue(TicketsLocators.QUEUE_FILTER, queue);
    }

    public void clearFilters() {
        safeClick(TicketsLocators.CLEAR_FILTERS_BUTTON);
    }

    public int getRowCount() {
        if (!isDisplayed(TicketsLocators.TICKETS_TABLE, 5)) {
            return 0;
        }
        return driver.findElements(TicketsLocators.TABLE_ROWS).size();
    }

    public String getResultsCountBadge() {
        return getText(TicketsLocators.RESULTS_COUNT);
    }

    public boolean isTicketVisible(String ticketId) {
        return isDisplayed(TicketsLocators.ticketRow(ticketId), 10);
    }

    public boolean isEmptyStateDisplayed() {
        return isDisplayed(TicketsLocators.EMPTY_STATE, 10);
    }

    public boolean isSuccessBannerDisplayed() {
        return isDisplayed(TicketsLocators.SUCCESS_BANNER, 10);
    }

    public String getSuccessBannerText() {
        return getText(TicketsLocators.SUCCESS_BANNER);
    }

    public void openTicketDetails(String ticketId) {
        safeClick(TicketsLocators.viewTicketButton(ticketId));
        waitForVisible(TicketsLocators.DETAIL_MODAL);
    }

    public void updateTicketStatusInModal(String status) {
        selectByValue(TicketsLocators.MODAL_STATUS_SELECT, status);
        safeClick(TicketsLocators.MODAL_SAVE_BUTTON);
    }

    public void closeTicketModal() {
        safeClick(TicketsLocators.MODAL_CLOSE_BUTTON);
    }

    public void clickNewTicketButton() {
        safeClick(TicketsLocators.NEW_TICKET_BUTTON);
    }

    public String getSelectedQueueFilter() {
        return new org.openqa.selenium.support.ui.Select(waitForVisible(TicketsLocators.QUEUE_FILTER))
                .getFirstSelectedOption()
                .getAttribute("value");
    }
}
