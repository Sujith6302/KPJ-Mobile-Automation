package com.kpj.automation.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static final Properties configProperties = new Properties();
    private static final Properties testDataProperties = new Properties();

    static {
        loadProperties("src/test/resources/config/config.properties", configProperties);
        loadProperties("src/test/resources/config/testdata.properties", testDataProperties);
    }

    private static void loadProperties(String path, Properties target) {
        try (FileInputStream file = new FileInputStream(path)) {
            target.load(file);
        } catch (IOException e) {
            throw new RuntimeException("Unable to load properties file: " + path, e);
        }
    }

    public static String getProperty(String key) {
        return configProperties.getProperty(key);
    }

    public static String getTestData(String key) {
        String value = testDataProperties.getProperty(key);
        if (value == null) {
            throw new IllegalArgumentException("Missing test data key: " + key);
        }
        return value.trim();
    }
}
