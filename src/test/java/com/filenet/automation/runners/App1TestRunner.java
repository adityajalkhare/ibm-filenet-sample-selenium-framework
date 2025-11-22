package com.filenet.automation.runners;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features/app1",
    glue = "com.filenet.automation.stepdefinitions",
    plugin = {
        "pretty",
        "html:target/cucumber-reports/app1/cucumber-pretty.html",
        "json:target/cucumber-reports/app1/Cucumber.json",
        "junit:target/cucumber-reports/app1/Cucumber.xml"
    },
    monochrome = true,
    tags = "@app1"
)
public class App1TestRunner extends BaseTestRunner {
}
