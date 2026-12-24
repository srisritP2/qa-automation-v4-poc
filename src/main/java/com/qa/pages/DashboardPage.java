package com.qa.pages;

import com.qa.base.TestBase;
import com.qa.locators.DashboardLocators;

public class DashboardPage extends TestBase {

    public boolean isDashboardDisplayed() {
        return isDisplayed(DashboardLocators.DASHBOARD_PAGE, 15);
    }

    public String getPageTitle() {
        return getText(DashboardLocators.PAGE_TITLE);
    }

    public String getCurrentUserName() {
        return getText(DashboardLocators.CURRENT_USER_BADGE);
    }

    public int getKpiValue(String metric) {
        String raw;
        switch (metric.toLowerCase()) {
            case "total":
                raw = getText(DashboardLocators.KPI_TOTAL);
                break;
            case "open":
                raw = getText(DashboardLocators.KPI_OPEN);
                break;
            case "in progress":
                raw = getText(DashboardLocators.KPI_IN_PROGRESS);
                break;
            case "resolved":
                raw = getText(DashboardLocators.KPI_RESOLVED);
                break;
            default:
                throw new IllegalArgumentException("Unknown KPI metric: " + metric);
        }
        return Integer.parseInt(raw.trim());
    }

    public boolean isRecentTicketsTableDisplayed() {
        return isDisplayed(DashboardLocators.RECENT_TICKETS_TABLE, 10);
    }

    public void navigateTo(String section) {
        switch (section.toLowerCase()) {
            case "dashboard":
                safeClick(DashboardLocators.NAV_DASHBOARD);
                break;
            case "tickets":
                safeClick(DashboardLocators.NAV_TICKETS);
                break;
            case "queues":
                safeClick(DashboardLocators.NAV_QUEUES);
                break;
            case "users":
                safeClick(DashboardLocators.NAV_USERS);
                break;
            case "new ticket":
                safeClick(DashboardLocators.NAV_NEW_TICKET);
                break;
            default:
                throw new IllegalArgumentException("Unknown navigation section: " + section);
        }
    }

    public void logout() {
        safeClick(DashboardLocators.LOGOUT_BUTTON);
    }
}
