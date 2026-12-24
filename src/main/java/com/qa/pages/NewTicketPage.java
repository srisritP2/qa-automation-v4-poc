package com.qa.pages;

import com.qa.base.TestBase;
import com.qa.locators.NewTicketLocators;

public class NewTicketPage extends TestBase {

    public boolean isNewTicketPageDisplayed() {
        return isDisplayed(NewTicketLocators.NEW_TICKET_PAGE, 15);
    }

    public void fillForm(String title, String type, String priority, String queue, String assignee, String location, String description) {
        if (title != null) {
            enterText(NewTicketLocators.TITLE_INPUT, title);
        }
        if (type != null && !type.isEmpty()) {
            selectByValue(NewTicketLocators.TYPE_SELECT, type);
        }
        if (priority != null && !priority.isEmpty()) {
            selectByValue(NewTicketLocators.PRIORITY_SELECT, priority);
        }
        if (queue != null && !queue.isEmpty()) {
            selectByValue(NewTicketLocators.QUEUE_SELECT, queue);
        }
        if (assignee != null && !assignee.isEmpty()) {
            selectByValue(NewTicketLocators.ASSIGNEE_SELECT, assignee);
        }
        if (location != null) {
            enterText(NewTicketLocators.LOCATION_INPUT, location);
        }
        if (description != null) {
            enterText(NewTicketLocators.DESCRIPTION_TEXTAREA, description);
        }
    }

    public void submit() {
        safeClick(NewTicketLocators.SUBMIT_BUTTON);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(NewTicketLocators.ERROR_BANNER, 10);
    }

    public String getErrorMessage() {
        return getText(NewTicketLocators.ERROR_BANNER);
    }
}
