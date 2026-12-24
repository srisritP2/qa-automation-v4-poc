package com.qa.locators;

import org.openqa.selenium.By;

public final class LoginLocators {
    private LoginLocators() {
    }

    public static final By LOGIN_PAGE = By.cssSelector("[data-testid='login-page']");
    public static final By EMAIL_INPUT = By.id("login-email");
    public static final By PASSWORD_INPUT = By.id("login-password");
    public static final By SUBMIT_BUTTON = By.id("login-submit");
    public static final By ERROR_BANNER = By.id("login-error");
}
