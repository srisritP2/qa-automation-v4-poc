package com.qa.pages;

import com.qa.base.TestBase;
import com.qa.locators.LoginLocators;

public class LoginPage extends TestBase {

    public boolean isLoginPageDisplayed() {
        return isDisplayed(LoginLocators.LOGIN_PAGE, 15);
    }

    public void login(String email, String password) {
        enterText(LoginLocators.EMAIL_INPUT, email);
        enterText(LoginLocators.PASSWORD_INPUT, password);
        safeClick(LoginLocators.SUBMIT_BUTTON);
    }

    public void loginAsDefaultAdmin() {
        loadPropertiesIfNeeded();
        String email = System.getProperty("username", prop.getProperty("username", "admin@geocall.poc"));
        String password = System.getProperty("password", prop.getProperty("password", "GeoCall@123"));
        login(email, password);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(LoginLocators.ERROR_BANNER, 10);
    }

    public String getErrorMessage() {
        return getText(LoginLocators.ERROR_BANNER);
    }
}
