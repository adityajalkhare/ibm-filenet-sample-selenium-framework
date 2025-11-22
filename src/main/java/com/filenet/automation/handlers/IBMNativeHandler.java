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

public class IBMNativeHandler implements AuthenticationHandler {
    private static final Logger logger = LogManager.getLogger(IBMNativeHandler.class);

    @Override
    public void authenticate(WebDriver driver, String baseUrl, String desktopName) {
        String loginUrl = baseUrl + "/" + desktopName;
        driver.get(loginUrl);
        logger.info("Navigated to IBM Native login page: {}", loginUrl);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Assuming IBM native login form elements - adjust selectors as needed
        WebElement usernameField = wait.until(ExpectedConditions.elementToBeClickable(By.id("username")));
        usernameField.sendKeys(ConfigReader.getProperty("username"));

        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.sendKeys(ConfigReader.getProperty("password"));

        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();

        // Wait for login to complete - adjust as needed
        wait.until(ExpectedConditions.urlContains(desktopName));
        logger.info("IBM Native authentication completed for desktop: {}", desktopName);
    }
}
