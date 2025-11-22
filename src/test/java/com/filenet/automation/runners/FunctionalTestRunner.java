package com.filenet.automation.runners;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = "com.filenet.automation.stepdefinitions",
    plugin = {
        "pretty",
        "html:target/cucumber-reports/functional/cucumber-pretty.html",
        "json:target/cucumber-reports/functional/Cucumber.json",
        "junit:target/cucumber-reports/functional/Cucumber.xml"
    },
    monochrome = true,
    tags = "@functional"
)
public class FunctionalTestRunner extends BaseTestRunner {
}
