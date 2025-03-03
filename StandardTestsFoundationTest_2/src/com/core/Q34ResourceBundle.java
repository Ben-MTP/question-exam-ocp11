package com.core;

import java.awt.desktop.PreferencesEvent;
import java.io.*;
import java.util.Properties;

/**
 * @author manhkm
 * @created 6/2/2025
 * @project question-exam
 * @description:
 */
public class Q34ResourceBundle {

    public static void main(String[] args) {
        Properties enProperties = loadProperties("StandardTestsFoundationTest_2/config/i18n/messages_en.properties");
        Properties viProperties = loadProperties("StandardTestsFoundationTest_2/config/i18n/messages_vi.properties");
        System.out.println("EN: " + enProperties.getProperty("hello"));
        System.out.println("VI: " + viProperties.getProperty("hello"));
    }

    private static Properties loadProperties(String filePath) {
        Properties properties = new Properties();
        try (InputStream inputStream = new FileInputStream(filePath)) {
            properties.load(new InputStreamReader(inputStream, "UTF-8"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        return properties;
    }
}
