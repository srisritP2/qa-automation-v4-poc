package com.qa.pages;

import com.qa.base.TestBase;
import com.qa.locators.UsersLocators;

public class UsersPage extends TestBase {

    public boolean isUsersPageDisplayed() {
        return isDisplayed(UsersLocators.USERS_PAGE, 15);
    }

    public void search(String query) {
        enterText(UsersLocators.SEARCH_INPUT, query);
    }

    public void filterByRole(String role) {
        selectByValue(UsersLocators.ROLE_FILTER, role);
    }

    public void clearFilters() {
        safeClick(UsersLocators.CLEAR_FILTERS_BUTTON);
    }

    public int getRowCount() {
        waitForVisible(UsersLocators.USERS_TABLE);
        return driver.findElements(UsersLocators.TABLE_ROWS).size();
    }

    public String getTableText() {
        return waitForVisible(UsersLocators.USERS_TABLE).getText();
    }
}
