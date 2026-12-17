package com.hospital.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {

    public static WebDriver driver;

    public static void initializeBrowser() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

    }

    public static WebDriver getDriver() {

        return driver;

    }

    public static void closeBrowser() {

        if (driver != null) {

            driver.quit();

            driver = null;
        }
    }
}
