package StepDefinitions;

import com.qa.context.TicketContext;
import com.qa.pages.TicketsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class TicketsSteps {
    private final TicketsPage ticketsPage = new TicketsPage();

    @Then("the Tickets page should be displayed")
    public void ticketsPageShouldBeDisplayed() {
        Assert.assertTrue(ticketsPage.isTicketsPageDisplayed(), "Tickets page should be visible");
    }

    @When("the user searches tickets for {string}")
    public void userSearchesTicketsFor(String query) {
        ticketsPage.search(query);
    }

    @When("the user filters tickets by status {string}")
    public void userFiltersTicketsByStatus(String status) {
        ticketsPage.filterByStatus(status);
    }

    @When("the user clears ticket filters")
    public void userClearsTicketFilters() {
        ticketsPage.clearFilters();
    }

    @Then("ticket {string} should be visible in the tickets table")
    public void ticketShouldBeVisible(String ticketId) {
        Assert.assertTrue(ticketsPage.isTicketVisible(ticketId), "Expected ticket row to be visible: " + ticketId);
    }

    @Then("the tickets empty state should be displayed")
    public void emptyStateShouldBeDisplayed() {
        Assert.assertTrue(ticketsPage.isEmptyStateDisplayed(), "Expected tickets empty state message");
    }

    @Then("the tickets table should show at least {int} row")
    public void ticketsTableShouldShowAtLeastRows(int minRows) {
        Assert.assertTrue(
                ticketsPage.getRowCount() >= minRows,
                "Expected at least " + minRows + " rows, found " + ticketsPage.getRowCount()
        );
    }

    @Then("the ticket creation success banner should be displayed")
    public void creationSuccessBannerDisplayed() {
        Assert.assertTrue(ticketsPage.isSuccessBannerDisplayed(), "Success banner should appear after creating ticket");
        String bannerText = ticketsPage.getSuccessBannerText();
        String expectedTitle = TicketContext.getLastTicketTitle();
        if (expectedTitle != null && !expectedTitle.isEmpty()) {
            Assert.assertTrue(bannerText.contains(expectedTitle), "Banner should contain created ticket title: " + bannerText);
        }
    }

    @Then("the queue filter should be set to {string}")
    public void queueFilterShouldBeSetTo(String expectedQueue) {
        Assert.assertEquals(ticketsPage.getSelectedQueueFilter(), expectedQueue, "Queue filter mismatch");
    }
}
