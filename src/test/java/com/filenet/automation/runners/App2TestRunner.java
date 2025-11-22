package com.filenet.automation.runners;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features/app2",
    glue = "com.filenet.automation.stepdefinitions",
    plugin = {
        "pretty",
        "html:target/cucumber-reports/app2/cucumber-pretty.html",
        "json:target/cucumber-reports/app2/Cucumber.json",
        "junit:target/cucumber-reports/app2/Cucumber.xml"
    },
    monochrome = true,
    tags = "@app2"
)
public class App2TestRunner extends BaseTestRunner {
}
