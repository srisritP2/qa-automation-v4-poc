package StepDefinitions;

import com.qa.pages.DashboardPage;
import com.qa.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {
    private final LoginPage loginPage = new LoginPage();
    private final DashboardPage dashboardPage = new DashboardPage();

    @Given("the user is on the GeoCall POC login page")
    public void userIsOnLoginPage() {
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page should be displayed");
    }

    @Given("the user is logged into the GeoCall POC application")
    public void userIsLoggedIn() {
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page should be displayed before login");
        loginPage.loginAsDefaultAdmin();
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed after login");
    }

    @When("the user logs in with email {string} and password {string}")
    public void userLogsInWithCredentials(String email, String password) {
        loginPage.login(email, password);
    }

    @Then("the user should see the Dashboard page")
    public void userShouldSeeDashboard() {
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard page should be visible");
        Assert.assertEquals(dashboardPage.getPageTitle(), "Dashboard", "Page title should be Dashboard");
    }

    @Then("the current user badge should contain {string}")
    public void currentUserBadgeShouldContain(String expectedName) {
        Assert.assertTrue(
                dashboardPage.getCurrentUserName().contains(expectedName),
                "Expected user badge to contain '" + expectedName + "' but was '" + dashboardPage.getCurrentUserName() + "'"
        );
    }

    @Then("a login error banner should be displayed")
    public void loginErrorShouldBeDisplayed() {
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Login error banner should be visible");
        Assert.assertTrue(
                loginPage.getErrorMessage().toLowerCase().contains("invalid"),
                "Unexpected error message: " + loginPage.getErrorMessage()
        );
    }
}
