package com.filenet.automation.runners;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = "com.filenet.automation.stepdefinitions",
    plugin = {
        "pretty",
        "html:target/cucumber-reports/preflight/cucumber-pretty.html",
        "json:target/cucumber-reports/preflight/Cucumber.json",
        "junit:target/cucumber-reports/preflight/Cucumber.xml"
    },
    monochrome = true,
    tags = "@preflight"
)
public class PreFlightTestRunner extends BaseTestRunner {
}
