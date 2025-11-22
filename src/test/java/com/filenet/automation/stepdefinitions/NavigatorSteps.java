package com.filenet.automation.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import static org.junit.Assert.assertTrue;

public class NavigatorSteps extends BaseSteps {
    private static final Logger logger = LogManager.getLogger(NavigatorSteps.class);

    @Given("I am logged into Filenet Navigator for {string}")
    public void i_am_logged_into_filenet_navigator_for(String desktopName) {
        loginPage.login(desktopName);
        assertTrue("Navigator page should be loaded", navigatorPage.isPageLoaded());
    }

    @When("I perform some action in the application")
    public void i_perform_some_action_in_the_application() {
        navigatorPage.performSomeAction();
    }

    @Then("the action should be completed successfully")
    public void the_action_should_be_completed_successfully() {
        // Add assertions for action completion
        logger.info("Action completed successfully");
    }
}
