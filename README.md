# IBM Filenet Navigator Automation Framework

This project provides an automation framework for IBM Filenet Navigator desktop applications using Cucumber BDD, TestNG, Maven, and Selenium.

## Features

- **Dual Authentication Support**: 
  - IBM Native login for SIT environment
  - Okta-based redirection for UAT and PROD environments
- **Modular Handlers**: Clean, modular authentication handlers for different auth types
- **Static Base URLs**: Base URLs are static with only the trailing `/{{DESKTOP_NAME}}` varying per application
- **Application-Specific Suites**: Each application has its own callable test suite for full end-to-end flows
- **Unified Suite**: Runs end-to-end across all applications
- **Pre-flight Suites**: Restricted suites for UAT and PROD covering only essential flows

## Project Structure

```
src/
├── main/java/com/filenet/automation/
│   ├── handlers/          # Authentication handlers
│   ├── pages/             # Page Object Model classes
│   └── utils/             # Utility classes
└── test/
    ├── java/com/filenet/automation/
    │   ├── runners/       # TestNG Cucumber runners
    │   └── stepdefinitions/ # Cucumber step definitions
    └── resources/
        ├── features/      # Cucumber feature files
        ├── config-sit.properties    # SIT environment configuration
        ├── config-uat.properties    # UAT environment configuration
        ├── config-prod.properties   # PROD environment configuration
        └── log4j2.xml     # Logging configuration
```

## Configuration

The framework uses environment-specific configuration files:

- `config-sit.properties` - SIT environment settings
- `config-uat.properties` - UAT environment settings  
- `config-prod.properties` - PROD environment settings

Each config file contains:
- Base URL for the environment
- Authentication type (IBM_NATIVE or OKTA)
- Credentials (username/password)
- Browser settings and timeouts

**Note**: The `headless` setting can be overridden via Maven command line argument `-Dheadless=true` for CI/CD scenarios.

## Running Tests

### Prerequisites
- Java 11+
- Maven 3.6+

### Commands

```bash
# Run tests for SIT environment (default)
mvn clean test

# Run tests for UAT environment
mvn clean test -Denvironment=UAT

# Run tests for PROD environment
mvn clean test -Denvironment=PROD

# Run in headless mode (overrides config file setting)
mvn clean test -Dheadless=true

# Combine environment and headless
mvn clean test -Denvironment=UAT -Dheadless=true

# Or set environment variable
export ENVIRONMENT=UAT
mvn clean test
```

### Test Suites

- **App1TestRunner**: Runs tests for App1 Document Management System (`@app1`)
- **App2TestRunner**: Runs tests for App2 Case Management System (`@app2`)
- **UnifiedTestRunner**: Runs unified E2E across all applications (`@unified or @app1 or @app2`)
- **PreFlightTestRunner**: Runs essential pre-flight checks for UAT/PROD (`@preflight`)
- **SmokeTestRunner**: Runs critical smoke tests (`@smoke and @critical`)
- **RegressionTestRunner**: Runs comprehensive regression tests (`@regression`)
- **FunctionalTestRunner**: Runs functional test scenarios (`@functional`)

### Test Tags

The framework uses comprehensive tagging for flexible test execution:

- **Application Tags**: `@app1`, `@app2`, `@unified`
- **Test Type Tags**: `@smoke`, `@regression`, `@functional`, `@e2e`
- **Priority Tags**: `@critical`
- **Environment Tags**: `@uat`, `@prod`
- **Category Tags**: `@login`, `@security`, `@performance`, `@integration`, `@compliance`, `@audit`, `@api`, `@load`, `@reliability`

### Tag Combinations

```bash
# Run only critical tests
mvn clean test -Dcucumber.filter.tags="@critical"

# Run smoke tests for specific application
mvn clean test -Dcucumber.filter.tags="@smoke and @app1"

# Run all functional tests
mvn clean test -Dcucumber.filter.tags="@functional"

# Run tests excluding performance tests
mvn clean test -Dcucumber.filter.tags="not @performance"
```

## Adding New Applications

1. Create feature files in `src/test/resources/features/{appName}/`
2. Add tags like `@appName` to scenarios
3. Create a new TestRunner class extending BaseTestRunner
4. Update testng.xml to include the new runner
5. Update unified runner tags if needed

## Authentication Handlers

- **IBMNativeHandler**: Handles IBM native authentication for SIT
- **OktaHandler**: Handles Okta-based authentication for UAT/PROD

To add new auth types, implement the `AuthenticationHandler` interface and update `AuthenticationFactory`.

## Logging

Logs are configured using Log4j2. Logs are written to console and `logs/automation.log` file.

## Reports

Cucumber reports are generated in `target/cucumber-reports/` directory.
