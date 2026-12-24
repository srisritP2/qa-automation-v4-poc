package StepDefinitions;

import com.qa.base.TestBase;
import com.qa.context.TicketContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class ApplicationHooks extends TestBase {

    @Before(order = 0)
    public void setUp(Scenario scenario) {
        TicketContext.clear();
        logger.info("Starting scenario: {}", scenario.getName());
        initialization();
    }

    @After(order = 0)
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                logger.error("Scenario FAILED: {}", scenario.getName());
                takeScreenshot("FAILED_" + scenario.getName());
                byte[] screenshot = captureScreenshotBytes();
                if (screenshot.length > 0) {
                    scenario.attach(screenshot, "image/png", "Failure Screenshot");
                }
            } else {
                logger.info("Scenario PASSED: {}", scenario.getName());
            }
        } finally {
            TicketContext.clear();
            if (driver != null) {
                try {
                    driver.quit();
                } catch (Exception e) {
                    logger.warn("Error quitting driver: {}", e.getMessage());
                } finally {
                    driver = null;
                    wait = null;
                }
            } else {
                wait = null;
            }
        }
    }
}
