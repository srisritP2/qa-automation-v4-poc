package StepDefinitions;

import com.qa.pages.QueuesPage;
import com.qa.pages.UsersPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class QueuesUsersSteps {
    private final QueuesPage queuesPage = new QueuesPage();
    private final UsersPage usersPage = new UsersPage();

    @Then("the Queues page should display at least {int} queue cards")
    public void queuesPageDisplaysCards(int minCards) {
        Assert.assertTrue(queuesPage.isQueuesPageDisplayed(), "Queues page should be visible");
        Assert.assertTrue(
                queuesPage.getQueueCardCount() >= minCards,
                "Expected at least " + minCards + " queue cards, found " + queuesPage.getQueueCardCount()
        );
    }

    @When("the user opens tickets for queue {string}")
    public void userOpensQueueTickets(String queueName) {
        queuesPage.openQueueTickets(queueName);
    }

    @Then("the Users page should be displayed")
    public void usersPageDisplayed() {
        Assert.assertTrue(usersPage.isUsersPageDisplayed(), "Users page should be visible");
    }

    @When("the user filters users by role {string}")
    public void userFiltersUsersByRole(String role) {
        usersPage.filterByRole(role);
    }

    @When("the user searches users for {string}")
    public void userSearchesUsersFor(String query) {
        usersPage.search(query);
    }

    @Then("the users table should contain {string}")
    public void usersTableContains(String expectedText) {
        Assert.assertTrue(usersPage.getRowCount() > 0, "Users table should have at least 1 row");
        Assert.assertTrue(
                usersPage.getTableText().contains(expectedText),
                "Expected users table to contain '" + expectedText + "'"
        );
    }
}
