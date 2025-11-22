package com.filenet.automation.runners;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = "com.filenet.automation.stepdefinitions",
    plugin = {
        "pretty",
        "html:target/cucumber-reports/unified/cucumber-pretty.html",
        "json:target/cucumber-reports/unified/Cucumber.json",
        "junit:target/cucumber-reports/unified/Cucumber.xml"
    },
    monochrome = true,
    tags = "@unified or @app1 or @app2"
)
public class UnifiedTestRunner extends BaseTestRunner {
}
