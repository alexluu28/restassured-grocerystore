package com.ecommerce.api.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {
    protected static Properties prop = new Properties();

    static {
        try {
            prop = new Properties();
            String fileName = "src/test/resources/config.properties";
            FileInputStream files = new FileInputStream(fileName);
            prop.load(files);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static String getBaseUrl() {
        return prop.getProperty("base_url");
    }
}