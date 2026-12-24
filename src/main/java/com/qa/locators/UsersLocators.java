package com.qa.locators;

import org.openqa.selenium.By;

public final class UsersLocators {
    private UsersLocators() {
    }

    public static final By USERS_PAGE = By.cssSelector("[data-testid='users-page']");
    public static final By SEARCH_INPUT = By.id("user-search");
    public static final By ROLE_FILTER = By.id("user-role-filter");
    public static final By CLEAR_FILTERS_BUTTON = By.id("clear-user-filters-btn");
    public static final By USERS_COUNT = By.id("users-count");
    public static final By USERS_TABLE = By.id("users-table");
    public static final By TABLE_ROWS = By.cssSelector("#users-table tbody tr");
}
