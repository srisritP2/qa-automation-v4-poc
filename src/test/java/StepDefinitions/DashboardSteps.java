package StepDefinitions;

import com.qa.pages.DashboardPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class DashboardSteps {
    private final DashboardPage dashboardPage = new DashboardPage();

    @Then("the dashboard KPI cards should show positive ticket totals")
    public void kpiCardsShowPositiveTotals() {
        int total = dashboardPage.getKpiValue("total");
        int open = dashboardPage.getKpiValue("open");
        int inProgress = dashboardPage.getKpiValue("in progress");
        int resolved = dashboardPage.getKpiValue("resolved");

        Assert.assertTrue(total > 0, "Total tickets KPI should be > 0, found: " + total);
        Assert.assertEquals(open + inProgress + resolved, total, "KPI counts should sum to total tickets");
        Assert.assertTrue(dashboardPage.isRecentTicketsTableDisplayed(), "Recent tickets table should be visible");
    }

    @When("the user navigates to {string} from the sidebar")
    public void userNavigatesFromSidebar(String section) {
        dashboardPage.navigateTo(section);
    }

    @Then("the page header should be {string}")
    public void pageHeaderShouldBe(String expectedTitle) {
        Assert.assertEquals(dashboardPage.getPageTitle(), expectedTitle, "Unexpected page header");
    }
}
