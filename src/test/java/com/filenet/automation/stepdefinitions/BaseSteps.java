package com.filenet.automation.stepdefinitions;

import com.filenet.automation.pages.LoginPage;
import com.filenet.automation.pages.NavigatorPage;
import com.filenet.automation.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseSteps {
    private static final Logger logger = LogManager.getLogger(BaseSteps.class);

    protected LoginPage loginPage;
    protected NavigatorPage navigatorPage;

    @Before
    public void setUp(Scenario scenario) {
        logger.info("Starting scenario: {}", scenario.getName());
        loginPage = new LoginPage();
        navigatorPage = new NavigatorPage();
    }

    @After
    public void tearDown(Scenario scenario) {
        logger.info("Finished scenario: {} - Status: {}", scenario.getName(), scenario.getStatus());
        DriverManager.quitDriver();
    }
}
