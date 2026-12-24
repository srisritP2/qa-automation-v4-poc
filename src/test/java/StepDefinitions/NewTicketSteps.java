package StepDefinitions;

import com.qa.context.TicketContext;
import com.qa.pages.NewTicketPage;
import com.qa.pages.TicketsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class NewTicketSteps {
    private final NewTicketPage newTicketPage = new NewTicketPage();
    private final TicketsPage ticketsPage = new TicketsPage();

    @Then("the New Ticket page should be displayed")
    public void newTicketPageDisplayed() {
        Assert.assertTrue(newTicketPage.isNewTicketPageDisplayed(), "New Ticket page should be visible");
    }

    @When("the user submits a new ticket titled {string} at {string} in queue {string}")
    public void userSubmitsNewTicket(String title, String location, String queue) {
        newTicketPage.fillForm(title, "Utility Locate", "High", queue, "Elena Vance", location, "Automated POC smoke ticket.");
        newTicketPage.submit();
        TicketContext.setLastTicket(null, title);
    }

    @When("the user submits the new ticket form without required fields")
    public void userSubmitsBlankNewTicket() {
        newTicketPage.submit();
    }

    @Then("a new ticket validation error should be displayed")
    public void newTicketValidationErrorDisplayed() {
        Assert.assertTrue(newTicketPage.isErrorDisplayed(), "Expected validation error banner on New Ticket form");
        Assert.assertTrue(
                newTicketPage.getErrorMessage().toLowerCase().contains("required"),
                "Unexpected validation error message: " + newTicketPage.getErrorMessage()
        );
    }

    @Then("the newly created ticket should be searchable on the Tickets page")
    public void newlyCreatedTicketIsSearchable() {
        String title = TicketContext.getLastTicketTitle();
        Assert.assertNotNull(title, "Created ticket title should be stored in context");
        ticketsPage.search(title);
        Assert.assertEquals(ticketsPage.getRowCount(), 1, "Expected 1 matching row for newly created ticket: " + title);
    }
}
