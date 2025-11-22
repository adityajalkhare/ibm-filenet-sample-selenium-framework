package com.filenet.automation.handlers;

import com.filenet.automation.utils.ConfigReader;

public class AuthenticationFactory {
    public static AuthenticationHandler getHandler() {
        String authType = ConfigReader.getAuthType();
        switch (authType.toUpperCase()) {
            case "IBM_NATIVE":
                return new IBMNativeHandler();
            case "OKTA":
                return new OktaHandler();
            default:
                throw new IllegalArgumentException("Unsupported authentication type: " + authType);
        }
    }
}
