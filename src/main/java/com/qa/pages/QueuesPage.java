package com.qa.pages;

import com.qa.base.TestBase;
import com.qa.locators.QueuesLocators;

public class QueuesPage extends TestBase {

    public boolean isQueuesPageDisplayed() {
        return isDisplayed(QueuesLocators.QUEUES_PAGE, 15);
    }

    public int getQueueCardCount() {
        waitForVisible(QueuesLocators.QUEUES_PAGE);
        return driver.findElements(QueuesLocators.QUEUE_CARDS).size();
    }

    public void openQueueTickets(String queueName) {
        safeClick(QueuesLocators.openQueueButton(queueName));
    }
}
