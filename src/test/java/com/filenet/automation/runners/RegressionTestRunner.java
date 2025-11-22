package com.filenet.automation.runners;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = "com.filenet.automation.stepdefinitions",
    plugin = {
        "pretty",
        "html:target/cucumber-reports/regression/cucumber-pretty.html",
        "json:target/cucumber-reports/regression/Cucumber.json",
        "junit:target/cucumber-reports/regression/Cucumber.xml"
    },
    monochrome = true,
    tags = "@regression"
)
public class RegressionTestRunner extends BaseTestRunner {
}
