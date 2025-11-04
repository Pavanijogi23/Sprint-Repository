package com.Utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyReader {
    private Properties props;

    // ✅ Constructor to load any scenario-specific properties file
    public PropertyReader(String fileName) {
        props = new Properties();
        try (FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\PropertieFiles\\" + fileName)) {
            props.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load properties file from path: " + fileName);
        }
    }

    // ✅ Instance method to get property value from loaded file
    public String getData(String key) {
        return props.getProperty(key);
    }

    // ✅ Static method to load any properties file directly
    public static Properties loadProperties(String filePath) {
        Properties properties = new Properties();
        try (FileInputStream fis = new FileInputStream(filePath)) {
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load properties file: " + filePath);
        }
        return properties;
    }

    // ✅ Static method to load config.properties
    public static Properties loadConfigProperties() {
        return loadProperties(".\\src\\test\\resources\\config\\config.properties");
    }

    // ✅ Static method to load Oneway.properties
    public static Properties loadOneWayProperties() {
        return loadProperties(".\\src\\test\\resources\\PropertieFiles\\Oneway.properties");
    }

    // ✅ Static method to get a config value directly
    public static String getProperty(String key) {
        Properties configProps = loadConfigProperties();
        return configProps.getProperty(key);
    }
}