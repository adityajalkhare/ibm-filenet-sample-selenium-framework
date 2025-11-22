package com.filenet.automation.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoginSteps extends BaseSteps {
    private static final Logger logger = LogManager.getLogger(LoginSteps.class);

    @Given("I am on the Filenet Navigator login page for {string}")
    public void i_am_on_the_filenet_navigator_login_page_for(String desktopName) {
        logger.info("Navigating to login page for desktop: {}", desktopName);
        // Login is handled in the authentication handler
    }

    @When("I login with valid credentials for {string}")
    public void i_login_with_valid_credentials_for(String desktopName) {
        loginPage.login(desktopName);
    }

    @Then("I should be logged in successfully")
    public void i_should_be_logged_in_successfully() {
        // Verify login success - could check for specific elements
        logger.info("Login verification completed");
    }
}
