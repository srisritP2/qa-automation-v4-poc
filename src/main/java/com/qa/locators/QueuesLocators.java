package com.qa.locators;

import org.openqa.selenium.By;

public final class QueuesLocators {
    private QueuesLocators() {
    }

    public static final By QUEUES_PAGE = By.cssSelector("[data-testid='queues-page']");
    public static final By QUEUE_CARDS = By.cssSelector("[data-testid^='queue-card-']");

    public static By openQueueButton(String queueName) {
        return By.cssSelector("button[data-open-queue='" + queueName + "']");
    }
}
