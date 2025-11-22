package com.filenet.automation.pages;

import com.filenet.automation.handlers.AuthenticationFactory;
import com.filenet.automation.utils.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoginPage extends BasePage {
    private static final Logger logger = LogManager.getLogger(LoginPage.class);

    public void login(String desktopName) {
        String baseUrl = ConfigReader.getBaseUrl();
        AuthenticationFactory.getHandler().authenticate(driver, baseUrl, desktopName);
        logger.info("Login completed for desktop: {}", desktopName);
    }
}
