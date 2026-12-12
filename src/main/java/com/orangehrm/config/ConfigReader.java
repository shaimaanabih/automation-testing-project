package com.orangehrm.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Reads environment settings from config.properties (src/test/resources)
 * using Java's built-in Properties class.
 */
public final class ConfigReader {

    private static final String CONFIG_FILE = "config.properties";
    private static final Properties PROPERTIES = load();

    private ConfigReader() {
    }

    private static Properties load() {
        Properties properties = new Properties();
        try (InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (in == null) {
                throw new IllegalStateException(
                        CONFIG_FILE + " was not found on the classpath (expected in src/test/resources)");
            }
            properties.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read " + CONFIG_FILE, e);
        }
        return properties;
    }

    public static String get(String key) {
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing or empty key in " + CONFIG_FILE + ": " + key);
        }
        return value.trim();
    }

    /** Base URL, always returned with a trailing slash. */
    public static String getBaseUrl() {
        String url = get("base.url");
        return url.endsWith("/") ? url : url + "/";
    }

    public static String getLoginUrl() {
        return getBaseUrl() + "auth/login";
    }

    public static String getBrowser() {
        return get("browser");
    }

    /** Explicit wait timeout in seconds. */
    public static int getExplicitWait() {
        return Integer.parseInt(get("explicit.wait"));
    }
}
