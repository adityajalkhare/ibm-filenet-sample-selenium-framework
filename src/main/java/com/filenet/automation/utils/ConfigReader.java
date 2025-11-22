package com.filenet.automation.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;

    static {
        properties = new Properties();
        String environment = getEnvironmentFromSystem();
        String configFile = "config-" + environment.toLowerCase() + ".properties";

        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream(configFile)) {
            if (input == null) {
                throw new RuntimeException(configFile + " not found in classpath");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load " + configFile, e);
        }
    }

    private static String getEnvironmentFromSystem() {
        // Check system property first, then environment variable, default to SIT
        String env = System.getProperty("environment");
        if (env == null || env.trim().isEmpty()) {
            env = System.getenv("ENVIRONMENT");
        }
        if (env == null || env.trim().isEmpty()) {
            env = "SIT"; // default
        }
        return env.toUpperCase();
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getEnvironment() {
        return getEnvironmentFromSystem();
    }

    public static String getBaseUrl() {
        return getProperty("baseUrl");
    }

    public static String getAuthType() {
        return getProperty("auth.type");
    }

    public static String getBrowser() {
        return getProperty("browser");
    }

    public static boolean isHeadless() {
        // Check system property first, then config file
        String headlessProp = System.getProperty("headless");
        if (headlessProp != null) {
            return Boolean.parseBoolean(headlessProp);
        }
        return Boolean.parseBoolean(getProperty("headless"));
    }

    public static int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait"));
    }

    public static int getPageLoadTimeout() {
        return Integer.parseInt(getProperty("page.load.timeout"));
    }

    public static int getScriptTimeout() {
        return Integer.parseInt(getProperty("script.timeout"));
    }
}
