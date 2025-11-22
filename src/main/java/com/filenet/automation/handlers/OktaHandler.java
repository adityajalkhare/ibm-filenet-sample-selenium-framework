package com.filenet.automation.handlers;

import com.filenet.automation.utils.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class OktaHandler implements AuthenticationHandler {
    private static final Logger logger = LogManager.getLogger(OktaHandler.class);

    @Override
    public void authenticate(WebDriver driver, String baseUrl, String desktopName) {
        String loginUrl = baseUrl + "/" + desktopName;
        driver.get(loginUrl);
        logger.info("Navigated to Okta login redirection page: {}", loginUrl);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait for Okta login form to load - adjust selectors as needed
        WebElement usernameField = wait.until(ExpectedConditions.elementToBeClickable(By.id("okta-signin-username")));
        usernameField.sendKeys(ConfigReader.getProperty("username"));

        WebElement passwordField = driver.findElement(By.id("okta-signin-password"));
        passwordField.sendKeys(ConfigReader.getProperty("password"));

        WebElement signInButton = driver.findElement(By.id("okta-signin-submit"));
        signInButton.click();

        // Wait for authentication to complete and redirect back
        wait.until(ExpectedConditions.urlContains(desktopName));
        logger.info("Okta authentication completed for desktop: {}", desktopName);
    }
}
