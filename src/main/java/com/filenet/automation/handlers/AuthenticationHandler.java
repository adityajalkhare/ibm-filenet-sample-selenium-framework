package com.filenet.automation.handlers;

import org.openqa.selenium.WebDriver;

public interface AuthenticationHandler {
    void authenticate(WebDriver driver, String baseUrl, String desktopName);
}
