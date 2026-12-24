package com.qa.locators;

import org.openqa.selenium.By;

public final class DashboardLocators {
    private DashboardLocators() {
    }

    public static final By DASHBOARD_PAGE = By.cssSelector("[data-testid='dashboard-page']");
    public static final By PAGE_TITLE = By.id("page-title");
    public static final By CURRENT_USER_BADGE = By.id("current-user-badge");
    public static final By BUILD_BADGE = By.cssSelector("[data-testid='build-badge']");

    public static final By NAV_DASHBOARD = By.id("nav-dashboard");
    public static final By NAV_TICKETS = By.id("nav-tickets");
    public static final By NAV_QUEUES = By.id("nav-queues");
    public static final By NAV_USERS = By.id("nav-users");
    public static final By NAV_NEW_TICKET = By.id("nav-new-ticket");
    public static final By LOGOUT_BUTTON = By.id("logout-btn");
    public static final By RESET_DEMO_BUTTON = By.id("reset-demo-btn");

    public static final By KPI_TOTAL = By.id("kpi-total");
    public static final By KPI_OPEN = By.id("kpi-open");
    public static final By KPI_IN_PROGRESS = By.id("kpi-in-progress");
    public static final By KPI_RESOLVED = By.id("kpi-resolved");
    public static final By RECENT_TICKETS_TABLE = By.id("recent-tickets-table");
}
