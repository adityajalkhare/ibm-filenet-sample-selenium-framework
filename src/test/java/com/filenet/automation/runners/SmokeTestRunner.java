package com.filenet.automation.runners;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = "com.filenet.automation.stepdefinitions",
    plugin = {
        "pretty",
        "html:target/cucumber-reports/smoke/cucumber-pretty.html",
        "json:target/cucumber-reports/smoke/Cucumber.json",
        "junit:target/cucumber-reports/smoke/Cucumber.xml"
    },
    monochrome = true,
    tags = "@smoke and @critical"
)
public class SmokeTestRunner extends BaseTestRunner {
}
